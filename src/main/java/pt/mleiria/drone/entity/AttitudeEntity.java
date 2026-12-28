package pt.mleiria.drone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity(name = "attitude")
public class AttitudeEntity {

    @Id
    @GeneratedValue
    private long id;

    private long timeBootMs;

    private double roll;

    private double pitch;

    private double yaw;

    private double rollSpeed;

    private double pitchSpeed;

    private double yawSpeed;

    // No-args constructor (required for most JSON parsers)
    public AttitudeEntity() {
    }

    // All-args constructor
    public AttitudeEntity(long timeBootMs, double roll, double pitch, double yaw, double rollSpeed, double pitchSpeed, double yawSpeed) {
        this.timeBootMs = timeBootMs;
        this.roll = roll;
        this.pitch = pitch;
        this.yaw = yaw;
        this.rollSpeed = rollSpeed;
        this.pitchSpeed = pitchSpeed;
        this.yawSpeed = yawSpeed;
    }

    // Getters and Setters

    public long getTimeBootMs() {
        return timeBootMs;
    }

    public void setTimeBootMs(long timeBootMs) {
        this.timeBootMs = timeBootMs;
    }

    public double getRoll() {
        return roll;
    }

    public void setRoll(double roll) {
        this.roll = roll;
    }

    public double getPitch() {
        return pitch;
    }

    public void setPitch(double pitch) {
        this.pitch = pitch;
    }

    public double getYaw() {
        return yaw;
    }

    public void setYaw(double yaw) {
        this.yaw = yaw;
    }

    public double getRollSpeed() {
        return rollSpeed;
    }

    public void setRollSpeed(double rollSpeed) {
        this.rollSpeed = rollSpeed;
    }

    public double getPitchSpeed() {
        return pitchSpeed;
    }

    public void setPitchSpeed(double pitchSpeed) {
        this.pitchSpeed = pitchSpeed;
    }

    public double getYawSpeed() {
        return yawSpeed;
    }

    public void setYawSpeed(double yawSpeed) {
        this.yawSpeed = yawSpeed;
    }

    @Override
    public String toString() {
        return "Attitude{" +
                "timeBootMs=" + timeBootMs +
                ", roll=" + roll +
                ", pitch=" + pitch +
                ", yaw=" + yaw +
                ", rollSpeed=" + rollSpeed +
                ", pitchSpeed=" + pitchSpeed +
                ", yawSpeed=" + yawSpeed +
                '}';
    }
}
