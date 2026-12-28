package pt.mleiria.drone;

import org.springframework.stereotype.Service;

@Service
public class RemoteControl {

    private Runnable command;

    public void setCommand(Runnable command) {
        this.command = command;
    }

    public void executeCommand() {
        if (command != null) {
            command.run();
        }
    }
}
