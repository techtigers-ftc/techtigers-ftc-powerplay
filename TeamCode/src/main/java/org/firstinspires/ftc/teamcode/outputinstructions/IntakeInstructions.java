package org.firstinspires.ftc.teamcode.outputinstructions;

/**
 * Contains the instructions for the intake system
 */
public class IntakeInstructions implements ISlidesInstructions {
    private final double slidePower;
    private final double spinnerPower;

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

    @Override
    public double getSlidePower() {
        return slidePower;
    }

    @Override
    public double getSlidePosition() {
        return 0;
    }

    /**
     * @return Power to be applied to the intake spinners
     */
    public double getSpinnerPower() {
        return spinnerPower;
    }

    @Override
    public String getCommand() {
        return null;
    }
}
