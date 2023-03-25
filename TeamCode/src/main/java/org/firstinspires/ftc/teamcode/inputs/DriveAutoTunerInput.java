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
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;

/**
 * Used to run tuning profiles
 */
public class DriveAutoTunerInput implements IInput {
    private AutoOpInput autoInput;
    private boolean isInAutoMode;
    private ArrayList<Double> headingValues;

    private final double TARGET_HEADING = 0;

    @Override
    public void init(State state) {
        autoInput = new AutoOpInput(new IStep[]{});
        autoInput.init(state);
        isInAutoMode = false;
        headingValues = new ArrayList<>();
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (isInAutoMode) {
            if (autoInput.isFinished()) {
                isInAutoMode = false;
                headingValues.add(state.getValue(StateKeys.ROBOT_HEADING) - TARGET_HEADING);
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
                headingValues = new ArrayList<Double>();
            } else if (state.getValue(StateKeys.TUNER_AUTO_ADJUST) == 1) {
                state.setValue(StateKeys.TUNER_PARAM_1, getGain() * state.getValue(StateKeys.TUNER_PARAM_1));
            }
        }
    }

    private AutoOpInput createAutoInput(State state) throws StatePropertyNotFoundException {
        switch ((int) state.getValue(StateKeys.TUNER_ACTION)) {
            case 0:
                return new AutoOpInput(new IStep[]{
                        new DeadReckonDriveStep(2.5, -0.4, 0),
                        new DeadReckonTurnStep(2.1, -0.3),
                        new DeadReckonDriveStep(2.0, -0.4, 0),
                        new DeadReckonTurnStep(2.1, 0.3),
                        new DeadReckonDriveStep(2.0, 0.3, 0),
                });
            case 1:
                return new AutoOpInput(new IStep[]{
                        new DeadReckonDriveStep(3.0, -0.3, 0),
                        new DeadReckonTurnStep(4.2, -0.3),
                        new DeadReckonDriveStep(3.5, 0.4, 0),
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
        return headingValues.size();
    }

    /**
     * Returns a new gain to change values
     */
    public double getGain() {
        double sum = 0;
        for (double value: headingValues) {
            sum += value;
        }
//        return headingValues.size()/sum;
        return 0.5;
    }
}
