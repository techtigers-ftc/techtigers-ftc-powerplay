package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;

import team.techtigers.ftc.core.processors.ISubprocessor;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * The subprocessor controlling the drive instructions
 */
public class DriverSubprocessor implements ISubprocessor<DriveInstructions> {

    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public DriveInstructions process(State state) throws StatePropertyNotFoundException {
        return new DriveInstructions(
                state.getValue(StateKeys.DRIVE_POWER_X),
                state.getValue(StateKeys.DRIVE_POWER_Y),
                state.getValue(StateKeys.TURN_POWER)
        );
    }
}
