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
        double rotationTarget = (targetArmState.rotationPos * ArmProfileConstants.ROTATION_POWER_PER_RADIAN) + 0.5;
        double baseTarget = Math.max((Math.PI/2.0 - targetArmState.basePos - ArmProfileConstants.BASE_PLAY_ANGLE)
                * ArmProfileConstants.BASE_POWER_PER_RADIAN, 0);
        double jointTarget = Math.max((targetArmState.jointPos - Math.PI - ArmProfileConstants.JOINT_BUFFER_ANGLE) *
                ArmProfileConstants.JOINT_POWER_PER_RADIAN, 0);

        double slideTarget = targetArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;
        double slideNow = currentArmState.slidePos * ArmProfileConstants.SLIDE_CM_PER_TICK;

        // DOUBLE CHECK THESE CALCS
        double slideDuration = Math.max((slideTarget - slideNow) * ArmProfileConstants.SLIDE_SECONDS_PER_CM, 0);

        double rotationDuration = Math.max((rotationTarget - currentArmState.rotationPos) *
                ArmProfileConstants.ROTATION_SECONDS_PER_POWER, 0);
        double baseDuration = Math.max((baseTarget - currentArmState.basePos) *
                ArmProfileConstants.BASE_SECONDS_PER_POWER, 0);
        double jointDuration = Math.max((jointTarget - currentArmState.jointPos) *
                ArmProfileConstants.JOINT_SECONDS_PER_POWER, 0);


//        System.out.println("Base Pos: " + baseTarget);
//        System.out.println("Joint Pos: " + jointTarget);
        System.out.println("Rotation Duration: " + rotationDuration);
        System.out.println("Rotation Target: " + rotationTarget);

        return new ArticulationProfile(new SerialAction(new IAction[]{
                new ParallelAction(new IAction[]{
                        new MotorAction(
                                rotationTarget,
                                rotationDuration,
                                currentArmState.rotationPos,
                                "rotation"),
                        new MotorAction(
                                targetArmState.slidePos/ ArmProfileConstants.SLIDE_CM_PER_TICK,
                                0,
                                currentArmState.slidePos,
                                "slidePosition"),
                }),
                new ParallelAction(new IAction[]{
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
                }),
        }));
    }
}