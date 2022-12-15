package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.motion.ArticulationProfile;
import team.techtigers.ftc.core.motion.ContinuousServoAction;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.MotorAction;
import team.techtigers.ftc.core.motion.ParallelAction;

/**
 * Creates Articulation Profiles to perform tasks on the intake
 */
public class IntakeProfileBuilder {

    /**
     * Returns a profile based on the name of the profile
     * @param profile The name of the profile
     * @return A profile that moves the intake
     */
    public static ArticulationProfile createProfile(String profile) {
        HardwareManager hwManager = HardwareManager.getInstance();

        DcMotor leftSlide = hwManager.getLeftHorizontalSlide();

        switch (profile) {
            /*
             * Moves the intake to the position to transfer the cone to the arm. Also is the base position
             * closest to the robot with the slides not extended.
             */
            case "transfer":
                return new ArticulationProfile(
                        new ParallelAction(new IAction[] {
                                new ContinuousServoAction(0.5, 0.1, "spinner"),
                                new MotorAction(460, 2.5, leftSlide.getCurrentPosition(), "slides")
                        })
                );
            /*
             * Moves the intake to a position to intake cones. This is the slides fully extended.
             */
            case "receive":
                return new ArticulationProfile(
                        new ParallelAction(new IAction[] {
                                new ContinuousServoAction(0, 0.1, "spinner"),
                                new MotorAction(3800, 2.5, leftSlide.getCurrentPosition(), "slides")
                        })
                );
            default:
                throw new IllegalArgumentException("Unknown profile: " + profile);
        }
    }
}