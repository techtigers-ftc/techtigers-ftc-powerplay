package org.firstinspires.ftc.teamcode.utils;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmProfileConstants;
import org.firstinspires.ftc.teamcode.inversekinematics.ArmState;

import team.techtigers.ftc.core.motion.ArticulationProfile;
import team.techtigers.ftc.core.motion.ContinuousServoAction;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.MotorAction;
import team.techtigers.ftc.core.motion.ParallelAction;
import team.techtigers.ftc.core.motion.SerialAction;

/**
 * Creates Articulation Profiles to perform tasks on the robot
 */
public class ArmProfileBuilder {
    public static ArticulationProfile createProfile(ArmState targetArmState, ArmState currentArmState) {
        System.out.println("Regular Profile");
        double rotationDegrees = Math.toDegrees(targetArmState.rotationPos);
        double baseDegrees = Math.toDegrees(Math.PI/2.0 - targetArmState.basePos);
        double jointDegrees = Math.toDegrees(targetArmState.jointPos - Math.PI);
        double wristDegrees = -baseDegrees + jointDegrees;

        double rotationTarget = rotationDegrees * ArmProfileConstants.ROTATION_POWER_PER_DEGREE + 0.5;
        double baseTarget = Math.max(baseDegrees * ArmProfileConstants.BASE_POWER_PER_DEGREE, 0);
        double jointTarget = Math.max(jointDegrees * ArmProfileConstants.JOINT_POWER_PER_DEGREE, 0);
        double wristTarget = wristDegrees * ArmProfileConstants.WRIST_POWER_PER_DEGREE;

        System.out.println("Targets" + rotationTarget + ", " + baseTarget + ", " + jointTarget + ", " + wristTarget);

        double slideTarget = targetArmState.slidePos;
        double slideNow = currentArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;

        double slideDuration = Math.abs(Math.max((slideTarget - slideNow) * ArmProfileConstants.SLIDE_SECONDS_PER_CM, 0));

        double rotationDuration = Math.abs(Math.max((rotationTarget - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_POWER, 0));
        double baseDuration = Math.abs(Math.max((baseTarget - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_POWER, 0));
        double jointDuration = Math.abs(Math.max((jointTarget - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_POWER, 0));

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                targetArmState.slidePos/ ArmProfileConstants.SLIDE_CM_PER_TICK,
                                Math.min(slideDuration, 0.8),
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
                                Math.max(Math.max(baseDuration, jointDuration), rotationDuration),
                                0,
                                "wrist"),
                }),
        }));
    }

    public static ArticulationProfile createRobotProfile(ArmState currentArmState, ArmState targetArmState) {
        System.out.println("ROBOT PROFILE");
        double rotationDegrees = Math.toDegrees(targetArmState.rotationPos);
        double baseDegrees = Math.toDegrees(Math.PI/2.0 - targetArmState.basePos);
        double jointDegrees = Math.toDegrees(targetArmState.jointPos - Math.PI);
        double wristDegrees = -baseDegrees + jointDegrees;

        double rotationTarget = rotationDegrees * ArmProfileConstants.ROTATION_POWER_PER_DEGREE + 0.5;
        double baseTarget = Math.max(baseDegrees * ArmProfileConstants.BASE_POWER_PER_DEGREE, 0);
        double jointTarget = Math.max(jointDegrees * ArmProfileConstants.JOINT_POWER_PER_DEGREE, 0);
        double wristTarget = wristDegrees * ArmProfileConstants.WRIST_POWER_PER_DEGREE;

        double slideTarget = targetArmState.slidePos;
        double slideNow = currentArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;

        double slideDuration = Math.abs(Math.max((slideTarget - slideNow) * ArmProfileConstants.SLIDE_SECONDS_PER_CM, 0));

        double rotationDuration = Math.abs(Math.max((rotationTarget - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_POWER, 0));
        double baseDuration = Math.abs(Math.max((baseTarget - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_POWER, 0));
        double jointDuration = Math.abs(Math.max((jointTarget - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_POWER, 0));

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new SerialAction(new IAction[]{
                        new MotorAction(
                                targetArmState.slidePos/ ArmProfileConstants.SLIDE_CM_PER_TICK,
                                0.8,
                                currentArmState.slidePos,
                                "slidePosition"),
                        new ParallelAction(new IAction[] {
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
                                        Math.max(Math.max(baseDuration, jointDuration), rotationDuration),
                                        0,
                                        "wrist"),
                        })
                }),
        }));
    }

    public static ArticulationProfile createReceiveProfile(ArmState currentArmState, ArmState targetArmState) {
        System.out.println("RECEIVE PROFILE");
        double rotationDegrees = Math.toDegrees(targetArmState.rotationPos);
        double baseDegrees = Math.toDegrees(Math.PI / 2.0 - targetArmState.basePos);
        double jointDegrees = Math.toDegrees(targetArmState.jointPos - Math.PI);
        double wristDegrees = -baseDegrees + jointDegrees;

        double rotationTarget = rotationDegrees * ArmProfileConstants.ROTATION_POWER_PER_DEGREE + 0.5;
        double baseTarget = Math.max(baseDegrees * ArmProfileConstants.BASE_POWER_PER_DEGREE, 0);
        double jointTarget = Math.max(jointDegrees * ArmProfileConstants.JOINT_POWER_PER_DEGREE, 0);
        double wristTarget = wristDegrees * ArmProfileConstants.WRIST_POWER_PER_DEGREE;

        double slideTarget = targetArmState.slidePos;
        double slideNow = currentArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;

        double slideDuration = Math.abs(Math.max((slideTarget - slideNow) * ArmProfileConstants.SLIDE_SECONDS_PER_CM, 0));

        double rotationDuration = Math.abs(Math.max((rotationTarget - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_POWER, 0));
        double baseDuration = Math.abs(Math.max((baseTarget - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_POWER, 0));
        double jointDuration = Math.abs(Math.max((jointTarget - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_POWER, 0));

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new SerialAction(new IAction[]{
                        new ParallelAction(new IAction[]{
                                new MotorAction(
                                        targetArmState.slidePos / ArmProfileConstants.SLIDE_CM_PER_TICK,
                                        Math.min(slideDuration, 0.8),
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
                                        Math.max(Math.max(baseDuration, jointDuration), rotationDuration),
                                        0,
                                        "wrist"),
                        })
                }),
        }));
    }

    public static ArticulationProfile createExtremeReceiveProfile(ArmState currentArmState, ArmState targetArmState) {
        System.out.println("Extreme RECEIVE PROFILE");
        double rotationDegrees = Math.toDegrees(targetArmState.rotationPos);
        double baseDegrees = Math.toDegrees(Math.PI / 2.0 - targetArmState.basePos);
        double jointDegrees = Math.toDegrees(targetArmState.jointPos - Math.PI);
        double wristDegrees = -baseDegrees + jointDegrees;

        double rotationTarget = rotationDegrees * ArmProfileConstants.ROTATION_POWER_PER_DEGREE + 0.5;
        double baseTarget = Math.max(baseDegrees * ArmProfileConstants.BASE_POWER_PER_DEGREE, 0);
        double jointTarget = Math.max(jointDegrees * ArmProfileConstants.JOINT_POWER_PER_DEGREE, 0);
        double wristTarget = wristDegrees * ArmProfileConstants.WRIST_POWER_PER_DEGREE;

        double slideTarget = targetArmState.slidePos;
        double slideNow = currentArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;

        double slideDuration = Math.abs(Math.max((slideTarget - slideNow) * ArmProfileConstants.SLIDE_SECONDS_PER_CM, 0));

        double rotationDuration = Math.abs(Math.max((rotationTarget - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_POWER, 0));
        double baseDuration = Math.abs(Math.max((baseTarget - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_POWER, 0));
        double jointDuration = Math.abs(Math.max((jointTarget - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_POWER, 0));

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new SerialAction(new IAction[]{
                        new ParallelAction(new IAction[]{
                                new MotorAction(
                                        targetArmState.slidePos / ArmProfileConstants.SLIDE_CM_PER_TICK,
                                        0.2,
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
                                        Math.max(Math.max(baseDuration, jointDuration), rotationDuration),
                                        0,
                                        "wrist"),
                        })
                }),
        }));
    }
}