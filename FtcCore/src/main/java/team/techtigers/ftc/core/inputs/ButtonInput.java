package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class ButtonInput implements IInput {
    private Gamepad gamepad;

    public ButtonInput(Gamepad gamepad) {
        this.gamepad = gamepad;
    }
    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.A_BUTTON_PRESSED, 0);
        state.setValue(StateKeys.B_BUTTON_PRESSED, 0);
        state.setValue(StateKeys.X_BUTTON_PRESSED, 0);
        state.setValue(StateKeys.Y_BUTTON_PRESSED, 0);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (gamepad.a){
            state.setValue(StateKeys.A_BUTTON_PRESSED, 1);
        } else{
            state.setValue(StateKeys.A_BUTTON_PRESSED, 0);
        }
        if (gamepad.b){
            state.setValue(StateKeys.B_BUTTON_PRESSED, 1);
        } else{
            state.setValue(StateKeys.B_BUTTON_PRESSED, 0);
        }
        if (gamepad.x){
            state.setValue(StateKeys.X_BUTTON_PRESSED, 1);
        } else{
            state.setValue(StateKeys.X_BUTTON_PRESSED, 0);
        }
        if (gamepad.y){
            state.setValue(StateKeys.Y_BUTTON_PRESSED, 1);
        } else{
            state.setValue(StateKeys.Y_BUTTON_PRESSED, 0);
        }
    }
}
