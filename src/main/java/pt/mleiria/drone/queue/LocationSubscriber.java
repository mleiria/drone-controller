package pt.mleiria.drone.queue;

import jakarta.annotation.PostConstruct;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.messaging.converter.CompositeMessageConverter;
import org.springframework.messaging.converter.JacksonJsonMessageConverter;
import org.springframework.messaging.converter.MappingJackson2MessageConverter;
import org.springframework.messaging.converter.StringMessageConverter;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.client.standard.StandardWebSocketClient;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import pt.mleiria.drone.dto.Location;

import java.lang.reflect.Type;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Component
public class LocationSubscriber extends StompSessionHandlerAdapter {

    private final Log logger = LogFactory.getLog(this.getClass());
    private final String URL = "ws://localhost:8081/ws"; // Replace /ws with your endpoint

    @PostConstruct
    public void connect() {
        StandardWebSocketClient client = new StandardWebSocketClient();
        WebSocketStompClient stompClient = new WebSocketStompClient(client);
        
        // Use Jackson to convert the incoming JSON back to a Location object
        stompClient.setMessageConverter(new CompositeMessageConverter(
            List.of(
                new JacksonJsonMessageConverter(),
                new StringMessageConverter())
            ));

        try {
            stompClient.connectAsync(URL, this).get();
        } catch (InterruptedException | ExecutionException e) {
            logger.error("Failed to connect to WebSocket: " + e.getMessage());
        }
    }

    @Override
    public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
        logger.info("Connected to WebSocket Broker. Subscribing to /topic/location...");
        
        // Subscribe to the topic
        session.subscribe("/topic/location", new StompFrameHandler() {
            @Override
            public Type getPayloadType(StompHeaders headers) {
                return Location.class;
            }

            @Override
            public void handleFrame(StompHeaders headers, Object payload) {
                Location location = (Location) payload;
                processLocation(location);
            }
        });
    }

    private void processLocation(Location location) {
        // Logic to execute when a new location is received via the topic
        logger.info("Listener caught new update: Latitude: " + location.getLatitude() 
                    + ", Longitude: " + location.getLongitude());
        
        // Example: Trigger an alert, update a cache, or calculate distance
    }
}