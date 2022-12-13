package org.firstinspires.ftc.teamcode.autoOps;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.BaseOpMode;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.ImuTurn;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.utils.Pid;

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
    protected IInput createInputs(String config) {
        return InputBuilder.createAutoOpInputs(createSteps());
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }

    /**
     * Generate steps
     *
     * @return The steps
     */
    private static IStep[] createSteps() {
        return new IStep[]{
                new NoOpStep(true),
                getParkingMovement(1),
        };
    }

    private static IStep getParkingMovement(int pos) {
        if (pos == 1) {
            return new SerialStep(new IStep[]{
//                    new DeadReckonDriveStep(1000, 0, -0.5),
                    new ImuTurn(new Pid(0.1, 0,8), 0, 1)
            });
        } else if (pos == 2) {
            return new SerialStep(new IStep[]{
                    new DeadReckonDriveStep(1000, 0, -0.5)
            });
        } else if (pos == 3) {
            return new SerialStep(new IStep[]{
                    new DeadReckonDriveStep(1000, 0, -0.5)
            });
        } else {
            return new SerialStep(new IStep[]{
                    new DeadReckonDriveStep(1000, 0, -0.5)
            });
        }
    }
}
