package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

/**
 * Base slides input that is used for both Horizontal and Vertical slides
 */
public class BaseSlidesStateInput implements IInput {
    StateKeys slidePosition, slideVelocity, slideAcceleration;
    double lastPosition = 0;
    double position = 0;
    double lastVelocity = 0;
    double velocity = 0;
    double acceleration = 0;
    double time = 0;
    double lastTime = 0;

    /**
     * Create a SlidesStateInput
     * @param slidesEncoder The StateKey used for the position of the slide
     * @param slideVelocity The StateKey used for the velocity of the slide
     * @param slideAcceleration The StateKey used for the acceleration of the slide
     */
    public BaseSlidesStateInput(StateKeys slidesEncoder, StateKeys slideVelocity, StateKeys slideAcceleration) {
        this.slidePosition = slidesEncoder;
        this.slideVelocity = slideVelocity;
        this.slideAcceleration = slideAcceleration;
    }

    @Override
    public void init(State state) {
        state.setValue(this.slidePosition, 0);
        state.setValue(this.slideVelocity, 0);
        state.setValue(this.slideAcceleration, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        this.lastTime = this.time;

        this.time = state.getValue(StateKeys.TIME);
        double timeDelta = this.time - this.lastTime;

        this.lastPosition = this.position;
        this.position = state.getValue(this.slidePosition);

        this.lastVelocity = this.velocity;
        this.velocity = (this.position - this.lastPosition)/timeDelta;

        this.acceleration = (this.velocity - this.lastVelocity)/timeDelta;

        state.setValue(this.slidePosition, this.position);
        state.setValue(this.slideVelocity, this.velocity);
        state.setValue(this.slideAcceleration, this.acceleration);
    }
}
