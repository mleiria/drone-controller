package pt.mleiria.drone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.mleiria.drone.entity.CommandAckEntity;

public interface CommandAckRepository extends JpaRepository<CommandAckEntity, Long> {
}
