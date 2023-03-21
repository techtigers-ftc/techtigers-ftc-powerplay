package team.techtigers.ftc.core.motion.inversekinematics;

/**
 * Stores a 2 dimensional field position for a system
 */
public class Pose2D {
    public final double x;
    public final double y;
    public final double orientation;

    /**
     * Initializes a Pose2D
     *
     * @param x           The x position of the system
     * @param y           The y position of the system
     * @param orientation The orientation of the system
     */
    public Pose2D(double x, double y, double orientation) {
        this.x = x;
        this.y = y;
        this.orientation = orientation;
    }
}
