package pt.mleiria.bot.queue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import pt.mleiria.bot.dto.RLearning;
import pt.mleiria.bot.entity.RLearningEntity;
import pt.mleiria.bot.service.BotService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class DataListenerTest {

    @Mock
    private SimpMessagingTemplate template;

    @Mock
    private BotService botService;

    @InjectMocks
    private DataListener dataListener;

    @Test
    void listen_ForwardsRLearningEventToBotTelemetryTopic() {
        RLearning data = new RLearning(1, 2, 3, 1.5f, 0.25f, 42, 512, 1, 300, 120, -95);

        dataListener.listen(data);

        verify(template).convertAndSend("/topic/bot-telemetry", data);

        ArgumentCaptor<RLearningEntity> captor = ArgumentCaptor.forClass(RLearningEntity.class);
        verify(botService).saveRLearning(captor.capture());

        RLearningEntity saved = captor.getValue();
        assertEquals(1, saved.getStep());
        assertEquals(2, saved.getState());
        assertEquals(3, saved.getAction());
        assertEquals(1.5f, saved.getReward());
        assertEquals(0.25f, saved.getEpsilon());
        assertEquals(42, saved.getDistCm());
        assertEquals(512, saved.getLight());
        assertEquals(1, saved.getTouch());
        assertEquals(300, saved.getSound());
        assertEquals(120, saved.getTachoB());
        assertEquals(-95, saved.getTachoC());
    }
}
