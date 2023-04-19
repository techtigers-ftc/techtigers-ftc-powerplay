package org.firstinspires.ftc.teamcode.opmodes.steps;

import org.firstinspires.ftc.teamcode.utils.SlideConstants;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.opmodes.steps.IStep;

public class SlidesExtensionStep implements IStep {
    boolean done = false;
    double intakeDistance;
    final double SPEED = 7;
    final double LIMIT = 10.0 / SlideConstants.HORIZONTAL_CM_PER_TICK;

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

            if (state.getValue(StateKeys.DISTANCE_SENSOR) < 3.5 || intakeDistance > LIMIT) {

                if (intakeDistance > LIMIT){
                    state.setValue(StateKeys.ARE_CONES_INTACT, 0);
                }
                state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
                this.done = true;
                return;
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }

        intakeDistance += SPEED;
        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, SPEED);
    }

    @Override
    public boolean isFinished() {
        return this.done;
    }
}
