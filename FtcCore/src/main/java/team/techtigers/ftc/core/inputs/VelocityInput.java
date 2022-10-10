package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class VelocityInput implements IInput {
    private double velocity;
    private double prevX = 0;
    private double prevY = 0;
    private double prevTime = 0;
    private double currX = 0;
    private double currY = 0;
    private double currTime = 0;

    @Override
    public void init(State state) {
        state.setValue(StateKeys.VELOCITY_X, 0);
        state.setValue(StateKeys.VELOCITY_Y, 0);
    }


    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        this.currTime =  state.getValue(StateKeys.TIME);
        double elapsedTime =  this.currTime - this.prevTime;
        this.currX = state.getValue(StateKeys.ROBOT_X);
        this.currY = state.getValue(StateKeys.ROBOT_Y);
        double distance = Math.sqrt(Math.pow(this.currX - this.prevX, 2) + Math.pow(this.currY - this.prevY, 2));
        velocity = distance/elapsedTime;
        state.setValue(StateKeys.ROBOT_SPEED, velocity);
        state.setValue(StateKeys.VELOCITY_X, (this.currX - this.prevX)/elapsedTime);
        state.setValue(StateKeys.VELOCITY_Y, (this.currY - this.prevY)/elapsedTime);
        this.prevX = this.currX;
        this.prevY = this.currY;
        this.prevTime = this.currTime;
    }
}
