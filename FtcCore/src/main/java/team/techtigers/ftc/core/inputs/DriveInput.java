package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.util.Range;
import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class DriveInput implements IInput {
    private double direction;
    private double power;

    public DriveInput() {
        this.direction = direction;
        this.power = power;
    }

    /**
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue("driveDirection", 0);
        state.setValue("drivePower", 0);
    }

    /**
     * @param state
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        double x = state.getValue("controllerx");
        double y = -1*(state.getValue("controllery"));
        this.direction = (double) Math.atan2(y,-x);
        this.power = Range.clip(Math.hypot(x, y), -1,1);
    }
}
