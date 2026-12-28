package pt.mleiria.drone.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EntityScan("pt.mleiria")
@EnableJpaRepositories("pt.mleiria")
public class JpaConfig {
}
