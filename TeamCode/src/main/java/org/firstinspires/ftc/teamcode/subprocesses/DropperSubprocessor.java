package org.firstinspires.ftc.teamcode.subprocesses;

import org.firstinspires.ftc.teamcode.outputinstructions.DropperInstructions;

import team.techtigers.ftc.core.ISubprocessor;
import team.techtigers.ftc.core.State;

public class DropperSubprocessor implements ISubprocessor<DropperInstructions> {
    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public DropperInstructions process(State state) {
        return new DropperInstructions(0, 0, 0, 0, 0);
    }
}
