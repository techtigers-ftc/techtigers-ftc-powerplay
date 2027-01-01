package org.firstinspires.ftc.teamcode.outputinstructions;

/**
 * Contains the instructions for the intake system
 */
public class IntakeInstructions implements ISlidesInstructions {
    private final double slidePower;
    private final double slidePosition;
    private final double intakePosition;
    private final double clawPosition;

    /**
     * Initializes the Intake Instructions
     *
     * @param slidePower    How much power the horizontal slides are given
     * @param slidePosition What position the slides are told to go to
     * @param intakePosition What position the intake servos go to
     * @param clawPosition What position the claw goes to
     */
    public IntakeInstructions(double slidePower, double slidePosition, double intakePosition,
                              double clawPosition) {
        this.slidePower = slidePower;
        this.slidePosition = slidePosition;
        this.intakePosition = intakePosition;
        this.clawPosition = clawPosition;
    }

    /**
     * Utility constructor to take an array of powers
     *
     * @param powers The array containing the powers for the intake
     */
    public static IntakeInstructions createPowerInstructions(double[] powers) {
        return new IntakeInstructions(powers[0], powers[1], powers[2], powers[3]);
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
     * @return Position to be applied to the intake servos
     */
    public double getIntakePosition() {
        return intakePosition;
    }

    /**
     * @return The desired position for the claw
     */
    public double getClawPosition() {
        return clawPosition;
    }
}
