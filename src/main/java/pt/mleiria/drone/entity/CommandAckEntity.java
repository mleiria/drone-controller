package pt.mleiria.drone.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity(name = "command_ack")
public class CommandAckEntity {

    @Id
    @GeneratedValue
    private long id;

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
    public CommandAckEntity() {
    }

    // All-args constructor
    public CommandAckEntity(int command, int result, int progress, int resultParam2, int targetSystem, int targetComponent) {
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
}
