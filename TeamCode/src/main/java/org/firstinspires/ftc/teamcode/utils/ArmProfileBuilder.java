package org.firstinspires.ftc.teamcode.utils;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import team.techtigers.ftc.core.motion.ArticulationProfile;
import team.techtigers.ftc.core.motion.IAction;
import team.techtigers.ftc.core.motion.MotorAction;
import team.techtigers.ftc.core.motion.NothingAction;
import team.techtigers.ftc.core.motion.ParallelAction;
import team.techtigers.ftc.core.motion.SerialAction;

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

        final double TORQUE_SECONDS_PER_DEGREE = 0.012;

        DcMotor slide = hwManager.getLeftVerticalSlide();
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
                        new SerialAction( new IAction[]{
                                new MotorAction(slide.getCurrentPosition() - 200, 0.25, slide.getCurrentPosition(), "slidePosition"),
                                new MotorAction(0, 0.4, claw.getPosition(), "claw"),
                                new MotorAction(0.5,0.75, rotation.getPosition(), "rotation"),
                                new ParallelAction( new IAction[]{
                                        new MotorAction(0.18, 1.25, base.getPosition(), "base"),
                                        new MotorAction(0.125, 1.25, joint.getPosition(), "joint"),
                                        new MotorAction(0, 1.25, claw.getPosition(), "claw"),
                                        new MotorAction(0, 1.25, slide.getCurrentPosition(), "slidePosition"),
                                }),
                        }));
            /*
             * Moves the arm to the position to receive cones from the intake from the farthest position
             */
            case "long_receive":
                return new ArticulationProfile(
                        new SerialAction( new IAction[]{
                                new MotorAction(slide.getCurrentPosition() - 200, 0.25, slide.getCurrentPosition(), "slidePosition"),
                                new MotorAction(0, 0.25, claw.getPosition(), "claw"),
                                new NothingAction(0.25),
                                new MotorAction(slide.getCurrentPosition() + 200, 0.25, slide.getCurrentPosition(), "slidePosition"),
//                                new MotorAction(0.2, 0.5, base.getPosition(), "base"),
                                new MotorAction(0.5,2.25, rotation.getPosition(), "rotation"),
                                new ParallelAction( new IAction[]{
                                        new MotorAction(0.18, 1.5, base.getPosition(), "base"),
                                        new MotorAction(0.125, 1.5, joint.getPosition(), "joint"),
                                        new MotorAction(0, 1.5, claw.getPosition(), "claw"),
                                        new MotorAction(0, 1.5, slide.getCurrentPosition(), "slidePosition"),
                                }),
                        }));
            /*
             * Moves the arm to a position to drop on top right medium pole
             */
            case "top_right_medium":
                return new ArticulationProfile(
                    new SerialAction(new IAction[] {
                        new ParallelAction(new IAction[] {
                                new MotorAction(887, 1, slide.getCurrentPosition(), "slidePosition"),
                                new MotorAction(0, 1, base.getPosition(), "base"),
                                new MotorAction(0.139, 1, joint.getPosition(), "joint"),
                                new SerialAction(new IAction[] {
                                        new NothingAction(0.5),
                                        new MotorAction(0.5965, 0.5, rotation.getPosition(), "rotation")
                                })
                        }),
                    })
                );
            /*
             * Moves the arm to a position to drop on bottom right high pole
             */
            case "bottom_right_high":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(900, 1.5, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0.138, 1.5, base.getPosition(), "base"),
                                        new MotorAction(0.5, 1.5, joint.getPosition(), "joint"),
                                }),
                                new MotorAction(0.715, 2, rotation.getPosition(), "rotation")
                        })
                );
            case "top_left_high":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(1000, 1.25, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0, 1.25, base.getPosition(), "base"),
                                        new MotorAction(0.367, 1.25, joint.getPosition(), "joint"),
                                        new SerialAction(new IAction[] {
                                            new NothingAction(0.5),
                                            new MotorAction(0.4009, 0.5, rotation.getPosition(), "rotation")
                                        })
                                }),
                        })
                );
            /*
             * Moves the arm to a position to drop on top left medium pole
             */
            case "top_left_medium":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(846, 1, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0.038, 1, base.getPosition(), "base"),
                                        new MotorAction(0.228, 1, joint.getPosition(), "joint"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.5),
                                                new MotorAction(0.3971, 0.5, rotation.getPosition(), "rotation")
                                        })
                                }),
                        })
                );
            /*
             * Moves the arm to a position to drop on bottom right high pole
             */
            case "bottom_left_high":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(1050, 1.5, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0.524, 1.5, joint.getPosition(), "joint"),
                                }),
                                new MotorAction(0.2922, 2, rotation.getPosition(), "rotation"),
                                new MotorAction(0.199, 1.5, base.getPosition(), "base"),
                        })
                );
            case "top_right_high":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(1000, 1.25, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0, 1.25, base.getPosition(), "base"),
                                        new MotorAction(0.31, 1.25, joint.getPosition(), "joint"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.5),
                                                new MotorAction(0.5955, 0.5, rotation.getPosition(), "rotation")
                                        })
                                }),
                        })
                );
            /*
             * Drops the element
             */
            case "drop_element":
                return new ArticulationProfile(
                        new MotorAction(0, 0.5, claw.getPosition(), "claw")
                );
            /*
             * Used to manually rotate the arm to the right
             */
            case "manual_rotation_right":
                return new ArticulationProfile(
                        new MotorAction(Math.min(rotation.getPosition() + 0.00475, 1),
                                TORQUE_SECONDS_PER_DEGREE * 10, rotation.getPosition(), "rotation")
                );
            /*
             * Used to manually rotate the arm to the left
             */
            case "manual_rotation_left":
                return new ArticulationProfile(
                        new MotorAction(Math.max(rotation.getPosition() - 0.00475, 0),
                                TORQUE_SECONDS_PER_DEGREE * 10, rotation.getPosition(), "rotation")
                );
            /*
             * Used to manually move the base servo forwards
             */
            case "manual_base_forward":
                return new ArticulationProfile(
                    new MotorAction(Math.min(base.getPosition() - 0.019, 1),
                            TORQUE_SECONDS_PER_DEGREE * 5, base.getPosition(), "base")
                );
            /*
             * Used to manually move the base servo backwards
             */
            case "manual_base_backward":
                return new ArticulationProfile(
                    new MotorAction(Math.max(base.getPosition() + 0.019, 0),
                            TORQUE_SECONDS_PER_DEGREE * 5, base.getPosition(), "base")
                );
            /*
             * Used to manually move the joint servo forwards
             */
            case "manual_joint_forward":
                return new ArticulationProfile(
                        new MotorAction(Math.min(joint.getPosition() + (0.019) * 3, 1),
                                TORQUE_SECONDS_PER_DEGREE * 5, joint.getPosition(), "joint")
                );
            /*
             * Used to manually move the joint servo backwards
             */
            case "manual_joint_backward":
                return new ArticulationProfile(
                        new MotorAction(Math.min(joint.getPosition() - (0.019) * 3, 1),
                                TORQUE_SECONDS_PER_DEGREE * 5, joint.getPosition(), "joint")
                );

            case "auto_right_position":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(400, 1, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0.19, 1, base.getPosition(), "base"),
                                        new MotorAction(0.481, 1, joint.getPosition(), "joint"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.5),
                                                new MotorAction(0.5482, 0.5, rotation.getPosition(), "rotation")
                                        })
                                }),
                        })
                );
            case "auto_left_position":
                return new ArticulationProfile(
                        new SerialAction(new IAction[] {
                                new ParallelAction(new IAction[] {
                                        new MotorAction(700, 1, slide.getCurrentPosition(), "slidePosition"),
                                        new MotorAction(0.323, 1, base.getPosition(), "base"),
                                        new MotorAction(0.424, 1, joint.getPosition(), "joint"),
                                        new SerialAction(new IAction[] {
                                                new NothingAction(0.5),
                                                new MotorAction(0.4435, 0.5, rotation.getPosition(), "rotation")
                                        })
                                }),
                        })
                );
            default:
                throw new IllegalArgumentException("Unknown profile: " + profile);
        }
    }
}