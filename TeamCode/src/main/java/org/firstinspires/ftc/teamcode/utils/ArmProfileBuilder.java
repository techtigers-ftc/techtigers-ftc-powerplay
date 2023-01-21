package org.firstinspires.ftc.teamcode.utils;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmProfileDurations;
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
                ArmProfileDurations.SLIDE_SECONDS_PER_CM;
        double rotationDuration = (targetArmState.rotationPos - currentArmState.rotationPos) *
                ArmProfileDurations.ROTATION_SECONDS_PER_RADIAN;
        double baseDuration = (targetArmState.basePos - currentArmState.basePos) *
                ArmProfileDurations.BASE_SECONDS_PER_RADIAN;
        double jointDuration = (targetArmState.jointPos - currentArmState.jointPos) *
                ArmProfileDurations.JOINT_SECONDS_PER_DEGREE;

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                targetArmState.rotationPos/ArmProfileDurations.ROTATION_RADIANS_TO_POWER,
                                5,
                                currentArmState.rotationPos,
                                "rotation"),
                        new MotorAction(
                                targetArmState.slidePos/ArmProfileDurations.SLIDE_CM_TO_TICKS,
                                5,
                                currentArmState.slidePos,
                                "slidePosition"),
                }),
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                1 - (targetArmState.basePos/ArmProfileDurations.BASE_RADIANS_TO_POWER),
                                5,
                                currentArmState.basePos,
                                "base"),
                        new MotorAction(
                                targetArmState.jointPos/ArmProfileDurations.JOINT_RADIANS_TO_POWER,
                                5,
                                currentArmState.jointPos,
                                "joint"),
                }),
        }));
    }
}