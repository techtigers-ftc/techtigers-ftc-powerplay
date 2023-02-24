package team.techtigers.ftc.core.inputs;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import com.qualcomm.hardware.bosch.BNO055IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;

/**
 * Puts the heading of the robot into state
 */
public class ImuInput implements IInput{
    private BNO055IMU imu;
    Orientation imuOrientation;
    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        this.imuOrientation = this.imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.RADIANS);
        double heading = imuOrientation.firstAngle;
        state.setValue(StateKeys.IMU_ROBOT_HEADING, heading);
    }

    /**
     * Used to update the state object with new values
     *
     * @param state The state object
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        this.imuOrientation = this.imu.getAngularOrientation(AxesReference.INTRINSIC, AxesOrder.ZYX, AngleUnit.RADIANS);
        double heading = imuOrientation.firstAngle;
        if (state.getValue(StateKeys.TUNER_CANCEL) == 1){

        }
        state.setValue(StateKeys.IMU_ROBOT_HEADING, heading * (0.97645));
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.IMU};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        this.imu = (BNO055IMU) hardwareManager.getHardware(Hardware.IMU);
    }
}
