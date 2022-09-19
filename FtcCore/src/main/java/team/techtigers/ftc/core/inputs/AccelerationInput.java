package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class AccelerationInput implements IInput {
    double time_between_readings;
    double prevVX = 0;
    double prevVY = 0;
    double currVX = 0;
    double currVY = 0;

    public AccelerationInput(double time_between_readings) {
        this.time_between_readings = time_between_readings;
    }
    @Override
    public void init(State state) {
        state.setValue(StateKeys.ROBOT_ACCELERATION_X, 0);
        state.setValue(StateKeys.ROBOT_ACCELERATION_Y, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        // Assuming here that heading is in radians
        double heading = state.getValue(StateKeys.ROBOT_HEADING);
        this.currVX = state.getValue(StateKeys.ROBOT_SPEED) * Math.cos(heading);
        this.currVY = state.getValue(StateKeys.ROBOT_SPEED) * Math.sin(heading);
        state.setValue(StateKeys.ROBOT_ACCELERATION_X, (currVX - prevVX)/this.time_between_readings);
        state.setValue(StateKeys.ROBOT_ACCELERATION_Y, (currVY - prevVY)/this.time_between_readings);
        this.prevVX = this.currVX;
        this.prevVY = this.currVY;
    }
}
