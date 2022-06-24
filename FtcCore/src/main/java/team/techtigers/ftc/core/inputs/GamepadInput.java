package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.Range;

import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class GamepadInput implements IInput  {
    private Gamepad gamepad;
    private double direction;
    private double power;
    private String name;

    /**
     *
     * @param direction is the drive direction
     * @param power is the drive power
     * @param name is the gamepad name
     */
    public GamepadInput(double direction, double power, String name) {
        this.direction = direction;
        this.power = power;
        this.name = name;
    }

    /**
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(this.name + "Direction", 0);
        state.setValue(this.name + "Power", 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double x = gamepad.left_stick_x;
        double y = gamepad.left_stick_y;
        double direction = (double) Math.atan2(y,-x);
        double power = Range.clip(Math.hypot(x, y), -1,1);
        state.setValue(this.name + "Direction", direction);
        state.setValue(this.name + "Power", power);
    }

}
