package org.firstinspires.ftc.teamcode.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;

public class SlidesExtensionStep implements IStep {
    boolean done = false;

    @Override
    public void init(State state) {
        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
        state.setValue(StateKeys.AUTO_CONES_REMAINING,5);
    }

    @Override
    public void update(State state)  {
        try {
            if (state.getValue(StateKeys.DISTANCE_SENSOR) < 3) {
                state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
                this.done = true;
                state.setValue(StateKeys.INTAKE_CLAW, 1);
                double autoConesRemaining = state.getValue(StateKeys.AUTO_CONES_REMAINING);
                state.setValue(StateKeys.AUTO_CONES_REMAINING,autoConesRemaining-1);
                return;
            }
        } catch (Exception e) {

        }

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 10);
    }

    @Override
    public boolean isFinished() {
        return this.done;
    }
}
