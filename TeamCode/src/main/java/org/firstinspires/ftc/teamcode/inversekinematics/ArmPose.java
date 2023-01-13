package org.firstinspires.ftc.teamcode.inversekinematics;

public class ArmPose {
    public final double slidePos;
    public final double rotationPos;
    public final double basePos;
    public final double jointPos;

    /**
     * Initializes an ArmPose
     * @param slidePos The position of the vertical slides
     * @param rotationPos The position of the rotation servo
     * @param basePos The position of the base servo
     * @param jointPos The position of the joint servo
     */
    public ArmPose(double slidePos, double rotationPos, double basePos, double jointPos) {
        this.slidePos = slidePos;
        this.rotationPos = rotationPos;
        this.basePos = basePos;
        this.jointPos = jointPos;
    }
}
