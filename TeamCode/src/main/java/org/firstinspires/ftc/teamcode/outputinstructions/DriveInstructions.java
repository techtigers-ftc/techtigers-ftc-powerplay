package org.firstinspires.ftc.teamcode.outputinstructions;

import team.techtigers.ftc.core.IInstructions;

/**
 * Contains the instructions for the driver
 */
public class DriveInstructions implements IInstructions {
    private final double drivePowerX;
    private final double drivePowerY;
    private final double turnPower;

    /**
     * Initializes the drive values
     *
     * @param drivePowerX How much power the robot drives in the X direction
     * @param drivePowerY How much power the robot drives in the Y direction
     * @param turnPower   How much power the robot uses to turn
     */
    private DriveInstructions(double drivePowerX, double drivePowerY, double turnPower) {
        this.drivePowerX = drivePowerX;
        this.drivePowerY = drivePowerY;
        this.turnPower = turnPower;
    }

    /**
     * Creates an instructions given an array of powers
     *
     * @param powers An array of powers for the drive
     * @return A DriveInstructions instance
     */
    public static DriveInstructions createPowerInstructions(double[] powers) {
        return new DriveInstructions(powers[0], powers[1], powers[2]);
    }

    /**
     * @return The power applied to the robot in the x direction
     */
    public double getDrivePowerX() {
        return drivePowerX;
    }

    /**
     * @return The power applied to the robot in the y direction
     */
    public double getDrivePowerY() {
        return drivePowerY;
    }

    /**
     * @return The power applied to the robot to turn
     */
    public double getTurnPower() {
        return turnPower;
    }
}
