package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

/**
 * Executes an action during the auto-op
 */
public class ActionStep implements IStep {
    ElapsedTime currTime;
    double time;
    double value;
    StateKeys key;
    boolean isFinished;
    int counter;

    /**
     * Initializes the step
     *
     * @param key  The Statekey to set
     * @param key  The value to set the set the Statekey to
     * @param time The duration of the step
     */
    public ActionStep(StateKeys key, double value, double time) {
        this.key = key;
        this.value = value;
        this.time = time;
        currTime = new ElapsedTime();
        counter = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(key, 0);
        this.isFinished = false;
        currTime.reset();
    }

    @Override
    public void update(State state) {
        if (counter == 0) {
            state.setValue(key, value);
            counter++;
        } else {
            state.setValue(key, 0);
        }
        if (currTime.seconds() > time) {
            this.isFinished = true;
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
