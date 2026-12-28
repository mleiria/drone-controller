package pt.mleiria.drone.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity(name = "global_position_int")
public class GlobalPositionIntEntity {

    @Id
    @GeneratedValue
    private long id;

    @JsonProperty("time_boot_ms")
    private long timeBootMs;

    /**
     * Latitude, expressed as degrees * 1E7
     */
    @JsonProperty("lat")
    private int lat;

    /**
     * Longitude, expressed as degrees * 1E7
     */
    @JsonProperty("lon")
    private int lon;

    /**
     * Altitude (AMSL), expressed in millimeters
     */
    @JsonProperty("alt")
    private int alt;

    /**
     * Altitude above home, expressed in millimeters
     */
    @JsonProperty("relative_alt")
    private int relativeAlt;

    /**
     * Ground X Speed (Latitude, positive north), expressed in cm/s
     */
    @JsonProperty("vx")
    private int vx;

    /**
     * Ground Y Speed (Longitude, positive east), expressed in cm/s
     */
    @JsonProperty("vy")
    private int vy;

    /**
     * Ground Z Speed (positive down), expressed in cm/s
     */
    @JsonProperty("vz")
    private int vz;

    /**
     * Vehicle heading (yaw angle), 0.0..359.99 degrees.
     * Expressed in centi-degrees (deg * 100)
     */
    @JsonProperty("hdg")
    private int hdg;

    // No-args constructor
    public GlobalPositionIntEntity() {
    }

    // All-args constructor
    public GlobalPositionIntEntity(long timeBootMs, int lat, int lon, int alt, int relativeAlt, int vx, int vy, int vz, int hdg) {
        this.timeBootMs = timeBootMs;
        this.lat = lat;
        this.lon = lon;
        this.alt = alt;
        this.relativeAlt = relativeAlt;
        this.vx = vx;
        this.vy = vy;
        this.vz = vz;
        this.hdg = hdg;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getTimeBootMs() {
        return timeBootMs;
    }

    public void setTimeBootMs(long timeBootMs) {
        this.timeBootMs = timeBootMs;
    }

    public int getLat() {
        return lat;
    }

    public void setLat(int lat) {
        this.lat = lat;
    }

    public int getLon() {
        return lon;
    }

    public void setLon(int lon) {
        this.lon = lon;
    }

    public int getAlt() {
        return alt;
    }

    public void setAlt(int alt) {
        this.alt = alt;
    }

    public int getRelativeAlt() {
        return relativeAlt;
    }

    public void setRelativeAlt(int relativeAlt) {
        this.relativeAlt = relativeAlt;
    }

    public int getVx() {
        return vx;
    }

    public void setVx(int vx) {
        this.vx = vx;
    }

    public int getVy() {
        return vy;
    }

    public void setVy(int vy) {
        this.vy = vy;
    }

    public int getVz() {
        return vz;
    }

    public void setVz(int vz) {
        this.vz = vz;
    }

    public int getHdg() {
        return hdg;
    }

    public void setHdg(int hdg) {
        this.hdg = hdg;
    }
}
