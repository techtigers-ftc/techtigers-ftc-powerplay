package org.firstinspires.ftc.teamcode.inputs;

import org.checkerframework.checker.units.qual.A;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.PoseStep;
import team.techtigers.ftc.core.utils.Pid;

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
//                        new DeadReckonDriveStep(2.5, -0.4, 0),
//                        new DeadReckonTurnStep(2.1, -0.3),
//                        new DeadReckonDriveStep(2.0, -0.4, 0),
//                        new DeadReckonTurnStep(2.1, 0.3),
//                        new DeadReckonDriveStep(2.0, 0.3, 0),
//                });
//            case 1:
//                return new AutoOpInput(new IStep[]{
//                        new DeadReckonDriveStep(3.0, -0.3, 0),
//                        new DeadReckonTurnStep(4.2, -0.3),
//                        new DeadReckonDriveStep(3.5, 0.4, 0),
//                });
            case 0:
                return new AutoOpInput(new IStep[]{
                        new PoseStep(150, 150, Math.PI/2.0),
                        new IKFieldStep(180, 120, 80, 2),
                });
            case 1:
                return new AutoOpInput(new IStep[]{
                        new PoseStep(150, 150, Math.PI/2.0),
                        new IKFieldStep(120, 120, 50, 2),
                });
//            case 1:
//                return new AutoOpInput(new IStep[]{
//                        new IKRobotStep(40, 0, 0, 2),
//                });
//            case 2:
//                return new AutoOpInput(new IStep[]{
//                        new IKRobotStep(state.getValue(StateKeys.TUNER_PARAM_4), 0, 0, 2),
//                });
//            case 0:
//                return new AutoOpInput(new IStep[]{
//                        new IKRobotStep(30, 0, 30, 2),
//                        new IKRobotStep(30, state.getValue(StateKeys.TUNER_PARAM_2), 30, 2)
//                });
//            case 0:
//                try {
//                    return new AutoOpInput(new IStep[]{
//                            new P2PDriveStep(1.1, 2),
//                    });
//                } catch (ProfileCalculationException e) {
//                    throw new RuntimeException(e.getMessage());
//                }
//            case 0:
//                Pid[] X_PID = new Pid[] {new Pid(0.02, 3, 2), new Pid(0, 0, 0), new Pid(-0.2, 0, 0)};
//                Pid[] Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.1, 0, 0), new Pid(-0.2, 0, 0)};
//
//                try {
//                    return new AutoOpInput(new IStep[]{
//                            new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(124, 0, 0), X_PID),
//                            new ActionStep(StateKeys.DEADWHEEL_ROBOT_Y, 0,0.01),
//                            new NoOpStep(2),
//                            new P2PDriveStep(1, new Pose2D(124, 0, 0), new Pose2D(124, 24, 0), Y_PID),
//                            new NoOpStep(1),
//                            new IKRobotStep(143, -18, 85, 4),
//                            new ActionStep(StateKeys.ARM_CLAW, 0, 0.5),
//                    });
//                } catch (ProfileCalculationException e) {
//                    throw new RuntimeException(e.getMessage());
//                }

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
}
