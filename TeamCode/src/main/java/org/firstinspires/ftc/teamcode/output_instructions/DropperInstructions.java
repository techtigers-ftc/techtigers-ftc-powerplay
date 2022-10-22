package org.firstinspires.ftc.teamcode.output_instructions;

/**
 * Contains the instructions for the driver
 */
public class DropperInstructions {
    public final double dropperRotation;
    public final double dropperExtension;
    public final double dropperClaw;

    /**
     * Initializes the dropper servo values
     *
     * @param dropperRotation How much power the rotation servo is given
     * @param dropperExtension How much power the extension servo is given
     * @param dropperClaw   How much power the claw servo is given
     */
    public DropperInstructions(double dropperRotation, double dropperExtension, double dropperClaw) {
        this.dropperRotation = dropperRotation;
        this.dropperExtension = dropperExtension;
        this.dropperClaw = dropperClaw;
    }
}