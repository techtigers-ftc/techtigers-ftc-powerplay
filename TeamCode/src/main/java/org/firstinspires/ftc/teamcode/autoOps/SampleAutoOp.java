package org.firstinspires.ftc.teamcode.autoOps;

import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;

/**
 * A sample auto op
 */
public class SampleAutoOp extends BaseAutoOp{

    public SampleAutoOp() {
        super(createSteps());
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
