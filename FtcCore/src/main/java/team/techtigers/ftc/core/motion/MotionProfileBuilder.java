package team.techtigers.ftc.core.motion;

import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;

/**
 * Class that can build a motion profile based on certain constants
 */
public class MotionProfileBuilder {
    private MotionProfileBuilder() {}

    /**
     * Initialize the properties of the Motion Profile for future use
     */
    private static double[] calculateSegmentParams(double distance, double duration, double limitVelocity,
                                              double limitAcceleration) throws InvalidMotionProfileCalculationException {
        // Calculate peak and max velocities. Max is the minimum of peak and limit.
        double peakVelocity = 2 * distance / duration;
        double maxVelocity = Math.min(peakVelocity, limitVelocity);

        // Check if peakVelocity is too high
        if (peakVelocity > 2 * maxVelocity) {
            throw new InvalidMotionProfileCalculationException("Peak Velocity is too high");
        }

        // Calculate Required Acceleration and time for acceleration
        double timeForAcceleration = duration - distance/maxVelocity;
        timeForAcceleration = Double.isNaN(timeForAcceleration)? 0: timeForAcceleration;
        double effectiveAcceleration = maxVelocity/timeForAcceleration;
        effectiveAcceleration = Double.isNaN(effectiveAcceleration)? 0: effectiveAcceleration;

        // Calculate jerk (When assuming the discriminant of the acceleration quadratic is 0)
        double jerk = (4 * effectiveAcceleration) / timeForAcceleration;
        jerk = Double.isNaN(jerk)? 0: jerk;

        // Check if acceleration is too high
        double requiredAcceleration = (timeForAcceleration * jerk) / 2.0;
        if (requiredAcceleration > limitAcceleration) {
            throw new InvalidMotionProfileCalculationException("Acceleration is too high");
        }

        /* Calculate final durations for segments (Note: There is 0 time for constant acceleration.
           This is part of our calculation of jerk to minimize acceleration */
        double timeForJerk = timeForAcceleration/2.0;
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

        MotionSegment m0 = new MotionSegment(0, 0, 0, 0, 0);
        MotionSegment m1 = m0.getNextSegment(timeForJerk, jerk);
        MotionSegment m2 = m1.getNextSegment(timeForJerk, -jerk);
        MotionSegment m3 = m2.getNextSegment(timeForConstantVelocity, 0);
        MotionSegment m4 = m3.getNextSegment(timeForJerk, -jerk);
        MotionSegment m5 = m4.getNextSegment(timeForJerk, jerk);

        MotionSegment[] segments =  new MotionSegment[]{
            m1, m2, m3, m4, m5
        };

        int counter = 0;
        for (MotionSegment segment: segments) {
            segment.print(++counter);
        }
        m5.printFinal();


        return new MotionProfile(segments, duration);
    }
}