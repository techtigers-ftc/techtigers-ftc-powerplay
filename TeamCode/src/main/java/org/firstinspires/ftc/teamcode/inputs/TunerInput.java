package org.firstinspires.ftc.teamcode.inputs;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonTurnStep;
import team.techtigers.ftc.core.opmodes.steps.IKStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;

/**
 * Used to run tuning profiles
 */
public class TunerInput implements IInput {
    private AutoOpInput autoInput;

    @Override
    public void init(State state) {
        autoInput = new AutoOpInput(new IStep[]{});
        autoInput.init(state);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (!autoInput.isFinished()) {
            if (state.getValue(StateKeys.TUNER_CANCEL) == 1) {
                autoInput.cancel();
                state.setValue(StateKeys.TUNER_CANCEL, 0);
            } else {
                autoInput.update(state);
            }
        } else {
            if (state.getValue(StateKeys.TUNER_STATUS) == 1) {
                autoInput = createAutoInput(state);
                autoInput.init(state);
                state.setValue(StateKeys.TUNER_CANCEL, 0);
                state.setValue(StateKeys.TUNER_STATUS, 0);
            }
        }
    }

    private AutoOpInput createAutoInput(State state) throws StatePropertyNotFoundException {
        switch ((int) state.getValue(StateKeys.TUNER_ACTION)) {
//            case 0:
//                return new AutoOpInput(new IStep[]{
//                        new DeadReckonDriveStep(2.5, -0.3, 0),
//                        new DeadReckonTurnStep(2.0, -0.3),
//                        new DeadReckonDriveStep(1.5, -0.3, 0),
//                        new DeadReckonTurnStep(2.0, 0.3),
//                        new DeadReckonDriveStep(2.0, 0.3, 0),
//                });
//            case 1:
//                return new AutoOpInput(new IStep[]{
//                        new DeadReckonDriveStep(3.0, -0.3, 0),
//                        new DeadReckonTurnStep(4.25, -0.3),
//                        new DeadReckonDriveStep(3.5, 0.3, 0),
//                });
            case 0:
                return new AutoOpInput(new IStep[]{
                        new IKStep(45, 0, 0, 2)
                });
            case 1:
                return new AutoOpInput(new IStep[]{
                        new IKStep(30, 0, 0, 2)
                });
            case 2:
                return new AutoOpInput(new IStep[]{
                        new IKStep(54, 0, 0, 2)
                });
            default:
                return new AutoOpInput(new IStep[] {new NoOpStep()});
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[0];
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {

    }
}
