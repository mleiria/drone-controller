package pt.mleiria.drone.sync.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import pt.mleiria.drone.dto.Location;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@WebMvcTest(TelemetryController.class)
class TelemetryControllerTest {

    @Autowired
    private MockMvcTester mvc; // The new 4.x fluent tester

    @MockitoBean // Replaced @MockBean in Spring Boot 4.x
    private SimpMessagingTemplate messagingTemplate;

    @Test
    void shouldSaveAltitude() {
        mvc.post().uri("/telemetry/altitude")
           .param("altitude", "150.5")
           .exchange()
           .assertThat().hasStatusOk();
    }

    @Test
    void shouldBroadcastCoordinatesToWebSocket() {
        double lat = 38.7223;
        double lon = -9.1393;
        double alt = 100.0;
        final Location location = new Location(lat, lon, alt);
        mvc.post().uri("/telemetry/coords")
              .contentType(MediaType.APPLICATION_JSON)
              .content(location) // MockMvcTester 4.x serializes objects automatically
              .exchange()
              .assertThat().hasStatusOk();
        /*  Perform the POST request using query parameters
        mvc.post().uri("/telemetry/coords")
           .param("latitude", String.valueOf(lat))
           .param("longitude", String.valueOf(lon))
           .param("altitude", String.valueOf(alt))
           .exchange()
           .assertThat().hasStatusOk();
            */
        // Verify that the messaging template was called with the correct data
        // We verify that a Location object with the expected values was sent to the topic
        verify(messagingTemplate).convertAndSend(
                eq("/topic/location"), 
                org.mockito.ArgumentMatchers.<Location>argThat(loc -> 
                    loc.latitude() == lat && 
                    loc.longitude() == lon && 
                    loc.altitude() == alt
                )
        );
    }

    @Test
    void shouldHandleJsonCoordinates() {
        // Create a Location record
        Location location = new Location(38.7223, -9.1393, 100.0);

        // Post as JSON
        mvc.post().uri("/telemetry/coords")
           .contentType(MediaType.APPLICATION_JSON)
           .content(location) // MockMvcTester 4.x serializes objects automatically
           .exchange()
           .assertThat().hasStatusOk();

        // Verify the interaction
        verify(messagingTemplate).convertAndSend(eq("/topic/location"), eq(location));
        verify(eventPublisher).publishEvent(eq(location));
    }
}