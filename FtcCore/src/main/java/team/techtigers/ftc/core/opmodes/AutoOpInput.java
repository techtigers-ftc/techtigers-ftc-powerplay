package team.techtigers.ftc.core.opmodes;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.inputs.IInput;

/**
 * The AutoOpInput, which puts values into state to simulate inputs
 */
public class AutoOpInput implements IInput {
    IStep[] steps;
    int currentIndex;
    boolean isFinished = true;

    /**
     * Initialize autoOpMode input using list of ISteps
     * @param steps
     */
    public AutoOpInput(IStep[] steps) {
        this.steps = steps;
        this.currentIndex = 0;
    }

    @Override
    public void init(State state) {
        return;
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (currentIndex >= this.steps.length) {
            return;
        }
        IStep currStep = this.steps[this.currentIndex];
        if (this.isFinished) {
            this.isFinished = currStep.isFinished();
            this.currentIndex += 1;
            currStep = this.steps[this.currentIndex];
            currStep.init(state);
        }

        currStep.update(state);
    }
}
