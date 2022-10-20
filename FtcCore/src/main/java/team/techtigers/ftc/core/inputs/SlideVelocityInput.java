package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.DcMotor;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Takes the encoder of the slide and pushes the velocity of the slide in ticks per second into state
 */
public class SlideVelocityInput implements IInput {
    private double prevTime = 0;
    private double prevTicks = 0;
    private DcMotor slideMotor;

    /**
     * Sets class variables
     * @param slideMotor Slide motor object
     */
    public SlideVelocityInput(DcMotor slideMotor){
        this.slideMotor = slideMotor;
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

        state.setValue(StateKeys.SLIDE_TICKS_PER_SECOND, deltaTicks/deltaTime);

        this.prevTicks = currTicks;
        this.prevTime = currTime;
    }
}
