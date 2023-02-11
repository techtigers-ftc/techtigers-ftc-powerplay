package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.outputinstructions.SwivelCameraInstructions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.processors.ISubprocessor;

public class SwivelCameraSubprocessor implements ISubprocessor<SwivelCameraInstructions> {


    double MULTIPLYING_CONSTANT = 0.00555555555;
    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public SwivelCameraInstructions process(State state) throws StatePropertyNotFoundException {
        double left = state.getValue(StateKeys.LEFT_SWIVEL_ANGLE);
        double right = state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE);

        if (!Double.isNaN(right)) {
            return new SwivelCameraInstructions(angleToPower(100 - left * 100/90), angleToPower(90 - right * 100/90));
        }
        return new SwivelCameraInstructions(angleToPower(100), angleToPower(100));
    }

    private double angleToPower(double angle){
        return 0.005556 * angle;
    }
}
