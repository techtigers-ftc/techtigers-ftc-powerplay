package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.opmodes.steps.ParkingStep;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraRotation;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;

/**
 * The auto-op for the right side of the field
 */
@Autonomous(name = "AutoOp RIGHT", group = "Auto")
public class AutoOpRight extends BaseOpMode {
    private SleeveDetection sleeveDetection;

    @Override
    protected String getSide() {
        return "right";
    }

    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs(String config) {
        return InputBuilder.createAutoOpInputs(createSteps(config), new CameraInput(sleeveDetection, StateKeys.CONE_POSITION), config);
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }

    @Override
    protected void initializeCamera() {
        OpenCvCamera camera = HardwareManager.getInstance().getCamera();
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

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Telemetry telemetry = HardwareManager.getInstance().getTelemetry();
            telemetry.addLine("Sleep timed out!");
            telemetry.update();
        }
    }

    @Override
    protected void cleanupCamera() {
        HardwareManager.getInstance().closeCamera();
    }

    /**
     * Generate steps
     * @param config The side the robot is on. Either left or right.
     * @return The steps
     */
    private static IStep[] createSteps(String config) {
        return new IStep[]{
                new NoOpStep(2000),
                new ActionStep(StateKeys.ARM_CLAW_CLOSE, 2000),
                new ActionStep(StateKeys.AUTO_LEFT_POSITION, 2000),
                new ActionStep(StateKeys.ARM_GOTO_POS_RECEIVE, 2000),
                new ParkingStep(StateKeys.CONE_POSITION, config)
        };
    }
}
