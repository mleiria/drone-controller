package pt.mleiria.drone.mavlink.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

public class GlobalPositionInt {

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
    public GlobalPositionInt() {
    }

    // All-args constructor
    public GlobalPositionInt(long timeBootMs, int lat, int lon, int alt, int relativeAlt, int vx, int vy, int vz, int hdg) {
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

    // Getters and Setters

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

    /**
     * Helper method to get Latitude as standard double degrees.
     */
    public double getLatDegrees() {
        return lat / 1E7;
    }

    /**
     * Helper method to get Longitude as standard double degrees.
     */
    public double getLonDegrees() {
        return lon / 1E7;
    }

    /**
     * Helper method to get Relative Altitude in meters.
     */
    public double getRelativeAltMeters() {
        return relativeAlt / 1000.0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GlobalPositionInt that = (GlobalPositionInt) o;
        return timeBootMs == that.timeBootMs &&
                lat == that.lat &&
                lon == that.lon &&
                alt == that.alt &&
                relativeAlt == that.relativeAlt &&
                vx == that.vx &&
                vy == that.vy &&
                vz == that.vz &&
                hdg == that.hdg;
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeBootMs, lat, lon, alt, relativeAlt, vx, vy, vz, hdg);
    }

    @Override
    public String toString() {
        return "GlobalPositionInt{" +
                "timeBootMs=" + timeBootMs +
                ", lat=" + lat +
                ", lon=" + lon +
                ", alt=" + alt +
                ", relativeAlt=" + relativeAlt +
                ", vx=" + vx +
                ", vy=" + vy +
                ", vz=" + vz +
                ", hdg=" + hdg +
                '}';
    }
}