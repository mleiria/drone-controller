package pt.mleiria.bot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.mleiria.bot.entity.RLearningEntity;

public interface BotRepository extends JpaRepository<RLearningEntity, Long> {

}
