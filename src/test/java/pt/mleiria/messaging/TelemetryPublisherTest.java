package pt.mleiria.messaging;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.MessageConverter;
import pt.mleiria.bot.dto.RLearning;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class TelemetryPublisherTest {

    @Mock
    private RabbitTemplate rabbitTemplate;

    @InjectMocks
    private TelemetryPublisher telemetryPublisher;

    @Test
    void publishRLTelemetry_SendsToBotExchange() {
        RLearning data = new RLearning(1, 2, 3, 1.5f, 0.25f, 42, 512, 1, 300, 120, -95);

        telemetryPublisher.publishRLTelemetry(data);

        verify(rabbitTemplate).convertAndSend(
                TelemetryPublisher.BOT_EXCHANGE,
                TelemetryPublisher.RL_ROUTING_KEY,
                data
        );
    }

    @Test
    void publishAttitudeTelemetry_SendsToDroneExchange() {
        Attitude data = new Attitude(1000L, 0.1, 0.2, 0.3, 0.01, 0.02, 0.03);

        telemetryPublisher.publishAttitudeTelemetry(data);

        verify(rabbitTemplate).convertAndSend(
                TelemetryPublisher.DRONE_EXCHANGE,
                TelemetryPublisher.ATTITUDE_ROUTING_KEY,
                data
        );
    }

    @Test
    void publishGlobalPositionIntTelemetry_SendsToDroneExchange() {
        GlobalPositionInt data = new GlobalPositionInt(1000L, 473977210, 85455940, 50000, 1000, 10, 20, 30, 18000);

        telemetryPublisher.publishGlobalPositionIntTelemetry(data);

        verify(rabbitTemplate).convertAndSend(
                TelemetryPublisher.DRONE_EXCHANGE,
                TelemetryPublisher.GLOBAL_POSITION_INT_ROUTING_KEY,
                data
        );
    }

    @Test
    void publishCommandAckTelemetry_SendsToDroneExchange() {
        CommandAck data = new CommandAck(400, 0, 100, 0, 1, 1);

        telemetryPublisher.publishCommandAckTelemetry(data);

        verify(rabbitTemplate).convertAndSend(
                TelemetryPublisher.DRONE_EXCHANGE,
                TelemetryPublisher.COMMAND_ACK_ROUTING_KEY,
                data
        );
    }

    @Test
    void publishLocationTelemetry_SendsToDroneExchange() {
        Location data = new Location(47.397721, 8.545594, 10.5, 1000L);

        telemetryPublisher.publishLocationTelemetry(data);

        verify(rabbitTemplate).convertAndSend(
                TelemetryPublisher.DRONE_EXCHANGE,
                TelemetryPublisher.LOCATION_ROUTING_KEY,
                data
        );
    }

    @Test
    void jsonMessageConverter_RoundTripsAllTelemetryPayloads() {
        MessageConverter converter = new RabbitConfig().jsonMessageConverter();

        Attitude attitude = new Attitude(1000L, 0.1, 0.2, 0.3, 0.01, 0.02, 0.03);
        Message attitudeMsg = converter.toMessage(attitude, new MessageProperties());
        Attitude decodedAttitude = assertInstanceOf(Attitude.class, converter.fromMessage(attitudeMsg));
        assertEquals(attitude.getTimeBootMs(), decodedAttitude.getTimeBootMs());
        assertEquals(attitude.getRoll(), decodedAttitude.getRoll());

        GlobalPositionInt gpi = new GlobalPositionInt(1000L, 473977210, 85455940, 50000, 1000, 10, 20, 30, 18000);
        Message gpiMsg = converter.toMessage(gpi, new MessageProperties());
        GlobalPositionInt decodedGpi = assertInstanceOf(GlobalPositionInt.class, converter.fromMessage(gpiMsg));
        assertEquals(gpi, decodedGpi);

        CommandAck ack = new CommandAck(400, 0, 100, 0, 1, 1);
        Message ackMsg = converter.toMessage(ack, new MessageProperties());
        CommandAck decodedAck = assertInstanceOf(CommandAck.class, converter.fromMessage(ackMsg));
        assertEquals(ack.getCommand(), decodedAck.getCommand());
        assertEquals(ack.getResult(), decodedAck.getResult());

        Location location = new Location(47.397721, 8.545594, 10.5, 1000L);
        Message locationMsg = converter.toMessage(location, new MessageProperties());
        Location decodedLocation = assertInstanceOf(Location.class, converter.fromMessage(locationMsg));
        assertEquals(location, decodedLocation);

        RLearning rl = new RLearning(1, 2, 3, 1.5f, 0.25f, 42, 512, 1, 300, 120, -95);
        Message rlMsg = converter.toMessage(rl, new MessageProperties());
        RLearning decodedRl = assertInstanceOf(RLearning.class, converter.fromMessage(rlMsg));
        assertEquals(rl.getStep(), decodedRl.getStep());
        assertEquals(rl.getReward(), decodedRl.getReward());
    }
}
