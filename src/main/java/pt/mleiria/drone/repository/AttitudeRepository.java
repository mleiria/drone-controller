package pt.mleiria.drone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.mleiria.drone.entity.AttitudeEntity;

public interface AttitudeRepository extends JpaRepository<AttitudeEntity, Long> {


}
