package org.firstinspires.ftc.teamcode.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.utils.Pid;

public class ConeStripAlignmentStep implements IStep {
    Pid xPid = new Pid(1, 0, 0);
    Pid yPid = new Pid(1, 0, 0);
    double intial_x, intial_y, target_x, target_y;

    public ConeStripAlignmentStep(double target_x, double target_y) {
        this.target_x = target_x;
        this.target_y = target_y;
    }

    @Override
    public void init(State state) {
        try {
            this.intial_x = state.getValue(StateKeys.CONE_STRIP_X_CENTER);
            this.intial_y = state.getValue(StateKeys.CONE_STRIP_Y_CENTER);
        } catch (StatePropertyNotFoundException e) {

        }

    }

    @Override
    public void update(State state) {
        try {
            state.setValue(StateKeys.DRIVE_POWER_X, this.xPid.calculateOutput(state.getValue(StateKeys.CONE_STRIP_X_CENTER) - this.target_x));
            state.setValue(StateKeys.DRIVE_POWER_Y, this.xPid.calculateOutput(state.getValue(StateKeys.CONE_STRIP_Y_CENTER) - this.target_y));
        } catch (StatePropertyNotFoundException e) {

        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
