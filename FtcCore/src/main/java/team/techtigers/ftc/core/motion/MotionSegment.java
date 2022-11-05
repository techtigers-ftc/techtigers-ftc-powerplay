package team.techtigers.ftc.core.motion;

/**
 * A part of a motion profile, described using its initial conditions (in velocity and acceleration)
 * and its jerk and duration
 */
public class MotionSegment {
    private double initialVelocity;
    private double initialAcceleration;
    private double initialPosition;
    private double jerk;
    private double duration;

    public MotionSegment(double initialVelocity, double initialAcceleration, double initialPosition, double jerk, double duration) {
        this.initialVelocity = initialVelocity;
        this.initialAcceleration = initialAcceleration;
        this.initialPosition = initialPosition;
        this.jerk = jerk;
        this.duration = duration;
    }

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
                this.initialAcceleration * Math.pow(time, 2) + 1/3 * this.jerk * Math.pow(time, 3);
        return new MotionState(acceleration, velocity, position);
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
}
