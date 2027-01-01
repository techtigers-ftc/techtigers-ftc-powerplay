package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Creates a time instance to be used through all inputs. Will return values in seconds
 */
public class TimeInput implements IInput {
    ElapsedTime time;

    /**
     * Initializes the time
     */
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
        state.setValue(StateKeys.TIME, time.seconds());
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        return;
    }
}
