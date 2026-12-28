package pt.mleiria.drone.service;

import pt.mleiria.drone.entity.LocationEntity;
import pt.mleiria.drone.model.Location;

public interface LocationService {

    LocationEntity saveLocation(final Location location);
}
