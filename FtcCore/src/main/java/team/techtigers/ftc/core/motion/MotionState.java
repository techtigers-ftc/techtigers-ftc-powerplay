package team.techtigers.ftc.core.motion;

/**
 * A brick containing data about position, velocity, and acceleration
 */
public class MotionState {
    public final double POSITION;
    public final double VELOCITY;
    public final double ACCELERATION;

    public MotionState(double acceleration, double velocity, double position) {
        this.POSITION = position;
        this.VELOCITY = velocity;
        this.ACCELERATION = acceleration;
    }
}