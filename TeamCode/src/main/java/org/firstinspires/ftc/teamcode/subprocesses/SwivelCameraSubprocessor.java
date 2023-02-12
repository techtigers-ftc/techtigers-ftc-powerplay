package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.outputinstructions.SwivelCameraInstructions;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.processors.ISubprocessor;

public class SwivelCameraSubprocessor implements ISubprocessor<SwivelCameraInstructions> {
    private final static double TICKS_PER_DEGREE = 1/180; // 1 is 180 degrees of motion, therefore 1/180 is ticks per degree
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
            return new SwivelCameraInstructions(angleToPower(90 - left), angleToPower(90 - right));
        }
        return new SwivelCameraInstructions(angleToPower(90), angleToPower(90));
    }

    private double angleToPower(double angle){
        return TICKS_PER_DEGREE * angle;
    }
}
