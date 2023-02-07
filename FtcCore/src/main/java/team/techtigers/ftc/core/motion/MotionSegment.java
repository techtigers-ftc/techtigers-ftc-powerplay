package team.techtigers.ftc.core.motion;

/**
 * A part of a motion profile, described using its initial conditions (in velocity and acceleration)
 * and its jerk and duration
 */
public class MotionSegment {
    private final double initialVelocity;
    private final double initialAcceleration;
    private final double initialPosition;
    private final double jerk;
    private final double duration;

    /**
     * Initializes the motion segment
     * @param initialVelocity The starting velocity of the segment
     * @param initialAcceleration The starting acceleration of the segment
     * @param initialPosition The starting position of the segment
     * @param jerk The jerk applied during the segment
     * @param duration The duration of the segment
     */
    public MotionSegment(double initialVelocity, double initialAcceleration, double initialPosition, double jerk, double duration) {
        this.initialVelocity = initialVelocity;
        this.initialAcceleration = initialAcceleration;
        this.initialPosition = initialPosition;
        this.jerk = jerk;
        this.duration = duration;
    }

    /**
     * @return The duration of the segment
     */
    public double getDuration() {
        return this.duration;
    }

    /**
     * Get the required velocity at a given time from the beginning of this segment
     * @param time The required time
     * @return Return the required velocity
     */
    public MotionState getMotionState(double time) {
        double acceleration = this.initialAcceleration + this.jerk * time;
        double velocity = this.initialVelocity + this.initialAcceleration * time + 0.5 *
                this.jerk * Math.pow(time, 2);
        double position = this.initialPosition + this.initialVelocity * time + 0.5 *
                this.initialAcceleration * Math.pow(time, 2) + 1/3.0 * this.jerk * Math.pow(time, 3);
        return new MotionState(velocity, acceleration, position);
    }

    /**
     * Get the motion state at the end of this segment
     * @return Return the final motion state
     */
    private MotionState getFinalMotionState() {
        return this.getMotionState(this.duration);
    }

    /**
     * Will return the next segment in a motion profile
     * @param duration The duration of the next segment
     * @param jerk The jerk of the next segment
     * @return The next segment
     */
    public MotionSegment getNextSegment(double duration, double jerk) {
        MotionState finalState = getFinalMotionState();

        return new MotionSegment(finalState.velocity, finalState.acceleration, finalState.position,
                jerk, duration);
    }

    public void print(int index) {

        System.out.println(
                index
                + " Position: " + this.initialPosition
                + " Velocity " + this.initialVelocity
                + " Acceleration " + this.initialAcceleration
                + " jerk " + this.jerk
                + " Duration " + this.duration);
    }

    public void printFinal() {
        System.out.println(
                "Final"
                        + " Position: " + this.getFinalMotionState().position
                        + " Velocity " + this.getFinalMotionState().velocity
                        + " Acceleration " + this.getFinalMotionState().acceleration);
    }
}
