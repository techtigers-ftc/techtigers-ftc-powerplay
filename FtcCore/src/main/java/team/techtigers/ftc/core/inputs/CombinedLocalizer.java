package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class CombinedLocalizer implements IInput{
    double initialX;
    double initialY;
    double initalHeading;

    public CombinedLocalizer(double initialX, double initialY, double initalHeading){
        this.initalHeading = initalHeading;
        this.initialX = initialX;
        this.initialY = initialY;
    }
    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        return;
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.ROBOT_X, initialX);
        state.setValue(StateKeys.ROBOT_Y, initialY);
        state.setValue(StateKeys.ROBOT_HEADING, initalHeading);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        int divisor = 0;
        double x = 0;
        double y = 0;
        double h = 0;

        if (state.getValue(StateKeys.IS_LEFT_CAMERA_DETECTING) == 1){
            x = x + state.getValue(StateKeys.LEFT_CAM_ROBOT_X);
            y = y + state.getValue(StateKeys.LEFT_CAM_ROBOT_Y);
//            h = h + state.getValue(StateKeys.LEFT_CAM_ROBOT_HEADING);
            divisor++;
        }

        if (state.getValue(StateKeys.IS_RIGHT_CAMERA_DETECTING) == 1){
            x = x + state.getValue(StateKeys.RIGHT_CAM_ROBOT_X);
            y = y + state.getValue(StateKeys.RIGHT_CAM_ROBOT_Y);
//            h = h + state.getValue(StateKeys.RIGHT_CAM_ROBOT_HEADING);
            divisor++;
        }

        x = x + state.getValue(StateKeys.DEADWHEEL_ROBOT_X);
        y = y + state.getValue(StateKeys.DEADWHEEL_ROBOT_Y);
        h = h + state.getValue(StateKeys.DEADWHEEL_ROBOT_HEADING);
        divisor ++;

        h = h + state.getValue(StateKeys.IMU_ROBOT_HEADING);

        state.setValue(StateKeys.ROBOT_X, x/divisor);
        state.setValue(StateKeys.ROBOT_Y, y/divisor);
        state.setValue(StateKeys.ROBOT_HEADING, h/2);
    }
}
