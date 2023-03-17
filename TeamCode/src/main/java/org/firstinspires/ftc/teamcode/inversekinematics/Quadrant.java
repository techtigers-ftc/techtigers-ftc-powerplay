package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * Represents a quadrant in the field for IK drops
 */
public class Quadrant {
    public final Junction bottomLeft;
    public final Junction topRight;
    public final Junction[] junctions;

    /**
     * Sets the values needed for a quadrant
     *
     * @param bottomLeft The bottom left junction of the quadrant
     * @param topRight   The top right junction of the quadrant
     * @param junctions  The junctions contained in the quadrant. Order will be:
     *                   Down pole, Left pole, Center pole, Right pole, Up pole
     *                   As relative to the red side. Ground junctions are ignored.
     */
    public Quadrant(Junction bottomLeft, Junction topRight, Junction[] junctions) {
        this.bottomLeft = bottomLeft;
        this.topRight = topRight;
        this.junctions = junctions;
    }
}
