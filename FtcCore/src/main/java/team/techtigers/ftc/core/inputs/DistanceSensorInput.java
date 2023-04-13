package team.techtigers.ftc.core.inputs;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

public class DistanceSensorInput implements IInput, IUseHardware {

    private com.qualcomm.robotcore.hardware.DistanceSensor colorSensor;


    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[] {Hardware.DISTANCE_SENSOR};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        this.colorSensor = (com.qualcomm.robotcore.hardware.DistanceSensor) hardwareManager.getHardware(Hardware.DISTANCE_SENSOR);
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DISTANCE_SENSOR, 0);
        state.setValue(StateKeys.CONES_LEFT, 5);
        state.setValue(StateKeys.ARE_CONES_INTACT, 1);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        state.setValue(StateKeys.DISTANCE_SENSOR, this.colorSensor.getDistance(DistanceUnit.CM));
    }
}
