package pt.mleiria.drone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.mleiria.drone.entity.GlobalPositionIntEntity;

public interface GlobalPositionIntRepository extends JpaRepository<GlobalPositionIntEntity, Long> {
}
