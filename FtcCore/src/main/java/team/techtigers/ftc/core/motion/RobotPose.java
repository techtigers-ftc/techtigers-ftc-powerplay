package team.techtigers.ftc.core.motion;

/**
 * Stores a position for the robot
 */
public class RobotPose {
    public final double x;
    public final double y;
    public final double orientation;

    /**
     * Initializes a RobotPose
     * @param x The x position of the robot on the field
     * @param y The y position of the robot on the field
     * @param orientation The orientation of the robot
     */
    public RobotPose(double x, double y, double orientation) {
        this.x = x;
        this.y = y;
        this.orientation = orientation;
    }
}
