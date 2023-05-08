package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.actions.ClawConeDetectionAction;
import org.firstinspires.ftc.teamcode.actions.DistanceAction;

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

        if (profile.equals("ground_transfer")) {
            try {
                if (state.getValue(StateKeys.INTAKE_CLAW) == 1) {
                    profile = "close_transfer";
                } else {
                    profile = "distance_transfer";
                }
            } catch (StatePropertyNotFoundException e) {
                throw new RuntimeException(e.getMessage());
            }
        }

        switch (profile) {
            /*
             * Tucks the intake in as far as possible
             */
            case "tuck":
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
                                new MotorAction(60, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                new MotorAction(0.4, 1, leftIntake.getPosition(), "intake")
                        })
                );
            /*
             * SPEED Tucks the intake in as far as possible
             */
            case "speed_tuck":
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
                                new MotorAction(60, 0.3, leftSlide.getCurrentPosition(), "slides"),
                                new MotorAction(0.4, 0.3, leftIntake.getPosition(), "intake")
                        })
                );
            /*
             * Half-Tuck used only in auto
             */
            case "half-tuck":
                return new ActionProfile(
                        new MotorAction(0.55, 0.5, leftIntake.getPosition(), "intake")
                );
            /*
             * Moves the slides out till it senses a cone and grabs
             */
            case "distance_transfer":
                return new ActionProfile(
                        new SerialAction(new IAction[] {
//                                new DistanceAction(3, leftSlide.getCurrentPosition(), "slides"),
                                new MotorAction(1, 0.5, claw.getPosition(), "claw"),
                                new ParallelAction(new IAction[]{
                                        new MotorAction(200, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.1),
                                                new MotorAction(0.225, 1, leftIntake.getPosition(), "intake"),
                                                new MotorAction(0.5, 0.3, claw.getPosition(), "claw"),
                                                new MotorAction(0.45, 0.3, leftIntake.getPosition(), "intake"),
                                        })
                                }),
                                new MotorAction(60, 0.3, 200, "slides"),
                        })
                );
            /*
             * Transfers to nest immediately
             */
            case "close_transfer":
                return new ActionProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[]{
                                        new MotorAction(200, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.1),
                                                new MotorAction(0.225, 1, leftIntake.getPosition(), "intake"),
                                                new MotorAction(0.5, 0.3, claw.getPosition(), "claw"),
                                                new MotorAction(0.45, 0.3, leftIntake.getPosition(), "intake"),
                                        })
                                }),
                                new MotorAction(60, 0.3, 200, "slides"),
                        })
                );
            /*
             * Transfers to nest during auto
             */
            case "auto_transfer":
                double intakeDuration = leftIntake.getPosition() == 0.92? 1.2: 1;
                return new ActionProfile(
                        new SerialAction(new IAction[] {
                                new MotorAction(1, 0.2, claw.getPosition(), "claw"),
                                new ParallelAction(new IAction[]{
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.25),
                                                new MotorAction(200, 0.5, leftSlide.getCurrentPosition(), "slides"),
                                        }),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.1),
                                                new MotorAction(0.22, intakeDuration, leftIntake.getPosition(), "intake"),
                                                new ClawConeDetectionAction(),
                                                new MotorAction(0, 0.1, claw.getPosition(), "claw"),
                                        }),
                                }),
                                new ParallelAction(new IAction[] {
                                        new MotorAction(0.45, 0.3, leftIntake.getPosition(), "intake"),
                                        new MotorAction(60, 0.5, 200, "slides"),
                                })
                        })
                );
            /*
             * The base position for the intake so it doesn't interfere with the arm picking up the cone
             * from the nest
             */
            case "out_da_way":
                return new ActionProfile(
                        new ParallelAction(new IAction[]{
                                new MotorAction(0.75, 0.5, leftIntake.getPosition(), "intake"),
                        })
                );

            /*
             * Position at the height to drop on ground junctions
             */
            case "ground_position":
                return new ActionProfile(
                        new MotorAction(0.9, 0.01, leftIntake.getPosition(), "intake")
                );
            /*
             * Extend the slides out while moving
             */
            case "powerstack_position":
                return new ActionProfile(
                       new ParallelAction(new IAction[]{
                               new MotorAction(0.975, 0.5, claw.getPosition(), "intake"),
                               new MotorAction(935, 0.5, leftSlide.getCurrentPosition(), "slides"),
                       })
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

        double slidePos = Math.max(leftSlide.getCurrentPosition(), 220);

        return new ActionProfile(new SerialAction(new IAction[]{
                new ParallelAction(new IAction[]{
                        new MotorAction(0, 0.3, claw.getPosition(), "claw"),
                        new MotorAction(slidePos, 0.5, leftSlide.getCurrentPosition(), "slides"),
                        new MotorAction(0.95, 1, leftIntake.getPosition(), "intake"),
                }),
                new DistanceAction(3, slidePos, "slides"),
                new MotorAction(1, 0.3, claw.getPosition(), "claw"),
                new ParallelAction(new IAction[]{
                        new MotorAction(200, 0.5, leftSlide.getCurrentPosition(), "slides"),
                        new SerialAction(new IAction[]{
                                new NothingAction(0.1),
                                new MotorAction(0.225, 1, leftIntake.getPosition(), "intake"),
                                new MotorAction(0.5, 0.3, claw.getPosition(), "claw"),
                                new MotorAction(0.45, 0.3, leftIntake.getPosition(), "intake"),
                        })
                }),
                new MotorAction(60, 0.3, 200, "slides")
        }));
    }

    /**
     * Method to create a profile to receive a cone for the auto op
     * @param height The index in the heights array for a height of a cone
     * @return An action profile to go to the position to grab a cone
     */
    public static ActionProfile createAutoReceiveProfile(int height) {
        State state = State.getInstance();
        try {
            height = (int) state.getValue(StateKeys.CONES_LEFT);
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }

        double LOCALIZATION_OFFSET = 23;
        double CONE_DIAMETER = 10;

        double[] heights = new double[] {0, 0.95, 0.91, 0.89, 0.85, 0.81};
        double[] slidePositions = new double[] {0, 29, 29, 29.5, 29, 29};
        HardwareManager hwManager = HardwareManager.getInstance();
        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();
        Servo leftIntake = hwManager.getLeftIntakeServo();
        double actualDistance;
        try {
            double deltaX = state.getValue(StateKeys.ROBOT_X) > 180?
                    360 - state.getValue(StateKeys.ROBOT_X): state.getValue(StateKeys.ROBOT_X);

            actualDistance = Math.sqrt(Math.pow(deltaX, 2) +
                    Math.pow(Math.abs(state.getValue(StateKeys.ROBOT_Y)) - 150, 2));
        } catch (StatePropertyNotFoundException e) {
            throw new RuntimeException(e.getMessage());
        }
        double slideDistance = (actualDistance - slidePositions[height] - LOCALIZATION_OFFSET - CONE_DIAMETER)
                / SlideConstants.HORIZONTAL_CM_PER_TICK;

        return new ActionProfile(
                new ParallelAction(new IAction[]{
                        new MotorAction(slideDistance, 0.01, leftSlide.getCurrentPosition(), "slides"),
                        new MotorAction(heights[height], 0.01, leftIntake.getPosition(), "intake"),
                })
        );
    }
}