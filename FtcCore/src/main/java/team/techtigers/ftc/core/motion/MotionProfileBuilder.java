package team.techtigers.ftc.core.motion;

/**
 * Class that can build a motion profile based on certain constants
 */
public class MotionProfileBuilder {
    double distance;
    double duration;
    double maxVelocity;
    double maxAcceleration;
    double jerk;
    double highestVelocity;
    double requiredAcceleration;
    double timeForAcceleration;
    double timeForConstantSpeed;
    double maxAcc;
    double timeForConstantJerk;
    double timeForZeroJerk;

    /**
     * Create a MotionProfileBuilder
     * @param distance The required distance
     * @param duration The required duration
     * @param maxVelocity The maximum velocity the robot is allowed to reach
     * @param maxAcceleration The maximum acceleration the robot is allowed to reach
     * @param jerk The jerk
     */
    public MotionProfileBuilder(double distance, double duration, double maxVelocity, double maxAcceleration, double jerk) {
        this.distance = distance;
        this.duration = duration;
        this.maxVelocity = maxVelocity;
        this.maxAcceleration = maxAcceleration;
        this.jerk = jerk;
    }

    /**
     * Initialize the properties of the Motion Profile for future use
     */
    public void init() {
        this.highestVelocity = 2 * this.distance / this.duration;
        this.requiredAcceleration = 2 * Math.pow(this.maxVelocity, 2) / (this.duration * (2 * this.maxVelocity - this.highestVelocity));
        this.timeForAcceleration = this.duration - this.distance / this.maxVelocity;
        this.timeForConstantSpeed = 2 * this.distance / this.maxVelocity - this.duration;
        double discriminant = Math.pow(this.timeForAcceleration, 2) - 4 * this.requiredAcceleration * this.timeForAcceleration / this.jerk;
        if (discriminant < 0) {
            throw new IllegalArgumentException("Impossible to create a motion profile with given values. Try increasing jerk.");
        }
        this.maxAcc = jerk * (timeForAcceleration + Math.sqrt(discriminant)) / 2;
        this.timeForConstantJerk = this.maxAcc / this.jerk;
        this.timeForZeroJerk = this.timeForAcceleration - 2 * this.timeForConstantJerk;
    }

    /**
     * Build the motion profile
     * @return the required motion profile
     */
    public MotionProfile build() {
        init();
        MotionSegment m1 = new MotionSegment(0, 0, 0, this.jerk, this.timeForConstantJerk);
        MotionState m1Final = m1.getFinalMotionState();
        MotionSegment m2 = new MotionSegment(m1Final.VELOCITY, m1Final.ACCELERATION, m1Final.POSITION, 0, this.timeForZeroJerk);
        MotionState m2Final = m2.getFinalMotionState();
        MotionSegment m3 = new MotionSegment(m2Final.VELOCITY, m2Final.ACCELERATION, m2Final.POSITION, -this.jerk, this.timeForConstantJerk);
        MotionState m3Final = m3.getFinalMotionState();
        MotionSegment m4 = new MotionSegment(m3Final.VELOCITY, m3Final.ACCELERATION, m3Final.POSITION, 0, this.timeForConstantSpeed);
        MotionState m4Final = m4.getFinalMotionState();
        MotionSegment m5 = new MotionSegment(m4Final.VELOCITY, m4Final.ACCELERATION, m4Final.POSITION, -this.jerk, this.timeForConstantJerk);
        MotionState m5Final = m5.getFinalMotionState();
        MotionSegment m6 = new MotionSegment(m5Final.VELOCITY, m5Final.ACCELERATION, m5Final.POSITION, 0, this.timeForZeroJerk);
        MotionState m6Final = m6.getFinalMotionState();
        MotionSegment m7 = new MotionSegment(m6Final.VELOCITY, m6Final.ACCELERATION, m6Final.POSITION, this.jerk, this.timeForConstantJerk);

        MotionSegment[] segments =  new MotionSegment[]{
            m1, m2, m3, m4, m5, m6, m7
        };

        return new MotionProfile(segments, this.duration);
    }
}