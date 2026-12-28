package pt.mleiria.bot.controller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import pt.mleiria.messaging.TelemetryPublisher;
import pt.mleiria.bot.dto.RLearning;

@RestController
@RequestMapping("/api/bot/telemetry")
public class TelemetryController {

    private final Log logger = LogFactory.getLog(this.getClass());

    private final TelemetryPublisher telemetryPublisher;

    public TelemetryController(final TelemetryPublisher telemetryPublisher) {
        this.telemetryPublisher = telemetryPublisher;
    }

    @PostMapping(value = "/rl", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void receiveData(@RequestBody RLearning data) {
        telemetryPublisher.publishRLTelemetry(data);
        logger.debug("Published Data from Bot to RabbitMQ: " + data);
    }

}
