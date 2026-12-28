package pt.mleiria.drone;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import pt.mleiria.drone.mavlink.dto.MavLinkCommand;

import java.util.Arrays;
import java.util.stream.Collectors;

@Service
public class ArduCopter {

    private final Log logger = LogFactory.getLog(this.getClass());
    private final RestClient restClient;

    public ArduCopter(RestClient restClient) {
        this.restClient = restClient;
    }


    private int[] commandLongSend;

    public void arm() {
        commandLongSend = new int[11];
        // Target System
        commandLongSend[0] = 1;
        // Target Component
        commandLongSend[1] = 1;
        // Command ID
        commandLongSend[2] = MavLinkCommand.MAV_CMD_COMPONENT_ARM_DISARM.value();
        // Confirmation
        commandLongSend[3] = 0;
        // Param 1 (1 to arm)
        commandLongSend[4] = 1;
        // Param 2
        commandLongSend[5] = 0;
        // Param 3
        commandLongSend[6] = 0;
        // Param 4
        commandLongSend[7] = 0;
        // Param 5
        commandLongSend[8] = 0;
        // Param 6
        commandLongSend[9] = 0;
        // Param 7
        commandLongSend[10] = 0;

        final String command =  Arrays.stream(commandLongSend)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));

        restClient.post()
                .uri("/mavlink/command_long_send")
                .contentType(MediaType.APPLICATION_JSON)
                .body(command)
                .retrieve()
                .toBodilessEntity();


    }

    public void disarm() {

    }

    public void takeOff() {

    }

    public void land() {

    }


}
