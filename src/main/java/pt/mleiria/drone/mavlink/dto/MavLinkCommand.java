package pt.mleiria.drone.mavlink.dto;

public enum MavLinkCommand {

    MAV_CMD_COMPONENT_ARM_DISARM (400);


    private final int value;

    MavLinkCommand(int value) {
        this.value = value;
    }

    public int value() {
        return value;
    }

}
