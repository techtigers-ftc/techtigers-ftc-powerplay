package team.techtigers.ftc.core.motion;

import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;

public class MotionProfileBuilder {
    private MotionProfileBuilder() {}

    /**
     * Initialize the properties of the Motion Profile for future use
     */
    private static double[] calculateSegmentParams(double distance, double duration, double limitVelocity,
                                              double limitAcceleration) throws InvalidMotionProfileCalculationException {
        // TODO: Create exceptions for bad values in calculations
        // TODO: Comment calculations

        // Calculate peak and max velocities. Max is the minimum of peak and limit.
        double peakVelocity = 2 * distance / duration;
        double maxVelocity = Math.min(peakVelocity, limitVelocity);

        // Check if peakVelocity is too high
        if (peakVelocity >= 2 * maxVelocity) {
            throw new InvalidMotionProfileCalculationException("Peak Velocity is too high");
        }

        // Calculate Required Acceleration and time for acceleration
        double effectiveAcceleration = (2 * Math.pow(maxVelocity, 2)) / duration * (2 * maxVelocity - peakVelocity);
        double timeForAcceleration = maxVelocity/effectiveAcceleration;

        // Calculate jerk (When assuming the discriminant of the acceleration quadratic is 0)
        double jerk = (4 * effectiveAcceleration) / timeForAcceleration;

        // Check if acceleration is too high
        double requiredAcceleration = (timeForAcceleration * jerk) / 2;
        if (requiredAcceleration > limitAcceleration) {
            throw new InvalidMotionProfileCalculationException("Acceleration is too high");
        }


        /* Calculate final durations for segments (Note: There is 0 time for constant acceleration.
           This is part of our calculation of jerk to minimize acceleration */
        double timeForJerk = timeForAcceleration/2;
        double timeForConstantVelocity = duration - 2 * timeForAcceleration;

        return new double[] {timeForJerk, timeForConstantVelocity, jerk};
    }

    /**
     * Build the motion profile
     * @return The required motion profile
     */
    public static MotionProfile build(double distance, double duration, double limitVelocity,
                               double maxAcceleration) throws InvalidMotionProfileCalculationException {
        double[] durations = calculateSegmentParams(distance, duration, limitVelocity, maxAcceleration);

        double timeForJerk = durations[0];
        double timeForConstantVelocity = durations[1];
        double jerk = durations[2];

        MotionSegment m1 = new MotionSegment(0, 0, 0, jerk, timeForJerk);
        MotionState m1Final = m1.getFinalMotionState();

        MotionSegment m2 = new MotionSegment(m1Final.velocity, m1Final.acceleration, m1Final.position, -jerk, timeForJerk);
        MotionState m2Final = m2.getFinalMotionState();

        MotionSegment m3 = new MotionSegment(m2Final.velocity, m2Final.acceleration, m2Final.position, 0, timeForConstantVelocity);
        MotionState m3Final = m3.getFinalMotionState();

        MotionSegment m4 = new MotionSegment(m3Final.velocity, m3Final.acceleration, m3Final.position, -jerk, timeForJerk);
        MotionState m4Final = m4.getFinalMotionState();

        MotionSegment m5 = new MotionSegment(m4Final.velocity, m4Final.acceleration, m4Final.position, jerk, timeForJerk);

        MotionSegment[] segments =  new MotionSegment[]{
            m1, m2, m3, m4, m5
        };

        return new MotionProfile(segments, duration);
    }
}