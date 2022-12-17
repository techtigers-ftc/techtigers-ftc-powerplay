package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.checkerframework.checker.units.qual.A;
import org.firstinspires.ftc.teamcode.opmodes.BaseOpMode;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraRotation;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.cv.SleeveDetection;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.DeadReckonDriveStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.ImuTurn;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.ParkingStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.utils.Pid;

/**
 * A sample auto op
 */
@Autonomous(name = "Sample AutoOp", group = "Test")
public class SampleAutoOpMode extends BaseOpMode {
    private SleeveDetection sleeveDetection;
    private OpenCvCamera camera;

    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs(String config) {
        return InputBuilder.createAutoOpInputs(createSteps(), new CameraInput(sleeveDetection, StateKeys.CONE_POSITION));
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }

    @Override
    protected void initializeCamera() {
        camera = HardwareManager.getInstance().getCamera();
        sleeveDetection = new SleeveDetection();
        camera.setPipeline(sleeveDetection);

        camera.openCameraDeviceAsync(new OpenCvCamera.AsyncCameraOpenListener()
        {
            @Override
            public void onOpened()
            {
                camera.startStreaming(320,240, OpenCvCameraRotation.SIDEWAYS_LEFT);
            }

            @Override
            public void onError(int errorCode) {}
        });
    }

    /**
     * Generate steps
     *
     * @return The steps
     */
    private static IStep[] createSteps() {
        return new IStep[]{
                new NoOpStep(2000),
                new ActionStep(StateKeys.ARM_GOTO_POS_RECEIVE, 4300),
                new ActionStep(StateKeys.ARM_CLAW_CLOSE, 2000),
                new ActionStep(StateKeys.AUTO_RIGHT_POSITION, 2000),
                new ActionStep(StateKeys.ARM_GOTO_POS_RECEIVE, 2000),
                new ParkingStep(StateKeys.CONE_POSITION)
        };
    }
}
