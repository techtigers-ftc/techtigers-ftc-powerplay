package org.firstinspires.ftc.teamcode.outputinstructions;

/**
 * Contains the instructions for the driver
 */
public class ArmInstructions implements ISlidesInstructions {
    private double rotationPosition;
    private double basePosition;
    private double jointPosition;
    private double wristPosition;
    private double clawPosition;
    private double slidePower;
    private double slidePosition;
    private String command;

    /**
     * Constructor to only pass command to output
     */
    private ArmInstructions() {
        this.command = command;
    }

    /**
     * Returns the servo and motor powers from an array of powers
     * @param powers An array of values with defined positions for each output
     */
    public static ArmInstructions createSetPowerInstructions(double[] powers) {
        ArmInstructions inst = new ArmInstructions();
        inst.rotationPosition = powers[0];
        inst.basePosition = powers[1];
        inst.jointPosition =  powers[2];
        inst.wristPosition =  powers[3];
        inst.clawPosition =  powers[4];
        inst.slidePower = powers[5];
        inst.slidePosition = powers[6];
        return inst;
    }

    @Override
    public String getCommand() {
        return command;
    }

    @Override
    public double getSlidePower() {
        return slidePower;
    }

    @Override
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
     * @return The targeted position of the wrist servo
     */
    public double getWristPosition() {
        return wristPosition;
    }
    /**
     * @return The targeted position of the claw servo
     */
    public double getClawPosition() {
        return clawPosition;
    }
}