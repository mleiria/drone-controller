package pt.mleiria.bot.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import pt.mleiria.bot.dto.RLearning;
import pt.mleiria.drone.DroneApplication;
import pt.mleiria.messaging.TelemetryPublisher;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TelemetryController.class)
@ContextConfiguration(classes = DroneApplication.class)
@Import(TelemetryController.class)
class TelemetryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TelemetryPublisher telemetryPublisher;

    @Test
    void receiveData_ValidRLearningJson_ReturnsNoContentAndPublishesToRabbit() throws Exception {

        int step = 10;
        int state = 3;
        int action = 2;
        float reward = 1.5f;
        float epsilon = 0.25f;
        int distCm = 42;
        int light = 512;
        int touch = 1;
        int sound = 300;
        int tachoB = 120;
        int tachoC = -95;
        String jsonPayload = String.format(Locale.US,
                "{" +
                        "\"Step\":%d," +
                        "\"State\":%d," +
                        "\"Action\":%d," +
                        "\"Reward\":%.2f," +
                        "\"Eps%%\":%.4f," +
                        "\"Dist(cm)\":%d," +
                        "\"Light\":%d," +
                        "\"Touch\":%d," +
                        "\"Sound\":%d," +
                        "\"Tacho_B\":%d," +
                        "\"Tacho_C\":%d" +
                        "}",
                step, state, action, reward, epsilon, distCm, light, touch, sound, tachoB, tachoC
        );

        mockMvc.perform(post("/api/bot/telemetry/rl")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonPayload))
                .andExpect(status().isNoContent());

        ArgumentCaptor<RLearning> captor = ArgumentCaptor.forClass(RLearning.class);
        verify(telemetryPublisher).publishRLTelemetry(captor.capture());

        RLearning published = captor.getValue();
        assertEquals(10, published.getStep());
        assertEquals(3, published.getState());
        assertEquals(2, published.getAction());
        assertEquals(1.5f, published.getReward());
        assertEquals(0.25f, published.getEpsilon());
        assertEquals(42, published.getDistCm());
        assertEquals(512, published.getLight());
        assertEquals(1, published.getTouch());
        assertEquals(300, published.getSound());
        assertEquals(120, published.getTachoB());
        assertEquals(-95, published.getTachoC());
    }
}
