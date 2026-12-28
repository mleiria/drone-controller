package pt.mleiria.drone.mavlink.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This message represents the local position in the NED (North, East, Down) coordinate frame.
 * <p>
 * I have added comments to clarify the coordinate system, particularly that Z is positive down (so negative Z means altitude above the origin).
 */
public class LocalPositionNed {

    @JsonProperty("time_boot_ms")
    private long timeBootMs;

    /**
     * X Position in meters (North)
     */
    @JsonProperty("x")
    private float x;

    /**
     * Y Position in meters (East)
     */
    @JsonProperty("y")
    private float y;

    /**
     * Z Position in meters (Down).
     * Note: Negative value means "up" (altitude).
     */
    @JsonProperty("z")
    private float z;

    /**
     * X Velocity in m/s (North)
     */
    @JsonProperty("vx")
    private float vx;

    /**
     * Y Velocity in m/s (East)
     */
    @JsonProperty("vy")
    private float vy;

    /**
     * Z Velocity in m/s (Down)
     */
    @JsonProperty("vz")
    private float vz;

    // No-args constructor
    public LocalPositionNed() {
    }

    // All-args constructor
    public LocalPositionNed(long timeBootMs, float x, float y, float z, float vx, float vy, float vz) {
        this.timeBootMs = timeBootMs;
        this.x = x;
        this.y = y;
        this.z = z;
        this.vx = vx;
        this.vy = vy;
        this.vz = vz;
    }

    // Getters and Setters

    public long getTimeBootMs() {
        return timeBootMs;
    }

    public void setTimeBootMs(long timeBootMs) {
        this.timeBootMs = timeBootMs;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public float getVx() {
        return vx;
    }

    public void setVx(float vx) {
        this.vx = vx;
    }

    public float getVy() {
        return vy;
    }

    public void setVy(float vy) {
        this.vy = vy;
    }

    public float getVz() {
        return vz;
    }

    public void setVz(float vz) {
        this.vz = vz;
    }

    @Override
    public String toString() {
        return "LocalPositionNed{" +
                "timeBootMs=" + timeBootMs +
                ", x=" + x +
                ", y=" + y +
                ", z=" + z +
                ", vx=" + vx +
                ", vy=" + vy +
                ", vz=" + vz +
                '}';
    }
}
