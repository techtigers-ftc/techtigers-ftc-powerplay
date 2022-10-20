package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Takes the encoder of the slide and pushes the velocity of the slide in ticks per second into state
 */
public class MotorVelocityInput implements IInput {
    private double prevTime = 0;
    private double prevTicks = 0;
    private DcMotor slideMotor;
    private StateKeys name;

    /**
     * Sets class variables
     * @param motor Slide motor object
     */
    public MotorVelocityInput(DcMotor motor, StateKeys name){
        this.slideMotor = motor;
        this.name = name;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.SLIDE_TICKS_PER_SECOND, 0);
    }


    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double currTime = state.getValue(StateKeys.TIME);
        double currTicks = slideMotor.getCurrentPosition();

        double deltaTime =  currTime - this.prevTime;
        double deltaTicks = currTicks - prevTicks;

        state.setValue(name, deltaTicks/deltaTime);

        this.prevTicks = currTicks;
        this.prevTime = currTime;
    }
}
