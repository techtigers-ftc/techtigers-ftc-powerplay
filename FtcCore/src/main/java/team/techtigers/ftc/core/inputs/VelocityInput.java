package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class VelocityInput implements IInput {
    private double prevX = 0;
    private double prevY = 0;
    private double prevTime = 0;

    @Override
    public void init(State state) {
        state.setValue(StateKeys.VELOCITY_X, 0);
        state.setValue(StateKeys.VELOCITY_Y, 0);
    }


    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double currTime = state.getValue(StateKeys.TIME);
        double elapsedTime =  currTime - this.prevTime;
        double currX = state.getValue(StateKeys.ROBOT_X);
        double currY = state.getValue(StateKeys.ROBOT_Y);
        double distance = Math.sqrt(Math.pow(currX - this.prevX, 2) + Math.pow(currY - this.prevY, 2));
        double velocity = distance / elapsedTime;
        state.setValue(StateKeys.ROBOT_SPEED, velocity);
        state.setValue(StateKeys.VELOCITY_X, (currX - this.prevX)/elapsedTime);
        state.setValue(StateKeys.VELOCITY_Y, (currY - this.prevY)/elapsedTime);
        this.prevX = currX;
        this.prevY = currY;
        this.prevTime = currTime;
    }
}
