package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmPositionsCalculator;
import org.firstinspires.ftc.teamcode.inversekinematics.ArmState;
import org.firstinspires.ftc.teamcode.inversekinematics.Junction;
import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import java.util.HashMap;

import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ArticulationProfile;

import org.firstinspires.ftc.teamcode.utils.ArmProfileBuilder;
import org.tinylog.Logger;

/**
 * Subprocessor controlling the instructions to the arm
 */
public class ArmSubprocessor implements ISubprocessor<ArmInstructions> {
    private boolean isInAutoMode;
    private final ElapsedTime timer;
    private ArticulationProfile profile;
    private final double[] outputValues;
    private static final double SLIDE_POWER = 0.85;

    /**
     * Initializes the arm subprocessor
     */
    public ArmSubprocessor() {
        isInAutoMode = false;
        timer = new ElapsedTime();
        // Rotation, Base, Joint, Claw, Slide Power, Slide Position
        outputValues = new double[]{0.5, 0, 0, 0, SLIDE_POWER, 0};
    }

    /**
     * Returns the current pose of the robot
     * @param state The state
     * @return The current pose
     * @throws StatePropertyNotFoundException When a state property is not found
     */
    private Pose2D getRobotPose(State state) throws StatePropertyNotFoundException {
        return new Pose2D(state.getValue(StateKeys.ROBOT_X), state.getValue(StateKeys.ROBOT_Y),
                0);
    }

    /**
     * @return The current arm state of the robot
     */
    private ArmState getCurrentArmState() {
        return new ArmState(outputValues[5], outputValues[0], outputValues[1], outputValues[2]);
    }

    /**
     * Starts an Articulation Profile on the robot
     * @param targetArmState The target arm state of the profile
     * @param currentArmState The current arm state of the profile
     */
    private void startProfile(ArmState targetArmState, ArmState currentArmState) {
        profile = ArmProfileBuilder.createProfile(targetArmState, currentArmState);
        timer.reset();
        isInAutoMode = true;
    }

    /**
     * Function to create and start a motion profile to drop on a junction using inverse kinematics
     * @param junction The target junction
     * @param state The robot's state
     */
    private void startIKProfile(Junction junction, State state) throws StatePropertyNotFoundException {
        startIKProfile(junction.x, junction.y, junction.armHeight.height, state);
    }

    /**
     * Function to create and start a motion profile to go to a spot using inverse kinematics
     * @param x The x-position of the target
     * @param y The y-position of the target
     * @param height The height of the target
     * @param state The robot's state
     */
    private void startIKProfile(double x, double y, double height, State state) throws StatePropertyNotFoundException {
        // TODO: Add in Robot Orientation
        Pose2D pose = getRobotPose(state);
        ArmState currentArmState = getCurrentArmState();

        double deltaX = x - pose.x;
        double deltaY = y - pose.y;

        ArmState targetArmState = ArmPositionsCalculator.getArmPositions(deltaX, deltaY, height);
        ArmState adjTargetArmState = new ArmState(targetArmState.slidePos,
                targetArmState.rotationPos - pose.orientation, targetArmState.basePos, targetArmState.jointPos);

        startProfile(adjTargetArmState, currentArmState);
    }

    /**
     * Starts an IK profile where you can give relative values to the robot's position
     * @param x The amount in the x-direction for the arm to extend
     * @param y The amount in the y-direction for the arm to extend
     * @param z The amount vertically for the arm to extend
     */
    private void startRobotCenteredIKProfile(double x, double y, double z) {
        ArmState currentArmState = getCurrentArmState();
        ArmState targetArmState = ArmPositionsCalculator.getArmPositions(x, y, z);

        startProfile(targetArmState, currentArmState);
    }

    @Override
    public ArmInstructions process(State state) throws StatePropertyNotFoundException {
        if (!isInAutoMode) {
            outputValues[5] += state.getValue(StateKeys.ARM_SLIDE_POSITION_CHANGE);

            if (state.getValue(StateKeys.ARM_CLAW_OPEN) == 1) {
                outputValues[3] = 0;
            } else if (state.getValue(StateKeys.ARM_CLAW_CLOSE) == 1) {
                outputValues[3] = 1;
            }

            if (state.getValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH) == 1) {
                startIKProfile(state.getValue(StateKeys.ROBOT_X) + 30, state.getValue(StateKeys.ROBOT_Y),
                        31, state);
//                startProfile(Junction.V5, state);
            }

        } else {
            HashMap<String, Double> profileState;

            Logger.tag("telemetry").debug(profile.getDuration());

            if (timer.seconds() > profile.getDuration()) {
                isInAutoMode = false;
                profileState = profile.getFinalPosition();
            } else {
                profileState = profile.getOutputPowers(timer.seconds());
            }

            outputValues[0] = profileState.containsKey("rotation") ? profileState.get("rotation") : outputValues[0];
            outputValues[1] = profileState.containsKey("base") ? profileState.get("base") : outputValues[1];
            outputValues[2] = profileState.containsKey("joint") ? profileState.get("joint") : outputValues[2];
            outputValues[3] = profileState.containsKey("claw") ? profileState.get("claw") : outputValues[3];
            outputValues[4] = profileState.containsKey("slidePower") ? profileState.get("slidePower") : outputValues[4];
            outputValues[5] = profileState.containsKey("slidePosition") ? profileState.get("slidePosition") : outputValues[5];

        }

        // TODO: Implement min and max values as constants
        outputValues[5] = Math.max(outputValues[5], 0);
        outputValues[5] = Math.min(outputValues[5], 1250);

        return ArmInstructions.createSetPowerInstructions(outputValues);
    }
}
