package pt.mleiria.drone.controller.telemetry;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.messaging.TelemetryPublisher;

@RestController
@RequestMapping("/api/telemetry")
public class CommandAckController {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final TelemetryPublisher telemetryPublisher;

    /**
     * Constructs a new CommandAckController with the specified telemetry publisher.
     *
     * @param telemetryPublisher the RabbitMQ telemetry publisher
     */
    public CommandAckController(final TelemetryPublisher telemetryPublisher) {
        this.telemetryPublisher = telemetryPublisher;
    }

    /**
     * Handles POST requests for command acknowledgement data.
     *
     * @param commandAck the acknowledgement data received from the drone
     */
    @PostMapping(value = "/command_ack", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void commandAck(@RequestBody CommandAck commandAck) {
        logger.debug("COMMAND_ACK received: " + commandAck);
        telemetryPublisher.publishCommandAckTelemetry(commandAck);
    }

}
