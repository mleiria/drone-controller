package pt.mleiria.drone.queue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;
import pt.mleiria.drone.service.AttitudeService;
import pt.mleiria.drone.service.CommandAckService;
import pt.mleiria.drone.service.GlobalPositionIntService;
import pt.mleiria.drone.service.LocationService;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class InternalLocationListenerTest {

    @Mock
    private SimpMessagingTemplate template;

    @Mock
    private AttitudeService attitudeService;

    @Mock
    private LocationService locationService;

    @Mock
    private GlobalPositionIntService globalPositionIntService;

    @Mock
    private CommandAckService commandAckService;

    @InjectMocks
    private InternalLocationListener listener;

    @Test
    void handleAttitudeEvent_SavesAndBroadcastsAttitude() {
        Attitude attitude = new Attitude(1000L, 0.1, 0.2, 0.3, 0.01, 0.02, 0.03);

        listener.handleAttitudeEvent(attitude);

        verify(attitudeService).saveAttitude(attitude);
        verify(template).convertAndSend("/topic/drone-attitude", attitude);
    }

    @Test
    void handleGlobalPositionIntEvent_SavesAndBroadcastsGlobalPositionInt() {
        GlobalPositionInt gpi = new GlobalPositionInt(1000L, 473977210, 85455940, 50000, 1000, 10, 20, 30, 18000);

        listener.handleGlobalPositionIntEvent(gpi);

        verify(globalPositionIntService).saveGlobalPositionInt(gpi);
        verify(template).convertAndSend("/topic/drone-position", gpi);
    }

    @Test
    void handleCommandAckEvent_SavesAndBroadcastsCommandAck() {
        CommandAck ack = new CommandAck(400, 0, 100, 0, 1, 1);

        listener.handleCommandAckEvent(ack);

        verify(commandAckService).saveCommandAck(ack);
        verify(template).convertAndSend("/topic/drone-command-ack", ack);
    }

    @Test
    void handleLocationEvent_SavesAndBroadcastsLocation() {
        Location location = new Location(47.397721, 8.545594, 10.5, 1000L);

        listener.handleLocationEvent(location);

        verify(locationService).saveLocation(location);
        verify(template).convertAndSend("/topic/location-gps", location);
    }
}
