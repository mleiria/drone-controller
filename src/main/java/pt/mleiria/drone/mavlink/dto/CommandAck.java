package pt.mleiria.drone.mavlink.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CommandAck {

    @JsonProperty("command")
    private int command;

    @JsonProperty("result")
    private int result;

    @JsonProperty("progress")
    private int progress;

    @JsonProperty("result_param2")
    private int resultParam2;

    @JsonProperty("target_system")
    private int targetSystem;

    @JsonProperty("target_component")
    private int targetComponent;

    // No-args constructor
    public CommandAck() {
    }

    // All-args constructor
    public CommandAck(int command, int result, int progress, int resultParam2, int targetSystem, int targetComponent) {
        this.command = command;
        this.result = result;
        this.progress = progress;
        this.resultParam2 = resultParam2;
        this.targetSystem = targetSystem;
        this.targetComponent = targetComponent;
    }

    // Getters and Setters

    public int getCommand() {
        return command;
    }

    public void setCommand(int command) {
        this.command = command;
    }

    public int getResult() {
        return result;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public int getResultParam2() {
        return resultParam2;
    }

    public void setResultParam2(int resultParam2) {
        this.resultParam2 = resultParam2;
    }

    public int getTargetSystem() {
        return targetSystem;
    }

    public void setTargetSystem(int targetSystem) {
        this.targetSystem = targetSystem;
    }

    public int getTargetComponent() {
        return targetComponent;
    }

    public void setTargetComponent(int targetComponent) {
        this.targetComponent = targetComponent;
    }

    /**
     * Helper to check if the command was accepted (Result 0 usually means ACCEPTED).
     */
    public boolean isAccepted() {
        return this.result == 0;
    }

    @Override
    public String toString() {
        return "CommandAck{" +
                "command=" + command +
                ", result=" + result +
                ", progress=" + progress +
                ", resultParam2=" + resultParam2 +
                ", targetSystem=" + targetSystem +
                ", targetComponent=" + targetComponent +
                '}';
    }
}
