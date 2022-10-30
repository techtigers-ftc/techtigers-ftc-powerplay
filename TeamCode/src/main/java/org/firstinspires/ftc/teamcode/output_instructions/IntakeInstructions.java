package org.firstinspires.ftc.teamcode.output_instructions;

import team.techtigers.ftc.core.Instructions;

public class IntakeInstructions extends Instructions {
    public final double servo1TargetPos;
    public final double servo1Duration;
    public final double servo2TargetPos;
    public final double servo2Duration;

    public IntakeInstructions(Double servo1TargetPos, Double servo1Duration, Double servo2TargetPos, Double servo2Duration) {
        this.servo1Duration = servo1Duration;
        this.servo1TargetPos = servo1TargetPos;
        this.servo2TargetPos = servo2TargetPos;
        this.servo2Duration = servo2Duration;
    }
}
