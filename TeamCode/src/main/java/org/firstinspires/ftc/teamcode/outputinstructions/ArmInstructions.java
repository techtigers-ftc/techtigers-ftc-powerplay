package org.firstinspires.ftc.teamcode.outputinstructions;

import org.checkerframework.checker.units.qual.A;

/**
 * Contains the instructions for the driver
 */
public class ArmInstructions implements ISlidesInstructions {
    private final double rotationPosition;
    private final double basePosition;
    private final double jointPosition;
    private final double clawPosition;
    private final double slidePower;
    private final double slidePosition;
    private String command;


    /**
     * Constructor used when slides are in auto mode
     *
     * @param rotationPosition Position of rotation servo
     * @param basePosition Position of base servos
     * @param jointPosition Position of joint servo
     * @param clawPosition Position of claw servo
     * @param slidePower Power applied to vertical slides
     * @param slidePosition Position given for the vertical slides
     */
    public ArmInstructions(double rotationPosition, double basePosition, double jointPosition,
                           double clawPosition, double slidePower, double slidePosition) {

        this.rotationPosition = rotationPosition;
        this.basePosition = basePosition;
        this.jointPosition = jointPosition;
        this.clawPosition = clawPosition;
        this.slidePower = slidePower;
        this.slidePosition = slidePosition;
    }

    /**
     * @param rotationPosition Position of rotation servo
     * @param basePosition Position of base servos
     * @param jointPosition Position of joint servo
     * @param clawPosition Position of claw servo
     * @param slidePower Power applied to vertical slides
     */
    public ArmInstructions(double rotationPosition, double basePosition, double jointPosition,
                           double clawPosition, double slidePower) {

        this(rotationPosition, basePosition, jointPosition, clawPosition, slidePower, 0);
    }

    public static ArmInstructions createToggleModeInstruction() {
        ArmInstructions inst = new ArmInstructions(0, 0, 0, 0, 0);
        inst.command = "TOGGLE";
        return inst;
    }

    /**
     * Utility constructor to initialize positions using an array
     * @param values An array of values with defined positions for each output
     */
    public ArmInstructions(double[] values) {
        this(values[0], values[1], values[2], values[3], values[4]);
    }

    @Override
    public String getCommand() {
        return command;
    }

    @Override
    public double getSlidePower() {
        return slidePower;
    }

    /**
     * @return The targeted position of the vertical slides
     */
    public double getSlidePosition() {
        return slidePosition;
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