package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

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

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(){
        HardwareManager hwManager = HardwareManager.getInstance();
        this.gamepad = hwManager.getGamepad2();
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.INTAKE_SLIDE_POWER, 0);
        state.setValue(StateKeys.INTAKE_GOTO_POS_1, 0);
        state.setValue(StateKeys.TEST_ARTICULATION, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue(StateKeys.INTAKE_SLIDE_POWER, -gamepad.left_trigger + gamepad.right_trigger);
        state.setValue(StateKeys.INTAKE_GOTO_POS_1, gamepad.a? 1: 0);

        if (gamepad.a){
            state.setValue(StateKeys.TEST_ARTICULATION, 1);
        } else {
            state.setValue(StateKeys.TEST_ARTICULATION, 0);
        }
    }
}
