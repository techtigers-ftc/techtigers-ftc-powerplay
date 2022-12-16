package team.techtigers.ftc.core.opmodes.steps;

import com.qualcomm.robotcore.util.ElapsedTime;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

public class ActionStep implements IStep{
    ElapsedTime currTime;
    double time;
    StateKeys key;
    boolean isFinished;

    public ActionStep(StateKeys key, double time){
        this.key = key;
        this.time = time;
        currTime = new ElapsedTime();
    }

    @Override
    public void init(State state) {
        state.setValue(key, 0);
        this.isFinished = false;
        currTime.reset();
    }

    @Override
    public void update(State state) {
        state.setValue(key, 1);
        if (currTime.milliseconds() > time){
            state.setValue(key, 0);
            this.isFinished = true;
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
