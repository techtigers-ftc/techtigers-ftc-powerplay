package team.techtigers.ftc.core.inputs;

import org.opencv.core.Mat;

import java.lang.reflect.Type;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class SwivelCameraTargetingInput implements IInput{
    double[] TOP_RIGHT = new double[]{-87.63, 179.07};
    double[] TOP_LEFT = new double[]{87.63, 179.07};
    double[] BOTTOM_RIGHT = new double[]{-87.63, -179.07};
    double[] BOTTOM_LEFT = new double[]{87.63, -179.07};

    double[][] images = new double[][]{TOP_RIGHT, TOP_LEFT, BOTTOM_RIGHT, BOTTOM_LEFT};
    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {

    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.LEFT_SWIVEL_ANGLE, 0);
        state.setValue(StateKeys.RIGHT_SWIVEL_ANGLE, 0);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
       double deltaX = TOP_LEFT[0] - state.getValue(StateKeys.ROBOT_X);
       double deltaY = TOP_LEFT[1] - state.getValue(StateKeys.ROBOT_Y);
        System.out.println("dX: " + deltaX + "dY: " + deltaY);

       double theta = Math.atan(deltaX/deltaY);
        System.out.println("theta: " + theta);

       double rightAngle = -1*(theta - state.getValue(StateKeys.ROBOT_HEADING));
        System.out.println("rightAngle: " + Math.toDegrees(rightAngle));

       if (rightAngle > 180){
           rightAngle = 180;
       }
        if (rightAngle < 0){
            rightAngle = 0;
        }
        state.setValue(StateKeys.RIGHT_SWIVEL_ANGLE, Math.toDegrees(rightAngle));




    }
}
