package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.Junction;
import org.firstinspires.ftc.teamcode.inversekinematics.Quadrant;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.inversekinematics.InverseKinematicsPositionCalculator;

/**
 * Input for manipulator controller
 */
public class ManipulatorGamepadInput implements IInput {
    private Gamepad gamepad;
    private final ElapsedTime time;
    private StateKeys[] currentConfig;
    private final double armSlidePos;
    private double armX;
    private double armY;
    private double armZ;
    private double armDegrees;
    private double armExtension;
    private final double clawPos;
    private final int multiplier;
    private int selectedHeight;
    private final double[] poleHeights = new double[]{27, 53, 85};
    private boolean isWaiting;

    private final double CLAW_LENGTH = 11;

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(String config) {
        this.armSlidePos = 0;
        this.time = new ElapsedTime();

        this.multiplier = config.equals("right") ? 1 : -1;

        armX = 0;
        armY = 0;
        armZ = 0;
        armDegrees = 0;
        armExtension = 0;
        selectedHeight = 2;
        clawPos = 0;
        isWaiting = false;
    }

    /**
     * Will set IK values in state
     *
     * @param state The state of the robot
     */
    private void setStateValues(State state) {
        state.setValue(StateKeys.ARM_POS_X, armX);
        state.setValue(StateKeys.ARM_POS_Y, armY);
        state.setValue(StateKeys.ARM_POS_Z, armZ);
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_ROTATION_POS, 0.5);
        state.setValue(StateKeys.ARM_BASE_POS, 0);
        state.setValue(StateKeys.ARM_JOINT_POS, 0);
        state.setValue(StateKeys.ARM_CLAW, 0);
        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, 0);

        state.setValue(StateKeys.ARM_POS_X, 0);
        state.setValue(StateKeys.ARM_POS_Y, 0);
        state.setValue(StateKeys.ARM_POS_Z, 0);

        state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 0);
        state.setValue(StateKeys.START_IK_PROFILE, 0);

        state.setValue(StateKeys.MANIPULATOR_CANCEL, 0);
        state.setValue(StateKeys.VERTICAL_SAFE_TOGGLE, 0);
        state.setValue(StateKeys.INTAKE_GROUND_POS, 0);

    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (gamepad.y) {
            selectedHeight = 2;
        } else if (gamepad.x) {
            selectedHeight = 1;
        } else if (gamepad.a) {
            selectedHeight = 0;
        }

        if (time.seconds() > 0.5 && gamepad.b) {
            state.setValue(StateKeys.ARM_CLAW, 1);
            time.reset();
        } else {
            state.setValue(StateKeys.ARM_CLAW, 0);
        }

        if (time.seconds() > 0.3) {
            if (gamepad.left_stick_x != 0 || gamepad.left_stick_y != 0 || gamepad.left_trigger > 0 || gamepad.right_trigger > 0) {
                armExtension -= gamepad.left_stick_y;
                armExtension = Math.min(Math.max(armExtension, 0), 40);
                armDegrees += gamepad.left_stick_x * 2;
                armDegrees = Math.min(Math.max(armDegrees, -150), 150);

                armX = (armExtension + CLAW_LENGTH) * Math.cos(Math.toRadians(armDegrees));
                armY = (armExtension + CLAW_LENGTH) * Math.sin(Math.toRadians(armDegrees));

                armZ += 3 * (-gamepad.left_trigger + gamepad.right_trigger);
                armZ = Math.min(SlideConstants.VERTICAL_SLIDE_MAX_CM, Math.max(SlideConstants.VERTICAL_SLIDE_MIN_CM, armZ));

                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 1);
            } else if (gamepad.right_bumper) {
                if (selectedHeight != 0) {
                    armX = -30;
                    armY = 30;
                    armZ = poleHeights[selectedHeight];
                    armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                    armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - CLAW_LENGTH;
                    state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                    time.reset();
                }
            } else if (gamepad.dpad_left) {
                if (selectedHeight == 0) {
                    armX = 0;
                } else {
                    armX = 30;
                }
                armY = -30;
                armZ = poleHeights[selectedHeight];
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - CLAW_LENGTH;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                time.reset();
            } else if (gamepad.left_bumper) {
                if (selectedHeight != 0) {
                    armX = -30;
                    armY = -30;
                    armZ = poleHeights[selectedHeight];
                    armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                    armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - CLAW_LENGTH;
                    state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                    time.reset();
                }
            } else if (gamepad.dpad_right) {
                if (selectedHeight == 0) {
                    armX = 0;
                } else {
                    armX = 30;
                }
                armY = 30;
                armZ = poleHeights[selectedHeight];
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - CLAW_LENGTH;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                time.reset();
            } else if (gamepad.right_stick_button) {
                armX = 0;
                armY = 0;
                armZ = poleHeights[selectedHeight];
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - CLAW_LENGTH;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                time.reset();
            } else if (gamepad.dpad_down) {
                armX = 0;
                armY = 0;
                armZ = 0;
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - CLAW_LENGTH;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 2);
                time.reset();
            } else if (gamepad.dpad_up) {
                state.setValue(StateKeys.INTAKE_GROUND_POS, 1);
            } else {
                state.setValue(StateKeys.INTAKE_GROUND_POS, 0);
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 0);
            }
        }

        if (time.seconds() > 0.5) {
            if (gamepad.guide && state.getValue(StateKeys.VERTICAL_SAFE_TOGGLE) == 0) {
                time.reset();
                state.setValue(StateKeys.VERTICAL_SAFE_TOGGLE, 1);
            } else if (gamepad.guide && state.getValue(StateKeys.VERTICAL_SAFE_TOGGLE) == 1) {
                time.reset();
                HardwareManager.getInstance().resetVerticalEncoders();
                state.setValue(StateKeys.VERTICAL_SAFE_TOGGLE, 0);
            }
        }

        if (gamepad.back) {
            state.setValue(StateKeys.MANIPULATOR_CANCEL, 1);
        } else {
            state.setValue(StateKeys.MANIPULATOR_CANCEL, 0);
        }

        setStateValues(state);
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.GAMEPAD_2};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD_2);
    }
}
