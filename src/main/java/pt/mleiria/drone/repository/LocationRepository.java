package pt.mleiria.drone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.mleiria.drone.entity.LocationEntity;

public interface LocationRepository extends JpaRepository<LocationEntity, Long> {
}
