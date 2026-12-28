package pt.mleiria.drone.mavlink.dto;

public enum MavResult {

    MAV_RESULT_ACCEPTED(0),
    MAV_RESULT_TEMPORARY_REJECTED(1),
    MAV_RESULT_DENIED(2),
    MAV_RESULT_UNSUPPORTED(3),
    MAV_RESULT_FAILED(4),
    MAV_RESULT_IN_PROGRESS(5),
    MAV_RESULT_CANCELLED(6);

    private final int value;

    MavResult(final int value){
        this.value = value;
    }

    public int value(){
        return this.value;
    }

}
