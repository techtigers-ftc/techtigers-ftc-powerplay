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
                ArmProfileConstants.JOINT_SECONDS_PER_DEGREE;

        System.out.println("Base Pos: " + targetArmState.basePos/ ArmProfileConstants.BASE_RADIANS_TO_POWER);
        System.out.println("Joint Pos: " + targetArmState.jointPos/ ArmProfileConstants.JOINT_RADIANS_TO_POWER);
        System.out.println("Rotation Pos: " + (targetArmState.rotationPos/ ArmProfileConstants.ROTATION_RADIANS_TO_POWER) + 0.5);

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                (targetArmState.rotationPos/ ArmProfileConstants.ROTATION_RADIANS_TO_POWER) + 0.5,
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
                                (Math.PI/2 - targetArmState.basePos) / ArmProfileConstants.BASE_RADIANS_TO_POWER,
                                5,
                                currentArmState.basePos,
                                "base"),
                        new MotorAction(
                                targetArmState.jointPos - 180 - ArmProfileConstants.BUFFER_ANGLE /
                                        ArmProfileConstants.JOINT_RADIANS_TO_POWER,
                                5,
                                currentArmState.jointPos,
                                "joint"),
                }),
        }));
    }
}