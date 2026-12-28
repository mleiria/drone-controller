package pt.mleiria.bot.queue;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import pt.mleiria.bot.dto.RLearning;
import pt.mleiria.bot.service.BotService;
import pt.mleiria.messaging.RabbitConfig;

import static pt.mleiria.drone.utils.DtoMapper.mapRLearningToRLearningEntity;

@Component
public class DataListener {

    private final Log logger = LogFactory.getLog(this.getClass());
    private final SimpMessagingTemplate template;
    private final BotService botService;

    public DataListener(final SimpMessagingTemplate template, final BotService botService) {
        this.template = template;
        this.botService = botService;
    }

    @RabbitListener(queues = RabbitConfig.RL_QUEUE)
    public void listen(final RLearning eventData) {
        logger.debug("Received RLearning from RabbitMQ: " + eventData);
        botService.saveRLearning(mapRLearningToRLearningEntity.apply(eventData));
        template.convertAndSend("/topic/bot-telemetry", eventData);
    }
}
