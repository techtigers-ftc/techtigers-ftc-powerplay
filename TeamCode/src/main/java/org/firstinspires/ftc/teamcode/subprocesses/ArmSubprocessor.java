package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.ArmPositionsCalculator;
import org.firstinspires.ftc.teamcode.inversekinematics.ArmState;
import org.firstinspires.ftc.teamcode.outputinstructions.ArmInstructions;

import java.util.HashMap;

import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

import org.firstinspires.ftc.teamcode.utils.ArmProfileBuilder;
import org.firstinspires.ftc.teamcode.utils.SlideConstants;

/**
 * Subprocessor controlling the instructions to the arm
 */
public class ArmSubprocessor extends BaseSubprocessor<ArmInstructions> {
    private final boolean isAuto;
    private String lastProfile = "receive";

    private static final double SLIDE_MIN = SlideConstants.VERTICAL_SLIDE_MIN_TICKS;
    private static final double SLIDE_MAX = SlideConstants.VERTICAL_SLIDE_MAX_TICKS;

    /**
     * Overload constructor to initialize ArmSubprocessor not in auto mode
     */
    public ArmSubprocessor() {
        this(false);
    }

    /**
     * Initializes the arm subprocessor
     *
     * @param isAuto Tells if the subprocessor is in auto-op mode
     */
    public ArmSubprocessor(boolean isAuto) {
        timer = new ElapsedTime();
        // Rotation, Base, Joint, Wrist, Claw, Slide Power, Slide Position
        // 0.5
        outputValues = new double[]{isAuto ? 0.55 : 0.5, 0, 0, 0, isAuto ? 1 : 0, 1, isAuto ? 60 : 0};
        this.isAuto = isAuto;
    }

    /**
     * Returns the current pose of the robot
     *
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
        return new ArmState(outputValues[6], outputValues[0], outputValues[1], outputValues[2], outputValues[3]);
    }

    /**
     * Starts an Articulation Profile on the robot
     *
     * @param targetArmState  The target arm state of the profile
     * @param currentArmState The current arm state of the profile
     * @param profileName     The name of the desired profile
     */
    private void startProfile(ArmState targetArmState, ArmState currentArmState, String profileName) {
        profile = ArmProfileBuilder.createProfile(targetArmState, currentArmState, profileName);
        timer.reset();
    }

    /**
     * Function to create and start a motion profile to go to a spot using inverse kinematics
     *
     * @param x      The x-position of the target
     * @param y      The y-position of the target
     * @param height The height of the target
     * @param state  The robot's state
     */
    private void startIKProfile(double x, double y, double height, State state, String profileName) throws StatePropertyNotFoundException {
        Pose2D pose = getRobotPose(state);
        ArmState currentArmState = getCurrentArmState();

        double ikX = pose.x + 6*Math.cos(pose.orientation);
        double ikY = pose.y + 6*Math.sin(pose.orientation);

        double deltaX = x - ikX;
        double deltaY = -(y - ikY);

        // Account for different centers of robot and IK


        ArmState targetArmState = ArmPositionsCalculator.getArmPositions(deltaX, deltaY, height, pose.orientation);

        startProfile(targetArmState, currentArmState, profileName);
    }

    /**
     * Starts an IK profile where you can give relative values to the robot's position
     *
     * @param x The amount in the x-direction for the arm to extend
     * @param y The amount in the y-direction for the arm to extend
     * @param z The amount vertically for the arm to extend
     */
    private void startRobotCenteredIKProfile(double x, double y, double z, String profileName) {
        ArmState currentArmState = getCurrentArmState();
        ArmState targetArmState = ArmPositionsCalculator.getArmPositions(x, y, z, 0);

        startProfile(targetArmState, currentArmState, profileName);
    }

    @Override
    protected void checkCommands(State state) throws StatePropertyNotFoundException {
        double stateArmX = state.getValue(StateKeys.ARM_POS_X);
        double stateArmY = state.getValue(StateKeys.ARM_POS_Y);
        double stateArmZ = state.getValue(StateKeys.ARM_POS_Z);
//        if (profile)
        if (!((this.lastProfile.equals("receive")) || (this.lastProfile.equals("delayed_receive")))) {
            state.setValue(StateKeys.IS_ARM_DROPPING, 1);
        } else {
            state.setValue(StateKeys.IS_ARM_DROPPING, 0);
        }

        if (state.getValue(StateKeys.START_IK_PROFILE) == 1) {
            startIKProfile(stateArmX, stateArmY, stateArmZ, state, "regular");
            this.lastProfile = "regular";
        } else if (state.getValue(StateKeys.START_IK_PROFILE) == 2) {
            startIKProfile(stateArmX, stateArmY, stateArmZ, state, "receive");
            this.lastProfile = "receive";
        } else if (state.getValue(StateKeys.START_IK_PROFILE) == 3) {
            startIKProfile(stateArmX, stateArmY, stateArmZ, state, "auto_medium_drop");
            this.lastProfile = "auto_medium_drop";

        } else if (state.getValue(StateKeys.START_IK_PROFILE) == 4) {
            startIKProfile(stateArmX, stateArmY, stateArmZ, state, "auto_high_drop");
            this.lastProfile = "auto_high_drop";

        } else if (state.getValue(StateKeys.START_ROBOT_IK_PROFILE) == 1) {
            startRobotCenteredIKProfile(stateArmX, stateArmY, stateArmZ, "regular");
            this.lastProfile = "regular";
        } else if (state.getValue(StateKeys.START_ROBOT_IK_PROFILE) == 2) {
            if (state.getValue(StateKeys.IS_INTAKE_TUCKED) == 0 && !isAuto) {
                startRobotCenteredIKProfile(stateArmX, stateArmY, stateArmZ, "receive");
                this.lastProfile = "receive";

            } else {
                startRobotCenteredIKProfile(stateArmX, stateArmY, stateArmZ, "delayed_receive");
                this.lastProfile = "delayed_receive";
            }
        } else if (state.getValue(StateKeys.START_ROBOT_IK_PROFILE) == 3) {
            if (state.getValue(StateKeys.IS_INTAKE_TUCKED) == 0 && !isAuto) {
                startRobotCenteredIKProfile(stateArmX, stateArmY, stateArmZ, "drop");
                this.lastProfile = "drop";
            } else {
                startRobotCenteredIKProfile(stateArmX, stateArmY, stateArmZ, "delayed_drop");
                this.lastProfile = "delayed_drop";
            }

        }

        if (state.getValue(StateKeys.ARM_CLAW) == 1) {
            outputValues[4] = outputValues[4] == 1 ? 0 : 1;
        }

//        outputValues[4] += state.getValue(StateKeys.ARM_CLAW);
    }

    @Override
    protected void setProfileValues(HashMap<String, Double> profileState) {
        outputValues[0] = profileState.containsKey("rotation") ? profileState.get("rotation") : outputValues[0];
        outputValues[1] = profileState.containsKey("base") ? profileState.get("base") : outputValues[1];
        outputValues[2] = profileState.containsKey("joint") ? profileState.get("joint") : outputValues[2];
        outputValues[3] = profileState.containsKey("wrist") ? profileState.get("wrist") : outputValues[3];
        outputValues[4] = profileState.containsKey("claw") ? profileState.get("claw") : outputValues[4];
        outputValues[5] = profileState.containsKey("slidePower") ? profileState.get("slidePower") : outputValues[5];
        outputValues[6] = profileState.containsKey("slidePosition") ? profileState.get("slidePosition") : outputValues[6];
    }

    @Override
    protected ArmInstructions getInstructions() {
        outputValues[6] = Math.max(outputValues[6], SLIDE_MIN);
        outputValues[6] = Math.min(outputValues[6], SLIDE_MAX);

        return ArmInstructions.createPowerInstructions(outputValues);
    }

    @Override
    protected boolean cancel(State state) throws StatePropertyNotFoundException {
        return state.getValue(StateKeys.MANIPULATOR_CANCEL) == 1;
    }
}