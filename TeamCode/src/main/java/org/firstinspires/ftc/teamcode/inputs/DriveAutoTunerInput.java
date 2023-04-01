package org.firstinspires.ftc.teamcode.inputs;

import java.util.ArrayList;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonTurnStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;

/**
 * Used to run tuning profiles
 */
public class DriveAutoTunerInput implements IInput {
    private AutoOpInput autoInput;
    private boolean isInAutoMode;
    private TuningRunResult runResults;

    @Override
    public void init(State state) {
        autoInput = new AutoOpInput(new IStep[]{});
        autoInput.init(state);
        isInAutoMode = false;
        runResults = new TuningRunResult();
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (isInAutoMode) {
            if (autoInput.isFinished()) {
                isInAutoMode = false;
                runResults.captureEncoderDiffResults(state, 12000);
            } else {
                autoInput.update(state);
            }
        } else {
            if (state.getValue(StateKeys.TUNER_STATUS) == 1) {
                autoInput = createAutoInput(state);
                autoInput.init(state);
                isInAutoMode = true;
                state.setValue(StateKeys.TUNER_CANCEL, 0);
                state.setValue(StateKeys.TUNER_STATUS, 0);
            } else if (state.getValue(StateKeys.TUNER_CANCEL) == 1) {
                runResults = new TuningRunResult();
            } else if (state.getValue(StateKeys.TUNER_AUTO_ADJUST) == 1) {
                state.setValue(StateKeys.TUNER_PARAM_1, getGain()[0]);
                state.setValue(StateKeys.TUNER_PARAM_2, getGain()[1]);
                runResults = new TuningRunResult();
            }
        }
    }

    private AutoOpInput createAutoInput(State state) throws StatePropertyNotFoundException {
        switch ((int) state.getValue(StateKeys.TUNER_ACTION)) {
            case 0:
                return new AutoOpInput(new IStep[]{
                        new DeadReckonDriveStep(2.5, -0.4, 0),
                        new DeadReckonTurnStep(1.9, -0.3),
                        new DeadReckonDriveStep(2.0, -0.4, 0),
                        new DeadReckonTurnStep(1.9, 0.3),
                        new DeadReckonDriveStep(2.5, 0.4, 0),
                });

            default:
                return new AutoOpInput(new IStep[]{new NoOpStep()});
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[0];
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
    }

    /**
     * @return The number of tests that have been run
     */
    public int getAmountOfTests() {
        return runResults.getResultCount();
    }

    /**
     * Returns a new gain to change values
     */
    public double[] getGain() throws StatePropertyNotFoundException {
        State state = State.getInstance();
        double factor = runResults.calculateGainFactor();
        double newLeftGain = (1 + factor) * state.getValue(StateKeys.TUNER_PARAM_1);
        double newRightGain = (1 - factor) * state.getValue(StateKeys.TUNER_PARAM_2);

        return new double[] {newLeftGain, newRightGain};
    }
}
