package org.firstinspires.ftc.teamcode.utils;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmProfileConstants;
import org.firstinspires.ftc.teamcode.inversekinematics.ArmState;

import team.techtigers.ftc.core.motion.ArticulationProfile;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.MotorAction;
import team.techtigers.ftc.core.motion.ParallelAction;
import team.techtigers.ftc.core.motion.SerialAction;

/**
 * Creates Articulation Profiles to perform tasks on the robot
 */
public class ArmProfileBuilder {
    public static ArticulationProfile createProfile(ArmState targetArmState, ArmState currentArmState) {
        double slideDuration = (targetArmState.slidePos - currentArmState.slidePos) *
                ArmProfileConstants.SLIDE_SECONDS_PER_CM;
        double rotationDuration = (targetArmState.rotationPos - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_RADIAN;
        double baseDuration = (targetArmState.basePos - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_RADIAN;
        double jointDuration = (targetArmState.jointPos - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_RADIAN;

        double rotationTarget = (targetArmState.rotationPos * ArmProfileConstants.ROTATION_POWER_PER_RADIAN) + 0.5;
        double baseTarget = (Math.PI/2.0 - targetArmState.basePos) * ArmProfileConstants.BASE_POWER_PER_RADIAN;
        double jointTarget = (targetArmState.jointPos - Math.PI - ArmProfileConstants.BUFFER_ANGLE) *
                ArmProfileConstants.JOINT_POWER_PER_RADIAN;

        System.out.println("Base Pos: " + baseTarget);
        System.out.println("Joint Pos: " + jointTarget);
        System.out.println("Rotation Duration: " + rotationDuration);
        System.out.println("Slide Duration: " + slideDuration);
        System.out.println("Base Duration: " + baseDuration);
        System.out.println("Joint Duration: " + jointDuration);

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                rotationTarget,
                                5,
                                currentArmState.rotationPos,
                                "rotation"),
                        new MotorAction(
                                targetArmState.slidePos/ ArmProfileConstants.SLIDE_CM_TO_TICKS,
                                5,
                                currentArmState.slidePos,
                                "slidePosition"),
                }),
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                baseTarget,
                                5,
                                currentArmState.basePos,
                                "base"),
                        new MotorAction(
                                jointTarget,
                                5,
                                currentArmState.jointPos,
                                "joint"),
                }),
        }));
    }
}