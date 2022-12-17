package org.firstinspires.ftc.teamcode.autoOps;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.opmodes.BaseOpMode;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;
import org.openftc.easyopencv.OpenCvCamera;
import org.openftc.easyopencv.OpenCvCameraRotation;

import team.techtigers.ftc.core.cv.BasePipeline;
import team.techtigers.ftc.core.cv.SleeveDetection;
import team.techtigers.ftc.core.inputs.IInput;

@TeleOp
public class ConeDetectionAutoOp extends BaseOpMode {
    private SleeveDetection sleeveDetection;
    private OpenCvCamera camera;

    // Name of the Webcam to be set in the config
    private String webcamName = "Camera";

    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs() {
        return InputBuilder.createInputs();
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }

    @Override
    public void runOpMode() {
        HardwareManager.reset();

        HardwareManager.initialize(
                hardwareMap,
                telemetry,
                gamepad1,
                gamepad2,
                "default");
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

        while (!isStarted()) {
            telemetry.addData("ROTATION: ", sleeveDetection.getPosition());
            telemetry.update();
        }

        waitForStart();
    }
}
