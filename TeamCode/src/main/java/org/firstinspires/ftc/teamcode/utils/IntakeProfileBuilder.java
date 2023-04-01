package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.motion.ContinuousServoAction;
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

        switch (profile) {
            /*
             * Tucks the intake in as far as possible
             */
            case "tuck":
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
                return new ActionProfile(
                        new SerialAction(new IAction[] {
                                new MotorAction(1, 0.3, claw.getPosition(), "claw"),
                                new ParallelAction(new IAction[]{
                                        new MotorAction(60, 2, leftSlide.getCurrentPosition(), "slides"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.1),
                                                new MotorAction(0.075, 1.2, leftIntake.getPosition(), "intake"),
                                                new MotorAction(0, 0.3, claw.getPosition(), "claw"),
                                                new MotorAction(0.3, 0.3, leftIntake.getPosition(), "intake"),
                                        })
                                }),
                        })
                );
            /*
             * Moves the intake to the position to transfer the cone to the nest, and then goes to base
             */
            case "transfer":
                return new ActionProfile(
                        new SerialAction(new IAction[] {
                            new MotorAction(1, 0.3, claw.getPosition(), "claw"),
                            new ParallelAction(new IAction[]{
                                    new SerialAction(new IAction[] {
                                            new NothingAction(0.5),
                                            new MotorAction(60, 1.5, leftSlide.getCurrentPosition(), "slides"),
                                    }),
                                    new SerialAction(new IAction[] {
                                            new MotorAction(0.075, 1.2, leftIntake.getPosition(), "intake"),
                                            new MotorAction(0, 0.3, claw.getPosition(), "claw"),
                                            new MotorAction(0.3, 0.3, leftIntake.getPosition(), "intake"),
                                    })
                            }),
                        })
                );
            /*
             * The base position for the intake so it doesn't interfere with the arm picking up the cone
             * from the nest
             */
            case "base":
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
//                                new MotorAction(0, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                new MotorAction(0.3, 0.5, leftIntake.getPosition(), "intake"),
                        })
                );
            /*
             * Moves the intake to a position just before the cone(s).
             */
            case "wait":
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
                                new MotorAction(1025, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                new MotorAction(0.7, 0.5, leftIntake.getPosition(), "intake"),
                                new MotorAction(0, 0.5, claw.getPosition(), "claw"),
                        })
                );
            default:
                throw new IllegalArgumentException("Unknown profile: " + profile);
        }
    }

    /**
     * Method to create a profile to receive a cone
     * @param height The index in the heights array for a height of a cone
     * @return An action profile to go to the position to grab a cone
     */
    public static ActionProfile createReceiveProfile(int height) {
        double[] heights = new double[] {0, 0.7, 0.66, 0.62, 0.58, 0.54};
        double[] slidePositions = new double[] {0, 1150, 1125, 1125, 1125, 1140};
        HardwareManager hwManager = HardwareManager.getInstance();
        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();
        Servo leftIntake = hwManager.getLeftIntakeServo();

        return new ActionProfile(
                new ParallelAction(new IAction[]{
                    new MotorAction(slidePositions[height], 0.5, leftSlide.getCurrentPosition(), "slides"),
                    new MotorAction(heights[height], 0.01, leftIntake.getPosition(), "intake"),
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

        double OFFSET_TO_WALL = 90;
        double LOCALIZATION_OFFSET = 23.25;
//        double INTAKE_OFFSET = 33;

        double[] heights = new double[] {0, 0.7, 0.66, 0.62, 0.58, 0.54};
        double[] slidePositions = new double[] {0, 31, 31, 32, 33, 33};
        HardwareManager hwManager = HardwareManager.getInstance();
        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();
        Servo leftIntake = hwManager.getLeftIntakeServo();
        double slideDistance;

        try {
            slideDistance = (Math.abs(state.getValue(StateKeys.ROBOT_Y))
                    + OFFSET_TO_WALL - slidePositions[height] - LOCALIZATION_OFFSET)
                    / SlideConstants.HORIZONTAL_CM_PER_TICK;
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }

        return new ActionProfile(
                new ParallelAction(new IAction[]{
                        new MotorAction(slideDistance, 0.5, leftSlide.getCurrentPosition(), "slides"),
                        new MotorAction(heights[height], 0.01, leftIntake.getPosition(), "intake"),
                })
        );
    }
}