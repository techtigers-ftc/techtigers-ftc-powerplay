package org.firstinspires.ftc.teamcode.autoOps;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.BaseOpMode;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;

/**
 * A sample auto op
 */
@TeleOp(name = "Sample AutoOp", group = "Test")
public class SampleAutoOpMode extends BaseOpMode {

    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs() {
        return InputBuilder.createAutoOpInputs(createSteps());
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }

    /**
     * Generate steps
     * @return The steps
     */
    private static IStep[] createSteps() {
        return new IStep[] {
                new NoOpStep(true),
                new DeadReckonDriveStep(3000, 0, 0.5),
                new DeadReckonDriveStep(3000, 0, -0.5),
        };
    }
}
