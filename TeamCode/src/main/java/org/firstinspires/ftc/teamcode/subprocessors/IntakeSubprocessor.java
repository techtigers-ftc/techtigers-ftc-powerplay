package org.firstinspires.ftc.teamcode.subprocessors;

import org.firstinspires.ftc.teamcode.output_instructions.IntakeInstructions;

import team.techtigers.ftc.core.Instructions;

public class IntakeSubprocessor {

    public IntakeInstructions getIntakeInstructions(Instructions baseInstructions){
        double servo1TargetPos=0;
        double servo1Duration=0;
        double servo2TargetPos=0;
        double servo2Duration=0;

        if (baseInstructions.getValue("isBButtonPressed") == 1){
            servo1TargetPos = 50;
            servo1Duration = 2;
            servo2TargetPos = 50;
            servo2Duration = 2;
        }
        return new IntakeInstructions(servo1TargetPos,servo1Duration,servo2TargetPos,servo2Duration);
    }
}
