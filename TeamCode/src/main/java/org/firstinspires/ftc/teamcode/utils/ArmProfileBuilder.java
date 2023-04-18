package org.firstinspires.ftc.teamcode.utils;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmProfileConstants;
import org.firstinspires.ftc.teamcode.inversekinematics.ArmState;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.motion.ActionProfile;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.MotorAction;
import team.techtigers.ftc.core.motion.NothingAction;
import team.techtigers.ftc.core.motion.ParallelAction;
import team.techtigers.ftc.core.motion.SerialAction;
import team.techtigers.ftc.core.motion.SlideAction;

/**
 * Creates Articulation Profiles to perform tasks on the robot
 */
public class ArmProfileBuilder {
    private static final double BASE_STARTING_OFFSET = Math.toRadians(5);
    private static final double ROTATION_OFFSET = Math.toRadians(3.5);

    /**
     * Creates an action profile for the arm
     *
     * @param targetArmState  The state of the targeted position of the arm. In Radians and Cm
     * @param currentArmState The state of the current position of the arm. In Servo Power and Ticks
     * @param profileName     The name of the desired arm action structure wanted
     * @return An action profile for the subsystem to run
     */
    public static ActionProfile createProfile(ArmState targetArmState, ArmState currentArmState, String profileName) {
        State state = State.getInstance();
        double rotationDegrees = Math.toDegrees(targetArmState.rotationPos + ROTATION_OFFSET);
        double baseDegrees = Math.toDegrees(Math.PI / 2.0 - Math.max((targetArmState.basePos - BASE_STARTING_OFFSET), 0));
        double jointDegrees = Math.toDegrees(targetArmState.jointPos - Math.PI);
        double wristDegrees = Math.max(Math.min(-baseDegrees + jointDegrees, 90), 0);
//        System.out.println("Rotation Deg: " + rotationDegrees);

        double rotationTarget = rotationDegrees * ArmProfileConstants.ROTATION_POWER_PER_DEGREE + 0.5;
        double baseTarget = baseDegrees * ArmProfileConstants.BASE_POWER_PER_DEGREE;
        double jointTarget = jointDegrees * ArmProfileConstants.JOINT_POWER_PER_DEGREE;

//        double rotationTarget;
//        try {
//            rotationTarget = rotationDegrees * 0.2 / (ArmProfileConstants.ROTATION_TORQUE * state.getValue(StateKeys.TUNER_PARAM_1)) + 0.5;
//        } catch (StatePropertyNotFoundException e) {
//            throw new RuntimeException(e.getMessage());
//        }

        double wristTarget = wristDegrees * ArmProfileConstants.WRIST_POWER_PER_DEGREE;

        double slideTarget = targetArmState.slidePos / ArmProfileConstants.SLIDE_CM_PER_TICK;
        double slideNow = currentArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;

        double slideDuration = Math.abs((slideTarget - slideNow) * ArmProfileConstants.SLIDE_SECONDS_PER_CM);
        slideDuration = Math.min(slideDuration, 0.3);

        double rotationDuration = Math.abs(Math.max((rotationTarget - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_POWER, 0));
        double baseDuration = Math.abs(Math.max((baseTarget - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_POWER, 0));
        double jointDuration = Math.abs(Math.max((jointTarget - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_POWER, 0));
        double wristDuration = Math.max(Math.max(baseDuration, jointDuration), rotationDuration);

//        System.out.println("-----------------------------------");
//        System.out.printf("Degrees: %f , %f , %f, %f \n", rotationDegrees, baseDegrees, jointDegrees, wristDegrees);
//        System.out.printf("Targets: %f , %f , %f, %f, %f, %f \n", rotationTarget, baseTarget, jointTarget, slideTarget, wristTarget, targetArmState.slidePos / ArmProfileConstants.SLIDE_CM_PER_TICK);
//        System.out.printf("Durations: %f , %f , %f, %f \n", rotationDuration, baseDuration, jointDuration, slideDuration);
//        System.out.printf("Current: %f, %f, %f, %f \n", currentArmState.rotationPos, currentArmState.basePos, currentArmState.jointPos, slideNow);
//        System.out.println(counter + ": " + Math.max(rotationDuration, Math.max(baseDuration, Math.max(jointDuration, Math.min(slideDuration, 0.5)))));

        switch (profileName) {
            case "regular":
                return new ActionProfile(new SerialAction(new IAction[]{
                        new ParallelAction(new IAction[]{
                                new MotorAction(
                                        slideTarget,
                                        slideDuration,
                                        currentArmState.slidePos,
                                        "slidePosition"),
                                new MotorAction(
                                        rotationTarget,
                                        rotationDuration,
                                        currentArmState.rotationPos,
                                        "rotation"),
                                new MotorAction(
                                        baseTarget,
                                        baseDuration,
                                        currentArmState.basePos,
                                        "base"),
                                new MotorAction(
                                        jointTarget,
                                        jointDuration,
                                        currentArmState.jointPos,
                                        "joint"),
                                new MotorAction(
                                        wristTarget,
                                        wristDuration,
                                        currentArmState.wristPos,
                                        "wrist"),
                        }),
                }));
            case "receive":
                return new ActionProfile(new SerialAction(new IAction[]{
                        new SerialAction(new IAction[]{
                                new ParallelAction(new IAction[]{
                                        new MotorAction(
                                                0.5,
                                                rotationDuration + 0.75,
                                                currentArmState.rotationPos,
                                                "rotation"),
                                        new MotorAction(
                                                0,
                                                baseDuration,
                                                currentArmState.basePos,
                                                "base"),
                                        new MotorAction(
                                                0,
                                                jointDuration,
                                                currentArmState.jointPos,
                                                "joint"),
                                        new MotorAction(
                                                wristTarget,
                                                wristDuration,
                                                currentArmState.wristPos,
                                                "wrist"),
                                }),
                                new SlideAction(
                                        slideTarget,
                                        slideDuration,
                                        currentArmState.slidePos,
                                        "slidePower",
                                        "slidePosition"),
                        }),
                }));
            case "delayed_receive":
                return new ActionProfile(new SerialAction(new IAction[]{
                        new NothingAction(0.7),
                        new SerialAction(new IAction[]{
                                new ParallelAction(new IAction[]{
                                        new MotorAction(
                                                0.5,
                                                rotationDuration + 0.75,
                                                currentArmState.rotationPos,
                                                "rotation"),
                                        new MotorAction(
                                                0,
                                                baseDuration,
                                                currentArmState.basePos,
                                                "base"),
                                        new MotorAction(
                                                0,
                                                jointDuration,
                                                currentArmState.jointPos,
                                                "joint"),
                                        new MotorAction(
                                                wristTarget,
                                                wristDuration,
                                                currentArmState.wristPos,
                                                "wrist"),
                                }),
                                new SlideAction(
                                        slideTarget,
                                        slideDuration,
                                        currentArmState.slidePos,
                                        "slidePower",
                                        "slidePosition"),
                        }),
                }));
            case "drop":
                return new ActionProfile(new ParallelAction(new IAction[]{
                        new SlideAction(
                                slideTarget,
                                slideDuration,
                                currentArmState.slidePos,
                                "slidePower",
                                "slidePosition"),
                        new SerialAction(new IAction[]{
                                new NothingAction(0.25),
                                new ParallelAction(new IAction[]{
                                        new MotorAction(
                                                rotationTarget,
                                                rotationDuration,
                                                currentArmState.rotationPos,
                                                "rotation"),
                                        new MotorAction(
                                                baseTarget,
                                                baseDuration,
                                                currentArmState.basePos,
                                                "base"),
                                        new MotorAction(
                                                jointTarget,
                                                jointDuration,
                                                currentArmState.jointPos,
                                                "joint"),
                                        new MotorAction(
                                                wristTarget,
                                                wristDuration,
                                                currentArmState.wristPos,
                                                "wrist"),
                                }),
                        })
                }));

            case "auto_medium_drop":
                return new ActionProfile(new ParallelAction(new IAction[]{
                        new SlideAction(
                                slideTarget,
                                slideDuration,
                                currentArmState.slidePos,
                                "slidePower",
                                "slidePosition"),
                        new SerialAction(new IAction[]{
                                new NothingAction(0.5),
                                new ParallelAction(new IAction[]{
                                        new MotorAction(
                                                rotationTarget,
                                                rotationDuration,
                                                currentArmState.rotationPos,
                                                "rotation"),
                                        new MotorAction(
                                                baseTarget,
                                                baseDuration,
                                                currentArmState.basePos,
                                                "base"),
                                        new MotorAction(
                                                jointTarget,
                                                jointDuration,
                                                currentArmState.jointPos,
                                                "joint"),
                                        new MotorAction(
                                                wristTarget,
                                                wristDuration,
                                                currentArmState.wristPos,
                                                "wrist"),
                                }),
                        })
                }));


            case "auto_high_drop":
                double midRotation = rotationTarget > 0.5? 0.567: 0.433;

                return new ActionProfile(new ParallelAction(new IAction[]{
                        new SlideAction(
                                slideTarget,
                                slideDuration,
                                currentArmState.slidePos,
                                "slidePower",
                                "slidePosition"),
                        new SerialAction(new IAction[]{
                                new NothingAction(0.2),
                                new MotorAction(
                                        midRotation,
                                        0.75,
                                        currentArmState.rotationPos,
                                        "rotation"),
                                new ParallelAction(new IAction[]{
                                        new MotorAction(
                                                rotationTarget,
                                                0.5,
                                                0.567,
                                                "rotation"),
                                        new MotorAction(
                                                baseTarget,
                                                baseDuration,
                                                currentArmState.basePos,
                                                "base"),
                                        new MotorAction(
                                                jointTarget,
                                                jointDuration,
                                                currentArmState.jointPos,
                                                "joint"),
                                        new MotorAction(
                                                wristTarget,
                                                wristDuration,
                                                currentArmState.wristPos,
                                                "wrist"),
                                }),
                        })
                }));

            case "delayed_drop":
                return new ActionProfile(new SerialAction(new IAction[]{
                        new NothingAction(0.7),
                        new SlideAction(
                                slideTarget,
                                slideDuration,
                                currentArmState.slidePos,
                                "slidePower",
                                "slidePosition"),
                        new SerialAction(new IAction[]{
                                new NothingAction(0.25),
                                new ParallelAction(new IAction[]{
                                        new MotorAction(
                                                rotationTarget,
                                                rotationDuration,
                                                currentArmState.rotationPos,
                                                "rotation"),
                                        new MotorAction(
                                                baseTarget,
                                                baseDuration,
                                                currentArmState.basePos,
                                                "base"),
                                        new MotorAction(
                                                jointTarget,
                                                jointDuration,
                                                currentArmState.jointPos,
                                                "joint"),
                                        new MotorAction(
                                                wristTarget,
                                                wristDuration,
                                                currentArmState.wristPos,
                                                "wrist"),
                                }),
                        })
                }));

            default:
                return new ActionProfile(new SerialAction(new IAction[]{}));
        }
    }
}