package team.techtigers.ftc.core.inputs;
import com.qualcomm.robotcore.hardware.DcMotor;
import team.techtigers.ftc.core.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.utils.HardwareManager;

public class RightEncoderInput implements IInput {
    private double lastPos;
    private double actualPos;
    private DcMotor encoder;

    public RightEncoderInput(){
        encoder = HardwareManager.getInstance().getRightEncoder();
        lastPos=0;
        actualPos=0;
    }

    @Override
    public void init(State state) {
        state.setValue("delta_right_ticks",0);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        lastPos = actualPos;
        actualPos = -encoder.getCurrentPosition();
        state.setValue("delta_right_ticks",actualPos - lastPos);
    }
}
