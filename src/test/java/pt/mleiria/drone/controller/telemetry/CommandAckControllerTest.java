package pt.mleiria.drone.controller.telemetry;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.messaging.TelemetryPublisher;
import tools.jackson.databind.ObjectMapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CommandAckController.class)
class CommandAckControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TelemetryPublisher telemetryPublisher;

    @Test
    void commandAck_PostRequest_ReturnsNoContentAndPublishesToRabbit() throws Exception {
        CommandAck commandAck = new CommandAck(400, 0, 100, 0, 1, 1);

        mockMvc.perform(post("/api/telemetry/command_ack")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(commandAck)))
                .andExpect(status().isNoContent());

        ArgumentCaptor<CommandAck> captor = ArgumentCaptor.forClass(CommandAck.class);
        verify(telemetryPublisher).publishCommandAckTelemetry(captor.capture());

        CommandAck published = captor.getValue();
        assertEquals(400, published.getCommand());
        assertEquals(0, published.getResult());
        assertEquals(100, published.getProgress());
        assertEquals(0, published.getResultParam2());
        assertEquals(1, published.getTargetSystem());
        assertEquals(1, published.getTargetComponent());
    }
}
