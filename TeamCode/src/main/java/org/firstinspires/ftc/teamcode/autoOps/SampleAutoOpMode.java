package org.firstinspires.ftc.teamcode.autoOps;

import org.firstinspires.ftc.teamcode.opmodes.BaseOpMode;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;

/**
 * A sample auto op
 */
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
                new DeadReckonDriveStep(2, 0.2, 0.1),
                new DeadReckonDriveStep(3, -0.2, 0.1),
                new DeadReckonDriveStep(3, 0.2, -0.1),
                new DeadReckonDriveStep(3, -0.2, -0.1),
        };
    }
}
