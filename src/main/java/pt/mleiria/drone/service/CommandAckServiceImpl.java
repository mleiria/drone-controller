package pt.mleiria.drone.service;

import org.springframework.stereotype.Service;
import pt.mleiria.drone.entity.CommandAckEntity;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.repository.CommandAckRepository;

import static pt.mleiria.drone.utils.DtoMapper.mapCommandAckToCommandAckEntity;

@Service
public class CommandAckServiceImpl implements CommandAckService{

    private final CommandAckRepository commandAckRepository;

    public CommandAckServiceImpl(final CommandAckRepository commandAckRepository){
        this.commandAckRepository = commandAckRepository;
    }
    @Override
    public CommandAckEntity saveCommandAck(final CommandAck commandAck) {
        return commandAckRepository.save(mapCommandAckToCommandAckEntity.apply(commandAck));
    }
}
