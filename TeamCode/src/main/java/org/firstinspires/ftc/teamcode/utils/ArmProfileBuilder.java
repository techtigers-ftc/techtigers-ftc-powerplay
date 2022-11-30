package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.Servo;

import team.techtigers.ftc.core.motion.ArticulationProfile;
import team.techtigers.ftc.core.motion.IServoAction;
import team.techtigers.ftc.core.motion.ParallelAction;
import team.techtigers.ftc.core.motion.SerialAction;
import team.techtigers.ftc.core.motion.ServoAction;

/**
 * Creates Articulation Profiles to perform tasks on the robot
 */
public class ArmProfileBuilder {
    /**
     * Returns a profile based on the name of the profile
     * @param profile The name of the profile
     * @return A profile that moves the arm
     */
    public static ArticulationProfile createProfile(String profile) {
        HardwareManager hwManager = HardwareManager.getInstance();

        final double TORQUE_SECONDS_PER_DEGREE = 0.006;

        Servo rotation = hwManager.getRotationServo();
        Servo base = hwManager.getLeftBaseServo();
        Servo joint = hwManager.getJointServo();
        Servo claw = hwManager.getClawServo();

        switch (profile) {
            /*
             * Moves the arm to the position to receive cones from the intake
             */
            case "receive":
                return new ArticulationProfile(
                        new SerialAction( new IServoAction[]{
                                new ServoAction(0.5,0.5, rotation.getPosition(), "rotation"),
                                new ParallelAction( new IServoAction[]{
                                        new ServoAction(0, 2, base.getPosition(), "base"),
                                        new ServoAction(0, 2, joint.getPosition(), "joint"),
                                        new ServoAction(0, 2, claw.getPosition(), "claw"),
                                }),
                        }));
            /*
             * Moves the arm to a position to drop on a high pole
             */
            case "drop_high":
                return new ArticulationProfile(
                        new SerialAction(new IServoAction[] {
                                new ServoAction(1, 0.5, claw.getPosition(), "claw"),
                                new ServoAction(0.5, 1, joint.getPosition(), "joint"),
                                new ServoAction(1, 0.5, rotation.getPosition(), "rotation"),
                        })
                );
            /*
             * Drops the element
             */
            case "drop_element":
                return new ArticulationProfile(
                        new ServoAction(0, 0.5, claw.getPosition(), "claw")
                );
            /*
             * Used to manually rotate the arm to the right
             */
            case "manual_rotation_right":
                return new ArticulationProfile(
                        new ServoAction(Math.min(rotation.getPosition() + 0.037, 1),
                                TORQUE_SECONDS_PER_DEGREE * 10, rotation.getPosition(), "rotation")
                );
            /*
             * Used to manually rotate the arm to the left
             */
            case "manual_rotation_left":
                return new ArticulationProfile(
                        new ServoAction(Math.max(rotation.getPosition() - 0.037, 0),
                                TORQUE_SECONDS_PER_DEGREE * 10, rotation.getPosition(), "rotation")
                );
            default:
                throw new IllegalArgumentException("Unknown profile: " + profile);
        }
    }
}