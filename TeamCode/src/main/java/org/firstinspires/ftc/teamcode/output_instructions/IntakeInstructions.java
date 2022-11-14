package org.firstinspires.ftc.teamcode.output_instructions;

/**
 * Contains the instructions for the intake system
 */
public class IntakeInstructions {
    public final double slidePower;
    public final double spinnerPower;

    /**
     * Initializes the Intake Instructions
     *
     * @param slidePower How much power the horizontal slides are given
     * @param spinnerPower How much power the intake spinners are given
     */
    public IntakeInstructions(double slidePower, double spinnerPower){
        this.slidePower = slidePower;
        this.spinnerPower = spinnerPower;
    }
}
