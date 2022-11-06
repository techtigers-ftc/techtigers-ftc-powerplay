package team.techtigers.ftc.core.motion;

public class MotionState {
    public final double velocity;
    public final double acceleration;
    public final double position;

    public MotionState(double velocity, double acceleration, double position) {
        this.velocity = velocity;
        this.acceleration = acceleration;
        this.position = position;
    }
}