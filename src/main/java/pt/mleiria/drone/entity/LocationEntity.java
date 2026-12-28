package pt.mleiria.drone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity(name = "location")
public class LocationEntity {

    @Id
    @GeneratedValue
    private long id;

    private long timestep;
    private double latitude;
    private double longitude;
    private double altitude;


    public LocationEntity() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getTimestep() {
        return timestep;
    }

    public void setTimestep(long timestep) {
        this.timestep = timestep;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public double getAltitude() {
        return altitude;
    }

    public void setAltitude(double altitude) {
        this.altitude = altitude;
    }

    @Override
    public String toString() {
        return "LocationEntity{" +
                "id=" + id +
                ", timestep=" + timestep +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                ", altitude=" + altitude +
                '}';
    }
}
