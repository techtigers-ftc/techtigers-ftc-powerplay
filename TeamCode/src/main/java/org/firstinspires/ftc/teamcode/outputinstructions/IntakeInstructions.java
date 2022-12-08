package org.firstinspires.ftc.teamcode.outputinstructions;

/**
 * Contains the instructions for the intake system
 */
public class IntakeInstructions implements ISlidesInstructions {
    private final double slidePower;
    private final double slidePosition;
    private final double spinnerPower;

    /**
     * Initializes the Intake Instructions
     *
     * @param slidePower How much power the horizontal slides are given
     * @param slidePosition What position the slides are told to go to
     * @param spinnerPower How much power the intake spinners are given
     */
    public IntakeInstructions(double slidePower, double slidePosition, double spinnerPower){
        this.slidePower = slidePower;
        this.slidePosition = slidePosition;
        this.spinnerPower = spinnerPower;
    }

    /**
     * Utility constructor to take an array of powers
     * @param powers The array containing the powers for the intake
     */
    public IntakeInstructions (double[] powers) {
        this(powers[0], powers[1], powers[2]);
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
