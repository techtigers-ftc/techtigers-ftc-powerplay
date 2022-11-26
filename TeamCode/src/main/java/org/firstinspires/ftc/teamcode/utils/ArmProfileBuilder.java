package org.firstinspires.ftc.teamcode.utils;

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
        switch (profile) {
            /*
             * Moves the arm to the position to receive cones from the intake
             */
            case "receive":
                return new ArticulationProfile(
                        new SerialAction( new IServoAction[]{
                                new ParallelAction( new IServoAction[]{
                                        new ServoAction(0,2, "rotation"),
                                        new ServoAction(0, 2, "base"),
                                        new ServoAction(0, 2, "claw"),
                                        new ServoAction(0, 2, "joint"),
                                }),
                        }));
            /*
             * Moves the arm to a position to drop on a high pole
             */
            case "drop_high":
                return new ArticulationProfile(
                        new SerialAction(new IServoAction[] {
                                new ServoAction(1, 0.5, "claw"),
                                new ParallelAction(new IServoAction[] {
                                        new ServoAction(0.5, 2, "joint"),
                                        new ServoAction(0.1, 2, "rotation"),
                                }),
                        })
                );
            /*
             * Drops the element
             */
            case "drop_element":
                return new ArticulationProfile(
                        new ServoAction(0, 0.5, "claw")
                );
            default:
                throw new IllegalArgumentException("Unknown profile: " + profile);
        }
    }
}