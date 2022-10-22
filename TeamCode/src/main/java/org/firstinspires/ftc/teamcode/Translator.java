package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputInstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.outputInstructions.SlidesInstructions;

import team.techtigers.ftc.core.Instructions;

/**
 * Converts the Instructions into individual instructions for all outputs
 */
public class Translator {
    /**
     * Creates instructions for the driver
     *
     * @param instructions The overall Instructions class
     * @return The instructions for the driver
     */
    public static DriveInstructions getDriveInstructions(Instructions instructions) {
        double powerX = instructions.getValue("drivePowerX");
        double powerY = instructions.getValue("drivePowerY");
        double turnPower = instructions.getValue("turnPower");

        return new DriveInstructions(powerX, powerY, turnPower);
    }

    /**
     * Creates instructions for the slides
     *
     * @param instructions The overall Instructions class
     * @return The instructions for the slides
     */
    public static SlidesInstructions getSlidesInstructions(Instructions instructions) {
        double slidePower = instructions.getValue("slidePower");

        return new SlidesInstructions(slidePower);
    }
}
