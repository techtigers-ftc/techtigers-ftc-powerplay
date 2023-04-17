package org.firstinspires.ftc.teamcode.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.opmodes.steps.IStep;

public class SlidesExtensionStep implements IStep {
    boolean done = false;
    double intakeDistance;
    final double speed = 7;

    public SlidesExtensionStep() {
        intakeDistance = 0;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
    }

    @Override
    public void update(State state)  {
        try {
            if (state.getValue(StateKeys.ARE_CONES_INTACT) == 0) {
                state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
                this.done = true;
                return;
            }

            if (state.getValue(StateKeys.DISTANCE_SENSOR) < 2.5 || intakeDistance > 200) {

                if (intakeDistance > 200){
                    state.setValue(StateKeys.ARE_CONES_INTACT, 0);
                }
                state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
                this.done = true;
                return;
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        intakeDistance += speed;
        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, speed);
    }

    @Override
    public boolean isFinished() {
        return this.done;
    }
}
