package pt.mleiria.drone.controller.telemetry;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;

import static pt.mleiria.drone.utils.TelemetryFunctions.normalizeAltitude;


@RestController
@RequestMapping("/api/telemetry")
public class GlobalPositionIntController {

    private final Log logger = LogFactory.getLog(this.getClass());

    private final ApplicationEventPublisher eventPublisher;
    private final SimpMessagingTemplate template;

    /**
     * Constructs a new GlobalPositionIntController with the specified dependencies.
     *
     * @param eventPublisher the application event publisher
     * @param template the WebSocket messaging template for real-time updates
     */
    public GlobalPositionIntController(final ApplicationEventPublisher eventPublisher, final SimpMessagingTemplate template) {
        this.eventPublisher = eventPublisher;
        this.template = template;
    }

    /**
     * Handles POST requests for global position telemetry data.
     *
     * @param globalPositionInt the global position data received from the drone
     */
    @PostMapping(value = "/global_position_int", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void globalPositionInt(@RequestBody GlobalPositionInt globalPositionInt) {
        // Publish internal event for other components to consume
        eventPublisher.publishEvent(globalPositionInt);
        Location location = new Location(globalPositionInt.getLatDegrees(), globalPositionInt.getLonDegrees(),
                normalizeAltitude.apply(globalPositionInt.getRelativeAltMeters()), globalPositionInt.getTimeBootMs());
        logger.info("GLOBAL_POSITION_INT received: " + location);
        template.convertAndSend("/topic/location-gps", location);
    }
}
