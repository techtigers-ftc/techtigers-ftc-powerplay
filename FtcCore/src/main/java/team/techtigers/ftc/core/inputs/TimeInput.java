package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class TimeInput implements IInput {
    ElapsedTime time;

    public TimeInput() {
        time = new ElapsedTime();
        time.reset();
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.TIME, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue(StateKeys.TIME, time.milliseconds());
    }
}
