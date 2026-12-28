package pt.mleiria.messaging;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import pt.mleiria.bot.dto.RLearning;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;

@Service
public class TelemetryPublisher {

    public static final String BOT_EXCHANGE = "bot.exchange";
    public static final String RL_ROUTING_KEY = "bot.nxt.telemetry.rl";

    public static final String DRONE_EXCHANGE = "drone.exchange";
    public static final String ATTITUDE_ROUTING_KEY = "drone.telemetry.attitude";
    public static final String GLOBAL_POSITION_INT_ROUTING_KEY = "drone.telemetry.global_position_int";
    public static final String COMMAND_ACK_ROUTING_KEY = "drone.telemetry.command_ack";
    public static final String LOCATION_ROUTING_KEY = "drone.telemetry.location";

    private final RabbitTemplate rabbitTemplate;

    public TelemetryPublisher(final RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishRLTelemetry(final RLearning data) {
        rabbitTemplate.convertAndSend(BOT_EXCHANGE, RL_ROUTING_KEY, data);
    }

    public void publishAttitudeTelemetry(final Attitude data) {
        rabbitTemplate.convertAndSend(DRONE_EXCHANGE, ATTITUDE_ROUTING_KEY, data);
    }

    public void publishGlobalPositionIntTelemetry(final GlobalPositionInt data) {
        rabbitTemplate.convertAndSend(DRONE_EXCHANGE, GLOBAL_POSITION_INT_ROUTING_KEY, data);
    }

    public void publishCommandAckTelemetry(final CommandAck data) {
        rabbitTemplate.convertAndSend(DRONE_EXCHANGE, COMMAND_ACK_ROUTING_KEY, data);
    }

    public void publishLocationTelemetry(final Location data) {
        rabbitTemplate.convertAndSend(DRONE_EXCHANGE, LOCATION_ROUTING_KEY, data);
    }
}