package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class TimeInput implements IInput {
    ElapsedTime time;

    @Override
    public void init(State state) {
        state.setValue(StateKeys.TIME, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        this.time = new ElapsedTime();
        state.setValue(StateKeys.TIME, time.milliseconds());
    }
}
