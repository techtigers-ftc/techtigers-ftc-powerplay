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
     * @return An array with 2 target servo values, in the order of the joint closest to the robot first
     */
    public static double[] calculateTwoJoints(double x, double y, double l1, double l2) {
        double q2num = Math.pow(x, 2) + Math.pow(y, 2) - Math.pow(l1, 2) - Math.pow(l2, 2);
        double q2dem = 2*l1*l2;
        double q2 = Math.acos(q2num/q2dem);

        double q1 = Math.atan2(y, x) - Math.atan(l2 * Math.sin(q2) / (l1 + l2 * Math.cos(q2)));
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
        return totalAngle - pose.orientation;
    }
}
