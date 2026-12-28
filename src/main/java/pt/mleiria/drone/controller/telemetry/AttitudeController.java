package pt.mleiria.drone.controller.telemetry;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.service.AttitudeService;
import pt.mleiria.messaging.TelemetryPublisher;

import java.util.List;

@RestController
@RequestMapping("/api/telemetry")
public class AttitudeController {

    private final Log logger = LogFactory.getLog(this.getClass());

    private final TelemetryPublisher telemetryPublisher;
    private final AttitudeService attitudeService;

    /**
     * Constructs a new AttitudeController with the specified dependencies.
     *
     * @param telemetryPublisher the RabbitMQ telemetry publisher
     * @param attitudeService the service for managing attitude data
     */
    public AttitudeController(final TelemetryPublisher telemetryPublisher, final AttitudeService attitudeService) {
        this.telemetryPublisher = telemetryPublisher;
        this.attitudeService = attitudeService;
    }

    /**
     * Handles POST requests for attitude telemetry data.
     *
     * @param attitude the attitude data received from the drone
     */
    @PostMapping(value = "/attitude", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void attitude(@RequestBody Attitude attitude) {
        // Save the attitude data via RabbitMQ listener
        logger.info("ATTITUDE received: " + attitude);
        telemetryPublisher.publishAttitudeTelemetry(attitude);
    }

    /**
     * Retrieves all recorded attitude telemetry data.
     *
     * @return a list of all attitude records
     */
    @GetMapping(value = "/list-attitude")
    public List<Attitude> findAllAttitude(){
        return attitudeService.findAll();
    }

    /**
     * Returns the total count of attitude records.
     *
     * @return the number of attitude records in the database
     */
    @GetMapping(value = "/count-attitude")
    public long countAttitude(){
        return attitudeService.count();
    }
}
