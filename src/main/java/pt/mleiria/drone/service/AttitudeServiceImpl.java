package pt.mleiria.drone.service;

import org.springframework.stereotype.Service;
import pt.mleiria.drone.entity.AttitudeEntity;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.repository.AttitudeRepository;

import java.util.List;

import static pt.mleiria.drone.utils.DtoMapper.mapAttitudeEntityToAttitude;
import static pt.mleiria.drone.utils.DtoMapper.mapAttitudeToAttitudeEntity;

@Service
public class AttitudeServiceImpl implements AttitudeService {

    private final AttitudeRepository attitudeRepository;

    public AttitudeServiceImpl(final AttitudeRepository attitudeRepository) {
        this.attitudeRepository = attitudeRepository;
    }

    @Override
    public AttitudeEntity saveAttitude(Attitude attitude) {
        return attitudeRepository.save(mapAttitudeToAttitudeEntity.apply(attitude));
    }

    @Override
    public List<Attitude> findAll() {
        return attitudeRepository.findAll()
                .stream()
                .map(mapAttitudeEntityToAttitude)
                .toList();
    }

    @Override
    public long count() {
        return attitudeRepository.count();
    }
}
