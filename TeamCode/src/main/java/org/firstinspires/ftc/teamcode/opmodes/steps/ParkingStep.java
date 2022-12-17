package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.cv.ConePositions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;

public class ParkingStep implements IStep {
    private StateKeys key;
    private IStep step;

    public ParkingStep(StateKeys key) {
        this.key = key;
        this.step = null;
    }

    private IStep getParkingMovement(int pos) {
        switch (pos) {
            case ConePositions.CONE_LEFT:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(1500, 0, -0.4),
                        new DeadReckonDriveStep(1500, 0.4, 0)
                });
            case ConePositions.CONE_MIDDLE:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(2000, 0, -0.5)
                });
            case ConePositions.CONE_RIGHT:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(1000, 0, -0.5),
                        new DeadReckonDriveStep(1500, -0.4, 0)
                });
            default:
                return new SerialStep(new IStep[]{
                        new DeadReckonDriveStep(1000, 0, -0.5)
                });
        }
    }

    @Override
    public void init(State state) {
        try {
            step = getParkingMovement((int) state.getValue(key));
        } catch (StatePropertyNotFoundException e) {
            throw new IllegalArgumentException("Key is not set in ParkingStep");
        }
        step.init(state);
    }

    @Override
    public void update(State state) {
        step.update(state);
    }

    @Override
    public boolean isFinished() {
        return step.isFinished();
    }
}
