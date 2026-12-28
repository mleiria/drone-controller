package pt.mleiria.drone.controller.telemetry;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.MediaType;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GlobalPositionIntController.class)
class GlobalPositionIntControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ApplicationEventPublisher eventPublisher;

    @MockitoBean
    private SimpMessagingTemplate template;

    @Test
    void testGlobalPositionInt_PostRequest_ReturnsNoContent() throws Exception {
        // Arrange
        GlobalPositionInt gpi = new GlobalPositionInt();
        gpi.setLat(473977210);
        gpi.setLon(85455940);
        gpi.setRelativeAlt(1000); // 1 meter in millimeters
        gpi.setTimeBootMs(123456789L);

        Location expectedLocation = new Location(gpi.getLatDegrees(), gpi.getLonDegrees(),
                gpi.getRelativeAltMeters(), gpi.getTimeBootMs());

        // Act & Assert
        mockMvc.perform(post("/api/telemetry/global_position_int")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(gpi)))
                .andDo(print())
                .andExpect(status().isNoContent());

    }
}
