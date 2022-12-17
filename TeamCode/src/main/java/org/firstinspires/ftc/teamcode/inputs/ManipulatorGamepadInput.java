package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Input for driver controller
 */
public class ManipulatorGamepadInput implements IInput {
    private Gamepad gamepad;
    private final ElapsedTime time;
    private final StateKeys[] config1 = new StateKeys[]{
            StateKeys.ARM_GOTO_BOTTOM_RIGHT_HIGH,
            StateKeys.ARM_GOTO_TOP_RIGHT_MEDIUM,
            StateKeys.ARM_GOTO_TOP_LEFT_HIGH
    };
    private final StateKeys[] config2 = new StateKeys[]{
            StateKeys.ARM_GOTO_BOTTOM_LEFT_HIGH,
            StateKeys.ARM_GOTO_TOP_RIGHT_HIGH,
            StateKeys.ARM_GOTO_TOP_LEFT_MEDIUM
    };
    private StateKeys[] currentConfig;
    private double armSlidePos;

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(String config){
        HardwareManager hwManager = HardwareManager.getInstance();
        this.gamepad = hwManager.getGamepad2();
        this.armSlidePos = 0;
        this.time = new ElapsedTime();

        if (config.equals("red_left") || config.equals("blue_right")) {
            this.currentConfig = config1;
        } else if (config.equals("red_right") || config.equals("blue_left")) {
            this.currentConfig = config2;
        } else {
            throw new IllegalArgumentException("Config is not valid");
        }
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_GOTO_POS_RECEIVE, 0);
        state.setValue(StateKeys.ARM_GOTO_BOTTOM_RIGHT_HIGH, 0);
        state.setValue(StateKeys.ARM_GOTO_BOTTOM_LEFT_HIGH, 0);
        state.setValue(StateKeys.ARM_GOTO_TOP_LEFT_HIGH, 0);
        state.setValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH, 0);
        state.setValue(StateKeys.ARM_GOTO_TOP_RIGHT_MEDIUM, 0);
        state.setValue(StateKeys.ARM_GOTO_TOP_LEFT_MEDIUM, 0);

        state.setValue(StateKeys.ARM_ROTATION_POS, 0.5);
        state.setValue(StateKeys.ARM_BASE_POS, 0);
        state.setValue(StateKeys.ARM_JOINT_POS, 0);

        state.setValue(StateKeys.ARM_CLAW_CLOSE, 0);
        state.setValue(StateKeys.ARM_CLAW_OPEN, 0);

        state.setValue(StateKeys.AUTO_RIGHT_POSITION, 0);
        state.setValue(StateKeys.AUTO_LEFT_POSITION, 0);
        state.setValue(StateKeys.CONE_POSITION, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue(StateKeys.ARM_ROTATION_POS, gamepad.right_stick_x);
        state.setValue(StateKeys.ARM_BASE_POS, gamepad.left_stick_y);
        if (gamepad.right_bumper) {
            state.setValue(StateKeys.ARM_JOINT_POS, 1);
        } else if (gamepad.left_bumper) {
            state.setValue(StateKeys.ARM_JOINT_POS, -1);
        } else {
            state.setValue(StateKeys.ARM_JOINT_POS, 0);
        }

        armSlidePos = (-gamepad.left_trigger + gamepad.right_trigger) * 20;

        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, armSlidePos);

        if (gamepad.a) {
            state.setValue(StateKeys.ARM_CLAW_CLOSE, 1);
        } else if (gamepad.b) {
            state.setValue(StateKeys.ARM_CLAW_OPEN, 1);
        } else {
            state.setValue(StateKeys.ARM_CLAW_CLOSE, 0);
            state.setValue(StateKeys.ARM_CLAW_OPEN, 0);
        }

        if (gamepad.dpad_down) {
            state.setValue(StateKeys.ARM_GOTO_POS_RECEIVE, 1);
        } else if (gamepad.dpad_up) {
            // CHANGE THIS BACK
            state.setValue(StateKeys.AUTO_RIGHT_POSITION, 1);
        } else if (gamepad.dpad_left) {
            state.setValue(currentConfig[1], 1);
        } else if (gamepad.dpad_right) {
            state.setValue(currentConfig[2], 1);
        } else {
            state.setValue(StateKeys.ARM_GOTO_POS_RECEIVE, 0);
            state.setValue(currentConfig[0], 0);
            state.setValue(currentConfig[1], 0);
            state.setValue(currentConfig[2], 0);
            state.setValue(StateKeys.AUTO_RIGHT_POSITION, 0);
        }

        if (gamepad.x && time.seconds() > 0.5) {
            currentConfig = currentConfig==config1? config2: config1;
            time.reset();
        }

        if (currentConfig == config1) {
            HardwareManager.getInstance().getTelemetry().addLine("Config is red left/ blue right");
        } else {
            HardwareManager.getInstance().getTelemetry().addLine("Config is red right/ blue left");
        }
//        HardwareManager.getInstance().getTelemetry().update();
    }
}
