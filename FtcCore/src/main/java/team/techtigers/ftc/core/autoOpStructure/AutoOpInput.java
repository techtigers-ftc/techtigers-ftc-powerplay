package team.techtigers.ftc.core.autoOpStructure;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.autoOpStructure.steps.IStep;
import team.techtigers.ftc.core.inputs.IInput;

public class AutoOpInput implements IInput {
    IStep[] steps;
    int currentIndex;
    int length;
    boolean changedLast = false;

    AutoOpInput(IStep[] steps) {
        this.length = steps.length;
        if (this.length == 0) {
            throw new IllegalArgumentException("AutoOpInput received steps of length 0");
        }
        this.steps = steps;
        this.currentIndex = 0;
    }

    @Override
    public void init(State state) {

    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (currentIndex >= this.length) {
            return;
        }
        IStep currStep = this.steps[this.currentIndex];
        if (currStep.isFinished()) {
            this.currentIndex += 1;
            currStep.init();
        }

        currStep.update(state);
    }
}
