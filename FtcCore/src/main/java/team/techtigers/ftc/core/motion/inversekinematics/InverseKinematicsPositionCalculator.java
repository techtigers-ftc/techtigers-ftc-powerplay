package team.techtigers.ftc.core.motion.inversekinematics;

// TODO: Write unit tests for this class
/**
 * Utility class used to calculate base inverse kinematics actions
 */
public class InverseKinematicsPositionCalculator {

    /**
     * Will calculate servo values for a 2 joint movement to a specific point (in inches)
     * @param x The x-coordinate of the targeted point
     * @param y The y-coordinate of the targeted point
     * @param l1 The length of the first joint
     * @param l2 The length of the second joint
     * @param pose The original pose of the system
     * @return An array with 2 target servo values, in the order of the joint closest to the robot first
     */
    public static double[] calculateTwoJoints(double x, double y, double l1, double l2, Pose2D pose) {

        double q2num = Math.pow(x - pose.x, 2) + Math.pow(y - pose.y, 2) - Math.pow(l1, 2) - Math.pow(l2, 2);
        double q2dem = 2*l1*l2;
        double ratio = Math.min(q2num/q2dem, 1);
        double q2 = Math.PI + Math.acos(-ratio);

        double q1 = Math.atan2(y - pose.y, x - pose.x) - Math.atan2(l2 * Math.sin(q2), (l1 + l2 * Math.cos(q2)));

//        System.out.println("x: " + (x - pose.x));
//        System.out.println("y: " + (y - pose.y));
//        System.out.println("ratio: " + ratio);
        System.out.println("Q1: " + Math.toDegrees(q1));
        System.out.println("Q2: " + Math.toDegrees(q2));
        System.out.println("Q1 num: " + l2 * Math.sin(q2));
        System.out.println("l1 " + l1);
        System.out.println("l2 " + l2);
        System.out.println("Cos q2 " + Math.cos(q2));
        System.out.println("Q1 den: " + l1 + l2 * Math.cos(q2));

        return new double[]{q1, q2};
    }

    /**
     * Will calculate servo values for a 2 joint movement to a specific point
     * @param x The x-coordinate of the targeted point
     * @param y The y-coordinate of the targeted point
     * @param pose The original pose of the system
     * @return An angle for the system to orient to (in radians)
     */
    public static double calculateRotation(double x, double y, Pose2D pose) {

        double totalAngle = Math.atan2(y - pose.y, x - pose.x);

        System.out.println("Rotation Angle: " + totalAngle);

        return totalAngle - pose.orientation;
    }
}
