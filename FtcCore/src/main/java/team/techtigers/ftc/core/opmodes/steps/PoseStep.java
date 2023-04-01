package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;

public class PoseStep implements IStep {
    boolean isFinished;
    double xPos;
    double yPos;
    double heading;

    public PoseStep(double xPos, double yPos, double heading) {
        this.xPos = xPos;
        this.yPos = yPos;
        this.heading = heading;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DEADWHEEL_ROBOT_X, 0);
        state.setValue(StateKeys.DEADWHEEL_ROBOT_Y, 0);
        state.setValue(StateKeys.DEADWHEEL_ROBOT_HEADING, 0);
        this.isFinished = false;
    }

    @Override
    public void update(State state) {
        if (!isFinished) {
            state.setValue(StateKeys.DEADWHEEL_ROBOT_X, xPos);
            state.setValue(StateKeys.DEADWHEEL_ROBOT_Y, yPos);
            state.setValue(StateKeys.DEADWHEEL_ROBOT_HEADING, heading);
            isFinished = true;
        }
    }

    @Override
    public boolean isFinished() {
        return isFinished;
    }
}
