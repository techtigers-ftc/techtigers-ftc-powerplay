package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;

public class SerialStep implements IStep {
    IStep[] steps;
    private int currentIndex;
    private IStep currentStep;

    public SerialStep(IStep[] steps) {
        this.steps = steps;
        this.currentIndex = -1;
    }

    /**
     * Initialize the step and values in state
     *
     * @param state The state
     */
    @Override
    public void init(State state) {
        goToNextStep(state);
    }

    /**
     * Update the state
     *
     * @param state The state
     */
    @Override
    public void update(State state) {
        if (currentStep.isFinished()) {
            goToNextStep(state);
        }
        currentStep.update(state);
    }

    /**
     * Is the step completed
     *
     * @return Whether the step is completed
     */
    @Override
    public boolean isFinished() {
        return false;
    }

    private void goToNextStep(State state) {
        this.currentIndex += 1;
        this.currentStep = currentIndex >= this.steps.length ? new NoOpStep() : this.steps[this.currentIndex];
        this.currentStep.init(state);
    }
}
