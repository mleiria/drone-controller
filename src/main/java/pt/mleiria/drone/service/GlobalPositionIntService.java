package pt.mleiria.drone.service;

import pt.mleiria.drone.entity.GlobalPositionIntEntity;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;

public interface GlobalPositionIntService {

    GlobalPositionIntEntity saveGlobalPositionInt(final GlobalPositionInt globalPositionInt);
}
