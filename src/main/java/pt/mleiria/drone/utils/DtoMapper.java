package pt.mleiria.drone.utils;

import pt.mleiria.bot.dto.RLearning;
import pt.mleiria.bot.entity.RLearningEntity;
import pt.mleiria.drone.entity.AttitudeEntity;
import pt.mleiria.drone.entity.CommandAckEntity;
import pt.mleiria.drone.entity.GlobalPositionIntEntity;
import pt.mleiria.drone.entity.LocationEntity;
import pt.mleiria.drone.mavlink.dto.Attitude;
import pt.mleiria.drone.mavlink.dto.CommandAck;
import pt.mleiria.drone.mavlink.dto.GlobalPositionInt;
import pt.mleiria.drone.model.Location;

import java.util.function.Function;

public class DtoMapper {

    public static final Function<RLearning, RLearningEntity> mapRLearningToRLearningEntity =
            rlearning -> {
                final RLearningEntity rLearningEntity = new RLearningEntity();
                rLearningEntity.setAction(rlearning.getAction());
                rLearningEntity.setDistCm(rlearning.getDistCm());
                rLearningEntity.setEpsilon(rlearning.getEpsilon());
                rLearningEntity.setLight(rlearning.getLight());
                rLearningEntity.setReward(rlearning.getReward());
                rLearningEntity.setSound(rlearning.getSound());
                rLearningEntity.setState(rlearning.getState());
                rLearningEntity.setStep(rlearning.getStep());
                rLearningEntity.setTachoB(rlearning.getTachoB());
                rLearningEntity.setTachoC(rlearning.getTachoC());
                rLearningEntity.setTouch(rlearning.getTouch());
                return rLearningEntity;
            };

    public static final Function<Location, LocationEntity> mapLocationToLocationEntity =
            location -> {
                final LocationEntity locationEntity = new LocationEntity();
                locationEntity.setAltitude(location.altitude());
                locationEntity.setLatitude(location.latitude());
                locationEntity.setLongitude(location.longitude());
                locationEntity.setTimestep(location.timestamp());
                return locationEntity;
            };

    public static final Function<Attitude, AttitudeEntity> mapAttitudeToAttitudeEntity =
            attitude -> {
                final AttitudeEntity attitudeEntity = new AttitudeEntity();
                attitudeEntity.setPitch(attitude.getPitch());
                attitudeEntity.setRoll(attitude.getRoll());
                attitudeEntity.setPitchSpeed(attitude.getPitchSpeed());
                attitudeEntity.setRollSpeed(attitude.getRollSpeed());
                attitudeEntity.setTimeBootMs(attitude.getTimeBootMs());
                attitudeEntity.setYaw(attitude.getYaw());
                attitudeEntity.setYawSpeed(attitude.getYawSpeed());
                return attitudeEntity;
            };

    public static final Function<AttitudeEntity, Attitude> mapAttitudeEntityToAttitude =
            attitudeEntity -> {
                final Attitude attitude = new Attitude();
                attitude.setPitch(attitudeEntity.getPitch());
                attitude.setRoll(attitudeEntity.getRoll());
                attitude.setPitchSpeed(attitudeEntity.getPitchSpeed());
                attitude.setRollSpeed(attitudeEntity.getRollSpeed());
                attitude.setTimeBootMs(attitudeEntity.getTimeBootMs());
                attitude.setYaw(attitudeEntity.getYaw());
                attitude.setYawSpeed(attitudeEntity.getYawSpeed());


                return attitude;
            };

    public static final Function<GlobalPositionInt, GlobalPositionIntEntity> mapGPIToGPIEntity =
            attitude -> {
                final GlobalPositionIntEntity globalPositionInt = new GlobalPositionIntEntity();
                globalPositionInt.setAlt(attitude.getAlt());
                globalPositionInt.setLat(attitude.getLat());
                globalPositionInt.setLon(attitude.getLon());
                globalPositionInt.setRelativeAlt(attitude.getRelativeAlt());
                globalPositionInt.setTimeBootMs(attitude.getTimeBootMs());
                globalPositionInt.setVx(attitude.getVx());
                globalPositionInt.setVy(attitude.getVy());
                globalPositionInt.setVz(attitude.getVz());
                globalPositionInt.setHdg(attitude.getHdg());
                return globalPositionInt;
            };

    public static final Function<CommandAck, CommandAckEntity> mapCommandAckToCommandAckEntity =
            commandAck -> {
                final CommandAckEntity commandAckEntity = new CommandAckEntity();
                commandAckEntity.setCommand(commandAck.getCommand());
                commandAckEntity.setProgress(commandAck.getProgress());
                commandAckEntity.setResult(commandAck.getResult());
                commandAckEntity.setResultParam2(commandAck.getResultParam2());
                commandAckEntity.setTargetComponent(commandAck.getTargetComponent());
                commandAckEntity.setTargetSystem(commandAck.getTargetSystem());
                return commandAckEntity;
            };


}
