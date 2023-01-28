package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Input for manipulator controller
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
    private double armX;
    private double armZ;

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(String config){
        this.armSlidePos = 0;
        this.time = new ElapsedTime();

        if (config.equals("left")) {
            this.currentConfig = config1;
        } else if (config.equals("right")) {
            this.currentConfig = config2;
        } else {
            throw new IllegalArgumentException("Config is not valid");
        }

        armX = 0;
        armZ = 0;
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

        state.setValue(StateKeys.IK_X, 0);
        state.setValue(StateKeys.IK_HEIGHT, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, (-gamepad.left_trigger+gamepad.right_trigger)*10);

        if (time.seconds() > 0.3) {
            armX += (gamepad.dpad_left? -5: 0) + (gamepad.dpad_right? 5: 0);
            armZ += (gamepad.dpad_down? -5: 0) + (gamepad.dpad_up? 5: 0);

            state.setValue(StateKeys.IK_X, armX);
            state.setValue(StateKeys.IK_HEIGHT, armZ);

            time.reset();
        }

        // This is an IK test
        if (gamepad.a) {
            state.setValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH, 1);
        } else {
            state.setValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH, 0);
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.GAMEPAD2};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD2);
    }
}
