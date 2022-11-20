package org.firstinspires.ftc.teamcode.subprocesses;

import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.outputinstructions.DropperInstructions;

import team.techtigers.ftc.core.ISubprocessor;
import team.techtigers.ftc.core.State;

public class DropperSubprocessor implements ISubprocessor<DropperInstructions> {
    private ElapsedTime time;

    public DropperSubprocessor() {
        time = new ElapsedTime();
        time.reset();
    }
    /**
     * Computes necessary values and sets them to the instructions
     *
     * @param state object that represents current status of the robot
     */
    @Override
    public DropperInstructions process(State state) {
//        if (time.seconds() < 2) {
//            return new DropperInstructions(0, 0, 0, 1, 0);
//        } else {
//            return new DropperInstructions(0, 0, 1, 1, 0);
//        }
        return new DropperInstructions(0, 0, 1, 0, 0);
    }
}
