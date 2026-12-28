package pt.mleiria.drone.controller.telemetry;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import pt.mleiria.drone.mavlink.dto.CommandAck;

@RestController
@RequestMapping("/api/telemetry")
public class CommandAckController {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final ApplicationEventPublisher eventPublisher;

    /**
     * Constructs a new CommandAckController with the specified event publisher.
     *
     * @param eventPublisher the application event publisher
     */
    public CommandAckController(final ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    /**
     * Handles POST requests for command acknowledgement data.
     *
     * @param commandAck the acknowledgement data received from the drone
     */
    @PostMapping(value = "/command_ack", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void commandAck(@RequestBody CommandAck commandAck) {
        eventPublisher.publishEvent(commandAck);
    }

}
