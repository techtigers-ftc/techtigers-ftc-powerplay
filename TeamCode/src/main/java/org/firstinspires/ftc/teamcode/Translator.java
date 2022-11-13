package org.firstinspires.ftc.teamcode;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.IntakeSlidesInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.output_instructions.SlidesInstructions;

import org.firstinspires.ftc.teamcode.output_instructions.DropperInstructions;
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

    public static IntakeSlidesInstructions getIntakeSlidesInstructions(Instructions instructions){
        double intakeSlidePower = instructions.getValue("intakeSlidePower");
        return new IntakeSlidesInstructions(intakeSlidePower);
    }

    public static IntakeInstructions getIntakeInstructions(Instructions instructions){
        double intakePower = instructions.getValue("intakePower");
        return new IntakeInstructions(intakePower);
    }
    /**
     * Creates instructions for the dropper
     *
     * @param instructions The overall Instructions class
     * @return The instructions for the dropper
     */
    public static DropperInstructions getDropperInstructions(Instructions instructions) {
        double dropperRotation = instructions.getValue("dropperRotation");
        double dropperExtension = instructions.getValue("dropperExtension");
        double dropperClaw = instructions.getValue("dropperClaw");

        return new DropperInstructions(dropperRotation, dropperExtension, dropperClaw);
    }
}
