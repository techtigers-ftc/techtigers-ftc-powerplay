package team.techtigers.ftc.core.motion;

/**
 * The state of the robot at a given time
 */
public class MotionState {
    public final double velocity;
    public final double acceleration;
    public final double position;

    /**
     * Initializes the motion state
     *
     * @param velocity     Velocity of the robot
     * @param acceleration Acceleration of the robot
     * @param position     Position of the robot
     */
    public MotionState(double velocity, double acceleration, double position) {
        this.velocity = velocity;
        this.acceleration = acceleration;
        this.position = position;
    }
}