package pt.mleiria.drone;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/command")
public class ArduCopterController {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final ArduCopter arduCopter;
    private final RemoteControl remoteControl;

    public ArduCopterController(final ArduCopter arduCopter, final RemoteControl remoteControl) {
        this.arduCopter = arduCopter;
        this.remoteControl = remoteControl;
    }

    @PostMapping(value = "/arm", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void arm() {
        remoteControl.setCommand(() -> {
            logger.info("Arming...");
            arduCopter.arm();
        });
        remoteControl.executeCommand();
    }

    @PostMapping(value = "/disarm", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void disarm() {
        remoteControl.setCommand(() -> {
            logger.info("Disarming...");
            arduCopter.disarm();
        });
    }

    @PostMapping(value = "/takeoff", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void takeOff() {
        remoteControl.setCommand(() -> {
            logger.info("Taking off...");
            arduCopter.takeOff();
        });
    }

    @PostMapping(value = "/land", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void land() {
        remoteControl.setCommand(() -> {
            logger.info("Landing...");
            arduCopter.land();
        });
    }




}
