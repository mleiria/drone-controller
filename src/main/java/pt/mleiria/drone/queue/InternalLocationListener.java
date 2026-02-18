package pt.mleiria.drone.queue;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import pt.mleiria.drone.dto.Location;

@Component
public class InternalLocationListener {
    private final Log logger = LogFactory.getLog(this.getClass())   ;

    @EventListener
    public void handleLocationEvent(Location location) {
        // Process the location update internally (e.g., save to database, trigger other actions)
        logger.info("Internal event received: " + location);
    }

}
