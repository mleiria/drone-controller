package pt.mleiria.drone.service;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;
import pt.mleiria.drone.entity.LocationEntity;
import pt.mleiria.drone.model.Location;
import pt.mleiria.drone.repository.LocationRepository;
import pt.mleiria.drone.utils.DtoMapper;

@Service
public class LocationServiceImpl implements LocationService {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final LocationRepository locationRepository;


    public LocationServiceImpl(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public LocationEntity saveLocation(final Location location) {
        final LocationEntity locationEntity = locationRepository.save(DtoMapper.mapLocationToLocationEntity.apply(location));
        logger.info("Saving location: " + locationEntity);
        return locationEntity;
    }
}
