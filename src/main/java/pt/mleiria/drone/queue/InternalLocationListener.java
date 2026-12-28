package pt.mleiria.drone.queue;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;
import pt.mleiria.drone.service.AttitudeService;
import pt.mleiria.drone.service.CommandAckService;
import pt.mleiria.drone.service.GlobalPositionIntService;
import pt.mleiria.drone.service.LocationService;

import static pt.mleiria.drone.utils.DtoMapper.mapAttitudeToAttitudeEntity;
import static pt.mleiria.drone.utils.DtoMapper.mapGPIToGPIEntity;

@Component
public class InternalLocationListener {
    private final Log logger = LogFactory.getLog(this.getClass());

    private final LocationService locationService;
    private final AttitudeService attitudeService;
    private final GlobalPositionIntService globalPositionIntService;
    private final CommandAckService commandAckService;


    public InternalLocationListener(final AttitudeService attitudeService, final LocationService locationService,
                                    final GlobalPositionIntService globalPositionIntService,
                                    final CommandAckService commandAckService) {
        this.locationService = locationService;
        this.attitudeService = attitudeService;
        this.globalPositionIntService = globalPositionIntService;
        this.commandAckService = commandAckService;
    }

    @EventListener
    public void handleAttitudeEvent(final Attitude attitude) {
        attitudeService.saveAttitude(attitude);
    }

    @EventListener
    public void handleGlobalPositionIntEvent(final GlobalPositionInt globalPositionInt) {
        globalPositionIntService.saveGlobalPositionInt(globalPositionInt);
    }

    @EventListener
    public void handleCommandAckEvent(final CommandAck commandAck) {
        commandAckService.saveCommandAck(commandAck);
    }


    @EventListener
    public void handleLocationEvent(Location location) {
        locationService.saveLocation(location);
    }

}
