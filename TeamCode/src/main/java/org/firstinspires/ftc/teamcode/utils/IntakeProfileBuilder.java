package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.MotorAction;
import team.techtigers.ftc.core.motion.NothingAction;
import team.techtigers.ftc.core.motion.ParallelAction;
import team.techtigers.ftc.core.motion.SerialAction;

/**
 * Creates Articulation Profiles to perform tasks on the intake
 */
public class IntakeProfileBuilder {

    /**
     * Returns a profile based on the name of the profile
     *
     * @param profile The name of the profile
     * @return A profile that moves the intake
     */
    public static ActionProfile createProfile(String profile) {
        HardwareManager hwManager = HardwareManager.getInstance();

        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();
        Servo leftIntake = hwManager.getLeftIntakeServo();
        Servo claw = hwManager.getIntakeClaw();
        State state = State.getInstance();
        state.setValue(StateKeys.IS_INTAKE_TUCKED, 0);

        switch (profile) {
            /*
             * Tucks the intake in as far as possible
             */
            case "tuck":
                state.setValue(StateKeys.IS_INTAKE_TUCKED, 1);
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
                                new MotorAction(60, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                new MotorAction(0.075, 0.01, leftIntake.getPosition(), "intake"),
                        })
                );
            /*
             * Moves the intake to the position to transfer the cone from the ground to the nest, and then goes to base
             */
            case "ground_transfer":
                state.setValue(StateKeys.IS_INTAKE_TUCKED, 1);
                return new ActionProfile(
//                        new SerialAction(new IAction[] {
//                                new MotorAction(1, 0.3, claw.getPosition(), "claw"),
//                                new NothingAction(0.75),
//                                new ParallelAction(new IAction[]{
//                                        new MotorAction(60, 2, leftSlide.getCurrentPosition(), "slides"),
//                                        new SerialAction(new IAction[] {
//                                                new NothingAction(0.1),
//                                                new MotorAction(0.075, 1.2, leftIntake.getPosition(), "intake"),
//                                                new MotorAction(0, 0.3, claw.getPosition(), "claw"),
//                                                new MotorAction(0.5, 0.3, leftIntake.getPosition(), "intake"),
//                                        })
//                                }),
//                        })
                        new SerialAction(new IAction[] {
                                new MotorAction(0.075, 0.01, leftIntake.getPosition(), "intake")
                        })
                );
            /*
             * Moves the intake to the position to transfer the cone to the nest, and then goes to base
             */
            case "transfer":
                state.setValue(StateKeys.IS_INTAKE_TUCKED, 1);
                return new ActionProfile(
                        new SerialAction(new IAction[] {
                                new MotorAction(1, 0.1, claw.getPosition(), "claw"),
                                new NothingAction(0.5),
                                new MotorAction(0.04, 1, leftIntake.getPosition(), "intake"),
                                new MotorAction(0, 0.5, claw.getPosition(), "claw"),
                                new ParallelAction(new IAction[] {
                                        new MotorAction(0.4, 0.5, leftIntake.getPosition(), "intake"),
                                        new MotorAction(60, 1, leftSlide.getCurrentPosition(), "slides"),
                                }),
                        })
                );
            /*
             * The base position for the intake so it doesn't interfere with the arm picking up the cone
             * from the nest
             */
            case "standby":
                state.setValue(StateKeys.IS_INTAKE_TUCKED, 0);
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
                                new MotorAction(0.3, 0.5, leftIntake.getPosition(), "intake"),
                        })
                );

            /*
             * Position at the height to drop on ground junctions
             */
            case "ground_position":
                state.setValue(StateKeys.IS_INTAKE_TUCKED, 0);
                return new ActionProfile(
                        new MotorAction(0.68, 0.01, leftIntake.getPosition(), "intake")
                );

            case "out_da_way":
                state.setValue(StateKeys.IS_INTAKE_TUCKED, 0);
                return new ActionProfile(
                        new MotorAction(0.3, 0.5, leftIntake.getPosition(), "intake")
                );
            default:
                throw new IllegalArgumentException("Unknown profile: " + profile);
        }
    }

    /**
     * Method to create a profile to go to the grab position a minimum distance from the arm
     * @return An action profile to go to the position to grab a cone
     */
    public static ActionProfile createGrabProfile() {
        HardwareManager hwManager = HardwareManager.getInstance();
        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();
        Servo leftIntake = hwManager.getLeftIntakeServo();
        Servo claw = hwManager.getIntakeClaw();

        double slidePos = Math.max(leftSlide.getCurrentPosition(), 140);

        return new ActionProfile(
                new ParallelAction(new IAction[]{
                    new MotorAction(0, 0.3, claw.getPosition(), "claw"),
                    new MotorAction(slidePos, 0.5, leftSlide.getCurrentPosition(), "slides"),
                    new MotorAction(0.7, 0.01, leftIntake.getPosition(), "intake"),
                })
        );
    }

    /**
     * Method to create a profile to receive a cone for the auto op
     * @param height The index in the heights array for a height of a cone
     * @return An action profile to go to the position to grab a cone
     */
    public static ActionProfile createAutoReceiveProfile(int height) {
        State state = State.getInstance();

        double LOCALIZATION_OFFSET = 27.25;

        double[] heights = new double[] {0, 0.68, 0.66, 0.62, 0.58, 0.54};
        double[] slidePositions = new double[] {0, 31, 31, 32, 31, 31};
        HardwareManager hwManager = HardwareManager.getInstance();
        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();
        Servo leftIntake = hwManager.getLeftIntakeServo();
        double slideDistance;

        try {
            slideDistance = (Math.abs(state.getValue(StateKeys.ROBOT_Y))
                    - slidePositions[height] - LOCALIZATION_OFFSET)
                    / SlideConstants.HORIZONTAL_CM_PER_TICK;
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }

        return new ActionProfile(
                new ParallelAction(new IAction[]{
                        new MotorAction(slideDistance, 0.01, leftSlide.getCurrentPosition(), "slides"),
                        new MotorAction(heights[height], 0.01, leftIntake.getPosition(), "intake"),
                })
        );
    }
}