package pt.mleiria.drone.service;

import org.springframework.stereotype.Service;
import pt.mleiria.drone.entity.GlobalPositionIntEntity;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.repository.GlobalPositionIntRepository;

import static pt.mleiria.drone.utils.DtoMapper.mapGPIToGPIEntity;

@Service
public class GlobalPositionIntServiceImpl implements GlobalPositionIntService {

    private final GlobalPositionIntRepository globalPositionIntRepository;

    public GlobalPositionIntServiceImpl(final GlobalPositionIntRepository globalPositionIntRepository) {
        this.globalPositionIntRepository = globalPositionIntRepository;
    }

    @Override
    public GlobalPositionIntEntity saveGlobalPositionInt(GlobalPositionInt globalPositionInt) {
        return globalPositionIntRepository.save(mapGPIToGPIEntity.apply(globalPositionInt));
    }
}
