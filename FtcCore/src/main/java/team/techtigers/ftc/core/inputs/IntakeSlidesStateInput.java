package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Base slides input that is used for both Horizontal and Vertical slides
 */
public class IntakeSlidesStateInput implements IInput {
    StateKeys slidePosition, slideVelocity, slideAcceleration;

    /**
     * Create a SlidesStateInput
     * @param slidesEncoder The StateKey used for the position of the slide
     * @param slideVelocity The StateKey used for the velocity of the slide
     * @param slideAcceleration The StateKey used for the acceleration of the slide
     */
    public IntakeSlidesStateInput(StateKeys slidesEncoder, StateKeys slideVelocity, StateKeys slideAcceleration) {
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

    }
}
