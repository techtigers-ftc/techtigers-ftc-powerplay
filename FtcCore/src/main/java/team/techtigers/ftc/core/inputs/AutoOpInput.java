package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;

/**
 * The AutoOpInput, which puts values into state to simulate inputs
 */
public class AutoOpInput implements IInput {
    private final IStep[] steps;
    private int currentIndex;
    private IStep currentStep;

    /**
     * Initialize autoOpMode input using list of ISteps
     *
     * @param steps The steps that will be executed in the auto-op
     */
    public AutoOpInput(IStep[] steps) {
        this.steps = steps;
        this.currentIndex = -1;
    }

    @Override
    public void init(State state) {
        goToNextStep(state);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        currentStep.update(state);
        if (currentStep.isFinished()) {
            goToNextStep(state);
        }
    }

    /**
     * After a step has been completed, starts the next step
     *
     * @param state The state object
     */
    private void goToNextStep(State state) {
        this.currentIndex += 1;
        this.currentStep = currentIndex >= this.steps.length ? new NoOpStep() : this.steps[this.currentIndex];
        this.currentStep.init(state);
    }

    /**
     * @return True if the input is done running all steps, false if not
     */
    public boolean isFinished() {
        return currentIndex >= steps.length;
    }

    /**
     * Stop current execution
     */
    public void cancel() {
        this.currentStep = new NoOpStep();
        currentIndex = steps.length;
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[0];
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {

    }
}
