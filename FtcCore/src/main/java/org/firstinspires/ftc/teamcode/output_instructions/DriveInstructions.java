package org.firstinspires.ftc.teamcode.output_instructions;

/**
 * Contains the instructions for the driver
 */
public class DriveInstructions {

    public final double drivePowerX;
    public final double drivePowerY;
    public final double turnPower;

    /**
     * Initializes the drive values
     *
     * @param drivePowerX How much power the robot drives in the X direction
     * @param drivePowerY How much power the robot drives in the Y direction
     * @param turnPower   How much power the robot uses to turn
     */
    public DriveInstructions(double drivePowerX, double drivePowerY, double turnPower) {
        this.drivePowerX = drivePowerX;
        this.drivePowerY = drivePowerY;
        this.turnPower = turnPower;
    }
}
