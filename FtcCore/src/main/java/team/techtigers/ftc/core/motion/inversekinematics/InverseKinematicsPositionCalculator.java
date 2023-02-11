package team.techtigers.ftc.core.motion.inversekinematics;

// TODO: Write unit tests for this class
/**
 * Utility class used to calculate base inverse kinematics actions
 */
public class InverseKinematicsPositionCalculator {

    /**
     * Will calculate servo values for a 2 joint movement to a specific point (in inches)
     * @param x The x distance to the pole
     * @param y The height of the pole
     * @param l1 The length of the first joint
     * @param l2 The length of the second joint
     * @return An array with 2 target servo values, in the order of the joint closest to the robot first
     */
    public static double[] calculateTwoJoints(double x, double y, double l1, double l2) {

        double q2num = Math.pow(x, 2) + Math.pow(y, 2) - Math.pow(l1, 2) - Math.pow(l2, 2);
        double q2dem = 2*l1*l2;
        double ratio = Math.min(q2num/q2dem, 1);
        double q2 = Math.PI + Math.acos(-ratio);
        // TODO: Fix problems with 0 distance

        double q1 = Math.atan2(y, x) - Math.atan2(l2 * Math.sin(q2), (l1 + l2 * Math.cos(q2)));

        System.out.println("ratio: " + ratio);
        System.out.println("Q1 rads: " + q1);
        System.out.println("Q2 rads: " + q2);
        System.out.println("Adj Q1 degrees: " + Math.toDegrees(Math.PI/2 - q1));
        System.out.println("Adj Q2 degrees: " + (Math.toDegrees(q2 - Math.PI)));
//        System.out.println("Q1 num: " + l2 * Math.sin(q2));
//        System.out.println("l1 " + l1);
//        System.out.println("l2 " + l2);
//        System.out.println("Cos q2 " + Math.cos(q2));
//        System.out.println("Q1 den: " + l1 + l2 * Math.cos(q2));

        return new double[]{q1, q2};
    }

    /**
     * Will calculate servo values for a rotation to a specific point
     * @param x The delta x value of the target point
     * @param y The delta y value of the target point
     * @return An angle for the system to orient to (in radians)
     */
    public static double calculateRotation(double x, double y) {

        double totalAngle = Math.atan2(y, x);

        System.out.println("Rotation Angle: " + totalAngle);

        return totalAngle;
    }
}
