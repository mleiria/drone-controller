package pt.mleiria.drone.test.service;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import pt.mleiria.drone.model.Location;

@Service
public class TelemetrySenderService {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final RestClient restClient;

    public TelemetrySenderService(RestClient restClient) {
        this.restClient = restClient;
    }

    public void sendCoordinates(final Location location) {
        restClient.post()
                .uri("/telemetry/coords")
                .contentType(MediaType.APPLICATION_JSON)
                .body(location)
                .retrieve()
                .toBodilessEntity();
                
        logger.info("Telemetry sent successfully!");
    }

}
