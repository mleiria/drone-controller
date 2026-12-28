package pt.mleiria.drone.queue;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;
import pt.mleiria.drone.service.AttitudeService;
import pt.mleiria.drone.service.CommandAckService;
import pt.mleiria.drone.service.GlobalPositionIntService;
import pt.mleiria.drone.service.LocationService;
import pt.mleiria.messaging.RabbitConfig;

@Component
public class InternalLocationListener {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final SimpMessagingTemplate template;
    private final LocationService locationService;
    private final AttitudeService attitudeService;
    private final GlobalPositionIntService globalPositionIntService;
    private final CommandAckService commandAckService;

    public InternalLocationListener(final SimpMessagingTemplate template,
                                    final AttitudeService attitudeService,
                                    final LocationService locationService,
                                    final GlobalPositionIntService globalPositionIntService,
                                    final CommandAckService commandAckService) {
        this.template = template;
        this.locationService = locationService;
        this.attitudeService = attitudeService;
        this.globalPositionIntService = globalPositionIntService;
        this.commandAckService = commandAckService;
    }

    @RabbitListener(queues = RabbitConfig.ATTITUDE_QUEUE)
    public void handleAttitudeEvent(final Attitude attitude) {
        logger.debug("Received Attitude from RabbitMQ: " + attitude);
        attitudeService.saveAttitude(attitude);
        template.convertAndSend("/topic/drone-attitude", attitude);
    }

    @RabbitListener(queues = RabbitConfig.GLOBAL_POSITION_INT_QUEUE)
    public void handleGlobalPositionIntEvent(final GlobalPositionInt globalPositionInt) {
        logger.debug("Received GlobalPositionInt from RabbitMQ: " + globalPositionInt);
        globalPositionIntService.saveGlobalPositionInt(globalPositionInt);
        template.convertAndSend("/topic/drone-position", globalPositionInt);
    }

    @RabbitListener(queues = RabbitConfig.COMMAND_ACK_QUEUE)
    public void handleCommandAckEvent(final CommandAck commandAck) {
        logger.debug("Received CommandAck from RabbitMQ: " + commandAck);
        commandAckService.saveCommandAck(commandAck);
        template.convertAndSend("/topic/drone-command-ack", commandAck);
    }

    @RabbitListener(queues = RabbitConfig.LOCATION_QUEUE)
    public void handleLocationEvent(final Location location) {
        logger.debug("Received Location from RabbitMQ: " + location);
        locationService.saveLocation(location);
        template.convertAndSend("/topic/location-gps", location);
    }

}
