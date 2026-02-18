package pt.mleiria.drone.sync.controller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.MediaType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import pt.mleiria.drone.dto.Location;

@RestController
public class TelemetryController {
        private final Log logger = LogFactory.getLog(this.getClass());
    
    private final SimpMessagingTemplate template;
    private final ApplicationEventPublisher eventPublisher;
    

    public TelemetryController(SimpMessagingTemplate template, final ApplicationEventPublisher eventPublisher) {
        this.template = template;
        this.eventPublisher = eventPublisher;
    }


    @PostMapping("/telemetry/altitude")
    public void saveAltitude(Double altitude) {
        // Save the altitude data to the database or perform any necessary processing
         
    }

    @PostMapping(value = "/telemetry/coords", consumes = MediaType.APPLICATION_JSON_VALUE)
    public void saveAltitude(@RequestBody Location location ) {
        logger.info("Received coordinates: " + location);
        // Send to external WebSocket clients
        template.convertAndSend("/topic/location", location);
        // Publish internal event for other components to consume
        eventPublisher.publishEvent(location); 
    }

    
}

