package pt.mleiria.drone.mavlink.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * This message typically contains the outputs of the navigation controller (the "desired" state vs. the error).
 * <p>
 * Note that unlike the raw ATTITUDE message (which uses radians), NAV_CONTROLLER_OUTPUT typically reports roll and pitch in degrees.
 */
public class NavControllerOutput {

    /**
     * Current desired roll in degrees
     */
    @JsonProperty("nav_roll")
    private float navRoll;

    /**
     * Current desired pitch in degrees
     */
    @JsonProperty("nav_pitch")
    private float navPitch;

    /**
     * Current desired heading in degrees
     */
    @JsonProperty("nav_bearing")
    private int navBearing;

    /**
     * Bearing to current waypoint/target in degrees
     */
    @JsonProperty("target_bearing")
    private int targetBearing;

    /**
     * Distance to active waypoint in meters
     */
    @JsonProperty("wp_dist")
    private int wpDist;

    /**
     * Altitude error in meters
     */
    @JsonProperty("alt_error")
    private float altError;

    /**
     * Airspeed error in m/s
     */
    @JsonProperty("aspd_error")
    private float aspdError;

    /**
     * Crosstrack error in meters
     */
    @JsonProperty("xtrack_error")
    private float xtrackError;

    // No-args constructor
    public NavControllerOutput() {
    }

    // All-args constructor
    public NavControllerOutput(float navRoll, float navPitch, int navBearing, int targetBearing, int wpDist, float altError, float aspdError, float xtrackError) {
        this.navRoll = navRoll;
        this.navPitch = navPitch;
        this.navBearing = navBearing;
        this.targetBearing = targetBearing;
        this.wpDist = wpDist;
        this.altError = altError;
        this.aspdError = aspdError;
        this.xtrackError = xtrackError;
    }

    // Getters and Setters

    public float getNavRoll() {
        return navRoll;
    }

    public void setNavRoll(float navRoll) {
        this.navRoll = navRoll;
    }

    public float getNavPitch() {
        return navPitch;
    }

    public void setNavPitch(float navPitch) {
        this.navPitch = navPitch;
    }

    public int getNavBearing() {
        return navBearing;
    }

    public void setNavBearing(int navBearing) {
        this.navBearing = navBearing;
    }

    public int getTargetBearing() {
        return targetBearing;
    }

    public void setTargetBearing(int targetBearing) {
        this.targetBearing = targetBearing;
    }

    public int getWpDist() {
        return wpDist;
    }

    public void setWpDist(int wpDist) {
        this.wpDist = wpDist;
    }

    public float getAltError() {
        return altError;
    }

    public void setAltError(float altError) {
        this.altError = altError;
    }

    public float getAspdError() {
        return aspdError;
    }

    public void setAspdError(float aspdError) {
        this.aspdError = aspdError;
    }

    public float getXtrackError() {
        return xtrackError;
    }

    public void setXtrackError(float xtrackError) {
        this.xtrackError = xtrackError;
    }

    @Override
    public String toString() {
        return "NavControllerOutput{" +
                "navRoll=" + navRoll +
                ", navPitch=" + navPitch +
                ", navBearing=" + navBearing +
                ", targetBearing=" + targetBearing +
                ", wpDist=" + wpDist +
                ", altError=" + altError +
                ", aspdError=" + aspdError +
                ", xtrackError=" + xtrackError +
                '}';
    }
}
