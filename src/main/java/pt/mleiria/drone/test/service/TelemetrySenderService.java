package pt.mleiria.drone.test.service;

import java.time.LocalDate;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import pt.mleiria.drone.dto.Location;

@Service
public class TelemetrySenderService {

    private final RestClient restClient;

    public TelemetrySenderService(RestClient.Builder builder) {
        // Configure the base URL of your target service
        this.restClient = builder.baseUrl("http://localhost:8080").build();
    }

    public void sendCoordinates(final Location location) {
        /*  Create the form data map
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("latitude", latitude.toString());
        formData.add("longitude", longitude.toString());
        formData.add("altitude", altitude.toString());
         */
        restClient.post()
                .uri("/telemetry/coords")
                .contentType(MediaType.APPLICATION_JSON)
                .body(location) // Assuming Location is a class with these fields
                .retrieve()
                .toBodilessEntity(); // Since the controller returns void
                
        System.out.println("Telemetry sent successfully!");
    }

}
