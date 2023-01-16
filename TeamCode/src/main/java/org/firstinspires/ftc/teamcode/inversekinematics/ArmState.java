package org.firstinspires.ftc.teamcode.inversekinematics;

/**
 * Records the servo values of a certain arm position
 */
public class ArmState {
    public final double slidePos;
    public final double rotationPos;
    public final double basePos;
    public final double jointPos;

    /**
     * Initializes an ArmState
     * @param slidePos The position of the vertical slides
     * @param rotationPos The position of the rotation servo
     * @param basePos The position of the base servo
     * @param jointPos The position of the joint servo
     */
    public ArmState(double slidePos, double rotationPos, double basePos, double jointPos) {
        this.slidePos = slidePos;
        this.rotationPos = rotationPos;
        this.basePos = basePos;
        this.jointPos = jointPos;
    }
}
