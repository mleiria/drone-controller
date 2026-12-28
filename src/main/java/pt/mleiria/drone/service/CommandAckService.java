package pt.mleiria.drone.service;

import pt.mleiria.drone.entity.CommandAckEntity;
import pt.mleiria.drone.mavlink.dto.CommandAck;

public interface CommandAckService {

    CommandAckEntity saveCommandAck(final CommandAck commandAck);
}
