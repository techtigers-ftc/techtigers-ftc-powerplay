package org.firstinspires.ftc.teamcode.outputInstructions;

/**
 * Contains the instructions for the driver
 */
public class DriveInstructions {
    public final double  drivePowerX;
    public final double drivePowerY;

    /**
     * Initializes the drive values
     * @param drivePowerX How much power the robot drives in the X direction
     * @param drivePowerY How much power the robot drives in the Y direction
     */
    public DriveInstructions(double drivePowerX, double drivePowerY) {
        this.drivePowerX = drivePowerX;
        this.drivePowerY = drivePowerY;
    }
}
