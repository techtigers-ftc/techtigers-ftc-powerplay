package team.techtigers.ftc.core.motion;

public class MotionProfileBuilder {
    private MotionProfileBuilder() {}

    /**
     * Initialize the properties of the Motion Profile for future use
     */
    private static double[] calculateDurations(double distance, double duration, double limitVelocity,
                                              double maxAcceleration, double jerk) {
        // TODO: Create exceptions for bad values in calculations
        // TODO: Comment calculations
        double peakVelocity = 2 * distance / duration;
        double maxVelocity = Math.min(peakVelocity, limitVelocity);
        double requiredAcceleration = (2 * Math.pow(maxVelocity, 2)) / duration * (2 * maxVelocity - peakVelocity);
        double timeForAcceleration = maxVelocity/requiredAcceleration;
        // Effective Velocity with jerk included
        double effectiveJerkVelocity = maxVelocity - Math.pow(requiredAcceleration, 2)/jerk;
        double effectiveJerkAcceleration = effectiveJerkVelocity/timeForAcceleration;

        // Taken out of the adjusted acceleration quadratic to make calculations easier
        double kConstant = timeForAcceleration * jerk;
        double discriminant = Math.pow(kConstant, 2) - 4 * effectiveJerkAcceleration * kConstant;
        if (discriminant < 0) {
            throw new IllegalArgumentException("Impossible to create a motion profile with given values. " +
                    "Try increasing jerk.");
        }
        double finalAcceleration = Math.min((kConstant + Math.sqrt(discriminant))/2,
                (kConstant - Math.sqrt(discriminant)/2));

        // Calculate final durations for segments
        double timeForJerk = finalAcceleration/jerk;
        double timeForZeroJerk = timeForAcceleration - 2 * timeForJerk;
        double timeForConstantVelocity = duration - 2 * timeForAcceleration;

        return new double[] {timeForJerk, timeForZeroJerk, timeForConstantVelocity};
    }

    /**
     * Build the motion profile
     * @return the required motion profile
     */
    public static MotionProfile build(double distance, double duration, double limitVelocity,
                               double maxAcceleration, double jerk) {
        double[] durations = calculateDurations(distance, duration, limitVelocity, maxAcceleration, jerk);

        double timeForJerk = durations[0];
        double timeForZeroJerk = durations[1];
        double timeForConstantVelocity = durations[2];

        MotionSegment m1 = new MotionSegment(0, 0, 0, jerk, timeForJerk);
        MotionState m1Final = m1.getFinalMotionState();
//
//        MotionSegment m0 = new MotionSegment(0,0,0,0,0,);
//        MotionSegment m1 = m0.createNextSegment()
//        MotionSegment m2 = m1.createNextSegment(duration, jerk);
//        MotionSegment m3 = m2.createNextSegment(duration, jerk);

        MotionSegment m2 = new MotionSegment(m1Final.velocity, m1Final.acceleration, m1Final.position, 0, timeForZeroJerk);
        MotionState m2Final = m2.getFinalMotionState();

        MotionSegment m3 = new MotionSegment(m2Final.velocity, m2Final.acceleration, m2Final.position, -jerk, timeForJerk);
        MotionState m3Final = m3.getFinalMotionState();

        MotionSegment m4 = new MotionSegment(m3Final.velocity, m3Final.acceleration, m3Final.position, 0, timeForConstantVelocity);
        MotionState m4Final = m4.getFinalMotionState();

        MotionSegment m5 = new MotionSegment(m4Final.velocity, m4Final.acceleration, m4Final.position, -jerk, timeForJerk);
        MotionState m5Final = m5.getFinalMotionState();

        MotionSegment m6 = new MotionSegment(m5Final.velocity, m5Final.acceleration, m5Final.position, 0, timeForZeroJerk);
        MotionState m6Final = m6.getFinalMotionState();

        MotionSegment m7 = new MotionSegment(m6Final.velocity, m6Final.acceleration, m6Final.position, jerk, timeForJerk);

        MotionSegment[] segments =  new MotionSegment[]{
            m1, m2, m3, m4, m5, m6, m7
        };

        return new MotionProfile(segments, duration);
    }
}