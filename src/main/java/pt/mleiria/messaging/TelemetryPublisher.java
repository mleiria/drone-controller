package pt.mleiria.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import pt.mleiria.bot.dto.RLearning;

@Service
public class TelemetryPublisher {

    public static final String BOT_EXCHANGE = "bot.exchange";
    public static final String RL_ROUTING_KEY = "bot.nxt.telemetry.rl";

    private final RabbitTemplate rabbitTemplate;

    public TelemetryPublisher(final RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishRLTelemetry(final RLearning data) {
        rabbitTemplate.convertAndSend(BOT_EXCHANGE, RL_ROUTING_KEY, data);
    }
}