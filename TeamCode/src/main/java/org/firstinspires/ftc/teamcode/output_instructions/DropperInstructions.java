package org.firstinspires.ftc.teamcode.output_instructions;

/**
 * Contains the instructions for the driver
 */
public class DropperInstructions implements ISlidesInstructions {
    private final double rotationPosition;
    private final double basePosition;
    private final double jointPosition;
    private final double clawPosition;
    private final double slidePower;


    /**
     * @param rotationPosition Position of rotation servo
     * @param basePosition Position of base servos
     * @param jointPosition Position of joint servo
     * @param clawPosition Position of claw servo
     * @param slidePower Power applied to vertical slides
     */
    public DropperInstructions(double rotationPosition, double basePosition, double jointPosition,
                               double clawPosition, double slidePower) {

        this.rotationPosition = rotationPosition;
        this.basePosition = basePosition;
        this.jointPosition = jointPosition;
        this.clawPosition = clawPosition;
        this.slidePower = slidePower;
    }

    @Override
    public double getSlidePower() {
        return slidePower;
    }

    /**
     * @return The targeted position of the rotation servo
     */
    public double getRotationPosition() {
        return rotationPosition;
    }

    /**
     * @return The targeted position of the base servo
     */
    public double getBasePosition() {
        return basePosition;
    }

    /**
     * @return The targeted position of the joint servo
     */
    public double getJointPosition() {
        return jointPosition;
    }

    /**
     * @return The targeted position of the claw servo
     */
    public double getClawPosition() {
        return clawPosition;
    }
}