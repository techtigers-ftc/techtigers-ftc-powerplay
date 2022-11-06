package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class AccelerationInput implements IInput {
    private double prevVX = 0;
    private double prevVY = 0;
    private double prevTime = 0;
    private double currVX = 0;
    private double currVY = 0;
    private double currTime = 0;


    @Override
    public void init(State state) {
        state.setValue(StateKeys.ROBOT_ACCELERATION_X, 0);
        state.setValue(StateKeys.ROBOT_ACCELERATION_Y, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        // Assuming here that heading is in radians
        this.currTime =  state.getValue(StateKeys.TIME);
        double elapsedTime =  this.currTime - this.prevTime;
        double heading = state.getValue(StateKeys.ROBOT_HEADING);
        this.currVX = state.getValue(StateKeys.ROBOT_SPEED) * Math.cos(heading);
        this.currVY = state.getValue(StateKeys.ROBOT_SPEED) * Math.sin(heading);
        state.setValue(StateKeys.ROBOT_ACCELERATION_X, (currVX - prevVX)/elapsedTime);
        state.setValue(StateKeys.ROBOT_ACCELERATION_Y, (currVY - prevVY)/elapsedTime);
        this.prevVX = this.currVX;
        this.prevVY = this.currVY;
        this.prevTime = this.currTime;
    }
}
