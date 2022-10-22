package team.techtigers.ftc.core.motion;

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
        MotionSegment m2 = new MotionSegment(m1Final.velocity, m1Final.acceleration, m1Final.position, 0, this.timeForZeroJerk);
        MotionState m2Final = m2.getFinalMotionState();
        MotionSegment m3 = new MotionSegment(m2Final.velocity, m2Final.acceleration, m2Final.position, -this.jerk, this.timeForConstantJerk);
        MotionState m3Final = m3.getFinalMotionState();
        MotionSegment m4 = new MotionSegment(m3Final.velocity, m3Final.acceleration, m3Final.position, 0, this.timeForConstantSpeed);
        MotionState m4Final = m4.getFinalMotionState();
        MotionSegment m5 = new MotionSegment(m4Final.velocity, m4Final.acceleration, m4Final.position, -this.jerk, this.timeForConstantJerk);
        MotionState m5Final = m5.getFinalMotionState();
        MotionSegment m6 = new MotionSegment(m5Final.velocity, m5Final.acceleration, m5Final.position, 0, this.timeForZeroJerk);
        MotionState m6Final = m6.getFinalMotionState();
        MotionSegment m7 = new MotionSegment(m6Final.velocity, m6Final.acceleration, m6Final.position, this.jerk, this.timeForConstantJerk);

        MotionSegment[] segments =  new MotionSegment[]{
            m1, m2, m3, m4, m5, m6, m7
        };

        return new MotionProfile(segments, this.duration);
    }
}