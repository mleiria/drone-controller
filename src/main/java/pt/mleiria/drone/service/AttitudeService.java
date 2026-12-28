package pt.mleiria.drone.service;

import pt.mleiria.drone.entity.AttitudeEntity;
import pt.mleiria.drone.mavlink.dto.Attitude;

import java.util.List;

public interface AttitudeService {

    AttitudeEntity saveAttitude(final Attitude attitude);

    List<Attitude> findAll();

    long count();
}
