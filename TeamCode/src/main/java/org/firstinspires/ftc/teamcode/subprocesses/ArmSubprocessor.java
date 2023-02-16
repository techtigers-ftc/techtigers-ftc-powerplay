package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmPositionsCalculator;
import org.firstinspires.ftc.teamcode.inversekinematics.ArmState;
import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import java.util.HashMap;

import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.ArticulationProfile;

import org.firstinspires.ftc.teamcode.utils.ArmProfileBuilder;

/**
 * Subprocessor controlling the instructions to the arm
 */
public class ArmSubprocessor implements ISubprocessor<ArmInstructions> {
    private boolean isInAutoMode;
    private final ElapsedTime timer;
    private ArticulationProfile profile;
    private final double[] outputValues;
    private final double lastX;
    private final double lastY;
    private final double lastZ;
    private static final double SLIDE_POWER = 0.85;

    /**
     * Initializes the arm subprocessor
     */
    public ArmSubprocessor() {
        isInAutoMode = false;
        timer = new ElapsedTime();
        // Rotation, Base, Joint, Wrist, Claw, Slide Power, Slide Position
        outputValues = new double[]{0.5, 0, 0, 0, 0, SLIDE_POWER, 0};
        this.lastX = 0;
        this.lastY = 0;
        this.lastZ = 0;
    }

    /**
     * Returns the current pose of the robot
     * @param state The state
     * @return The current pose
     * @throws StatePropertyNotFoundException When a state property is not found
     */
    private Pose2D getRobotPose(State state) throws StatePropertyNotFoundException {
        return new Pose2D(state.getValue(StateKeys.ROBOT_X), state.getValue(StateKeys.ROBOT_Y),
                state.getValue(StateKeys.ROBOT_HEADING));
    }

    /**
     * @return The current arm state of the robot
     */
    private ArmState getCurrentArmState() {
        return new ArmState(outputValues[6], outputValues[0], outputValues[1], outputValues[2]);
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
     * Function to create and start a motion profile to go to a spot using inverse kinematics
     * @param x The x-position of the target
     * @param y The y-position of the target
     * @param height The height of the target
     * @param state The robot's state
     */
    private void startIKProfile(double x, double y, double height, State state) throws StatePropertyNotFoundException, ProfileCalculationException {
        // TODO: Add in Robot Orientation
        Pose2D pose = getRobotPose(state);
        ArmState currentArmState = getCurrentArmState();

        double deltaX = x - pose.x;
        double deltaY = -(y - pose.y);
        double distance = Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
        distance -= 16;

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
    private void startRobotCenteredIKProfile(double x, double y, double z) throws ProfileCalculationException {
        ArmState currentArmState = getCurrentArmState();
        ArmState targetArmState = ArmPositionsCalculator.getArmPositions(x, y, z);

        startProfile(targetArmState, currentArmState);
    }

    @Override
    public ArmInstructions process(State state) throws StatePropertyNotFoundException {
        if (!isInAutoMode) {
            double stateArmX = state.getValue(StateKeys.ARM_POS_X);
            double stateArmY = state.getValue(StateKeys.ARM_POS_Y);
            double stateArmZ = state.getValue(StateKeys.ARM_POS_Z);
            outputValues[4] = state.getValue(StateKeys.ARM_CLAW);
            outputValues[6] += state.getValue(StateKeys.ARM_SLIDE_POSITION_CHANGE);
//
//            if (lastX != stateArmX || lastY != stateArmY || lastZ != stateArmZ) {
//                startIKProfile(stateArmX, stateArmY, stateArmZ, state);
//            }
//
//            lastX = stateArmX;
//            lastY = stateArmY;
//            lastZ = stateArmZ;

            if (state.getValue(StateKeys.START_IK_PROFILE) == 1) {
                try {
                    startIKProfile(stateArmX, stateArmY, stateArmZ, state);
                } catch (ProfileCalculationException e) {
                    throw new RuntimeException(e.getMessage());
                }
            }
        } else {
            HashMap<String, Double> profileState;

            if (timer.seconds() > profile.getDuration()) {
                isInAutoMode = false;
                profileState = profile.getFinalPosition();
            } else {
                profileState = profile.getOutputPowers(timer.seconds());
            }

            outputValues[0] = profileState.containsKey("rotation") ? profileState.get("rotation") : outputValues[0];
            outputValues[1] = profileState.containsKey("base") ? profileState.get("base") : outputValues[1];
            outputValues[2] = profileState.containsKey("joint") ? profileState.get("joint") : outputValues[2];
            outputValues[3] = profileState.containsKey("wrist") ? profileState.get("wrist") : outputValues[3];
            outputValues[4] = profileState.containsKey("claw") ? profileState.get("claw") : outputValues[4];
            outputValues[5] = profileState.containsKey("slidePower") ? profileState.get("slidePower") : outputValues[5];
            outputValues[6] = profileState.containsKey("slidePosition") ? profileState.get("slidePosition") : outputValues[6];

        }

        // TODO: Implement min and max values as constants
        outputValues[6] = Math.max(outputValues[6], 0);
        outputValues[6] = Math.min(outputValues[6], 1250);

        return ArmInstructions.createSetPowerInstructions(outputValues);
    }
}
