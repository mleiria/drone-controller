package pt.mleiria.drone.controller.telemetry;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.service.AttitudeService;
import pt.mleiria.messaging.TelemetryPublisher;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AttitudeController.class)
class AttitudeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TelemetryPublisher telemetryPublisher;

    @MockitoBean
    private AttitudeService attitudeService;

    @Test
    void attitude_PostRequest_ReturnsNoContentAndPublishesToRabbit() throws Exception {
        Attitude attitude = new Attitude(123456L, 0.1, 0.2, 0.3, 0.01, 0.02, 0.03);

        mockMvc.perform(post("/api/telemetry/attitude")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(attitude)))
                .andExpect(status().isNoContent());

        ArgumentCaptor<Attitude> captor = ArgumentCaptor.forClass(Attitude.class);
        verify(telemetryPublisher).publishAttitudeTelemetry(captor.capture());

        Attitude published = captor.getValue();
        assertEquals(123456L, published.getTimeBootMs());
        assertEquals(0.1, published.getRoll());
        assertEquals(0.2, published.getPitch());
        assertEquals(0.3, published.getYaw());
        assertEquals(0.01, published.getRollSpeed());
        assertEquals(0.02, published.getPitchSpeed());
        assertEquals(0.03, published.getYawSpeed());
    }
}
