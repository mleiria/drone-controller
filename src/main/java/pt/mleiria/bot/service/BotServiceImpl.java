package pt.mleiria.bot.service;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;
import pt.mleiria.bot.entity.RLearningEntity;
import pt.mleiria.bot.repository.BotRepository;

@Service
public class BotServiceImpl implements BotService {
    private final Log logger = LogFactory.getLog(this.getClass());
    private final BotRepository botRepository;

    public BotServiceImpl(BotRepository botRepository) {
        this.botRepository = botRepository;
    }
    public RLearningEntity saveRLearning(RLearningEntity rLearningEntity) {
        final RLearningEntity result = botRepository.save(rLearningEntity);
        logger.info(result);
        return result;
    }
}
