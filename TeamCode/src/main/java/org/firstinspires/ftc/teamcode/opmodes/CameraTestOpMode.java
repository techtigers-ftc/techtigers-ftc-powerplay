package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.ClassFactory;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.navigation.VuforiaLocalizer;
import org.firstinspires.ftc.robotcore.external.tfod.TFObjectDetector;
import org.firstinspires.ftc.teamcode.utils.InputBuilder;

import team.techtigers.ftc.core.cv.ConePipeline;
import team.techtigers.ftc.core.inputs.IInput;

@TeleOp(name = "Camera Test", group = "Test")
public class CameraTestOpMode extends BaseOpMode{

    private static final String TFOD_MODEL_ASSET = "PowerPlay.tflite";
    // private static final String TFOD_MODEL_FILE  = "/sdcard/FIRST/tflitemodels/CustomTeamModel.tflite";


    private static final String[] LABELS = {
            "1 Bolt",
            "2 Bulb",
            "3 Panel"
    };

    private static final String VUFORIA_KEY =
            "AS0as6v/////AAABmcQ2o+69u0yGsilP3ShU2NAN3NggpM20Xk1DblpSrFO7Te/1gwdqk3J83LMZSn5iGCqrBXiCUpoIVoBoyZ+1e6z7q4CyJI3bSSMiF/3SnRsiw1aob7uLATsJeADRyvDFq4H+TxD1ARIIYcpoZDcP4B+o3Z3lbRebOehl5ajflzlxMKhXDN58Qy7zPd1rjhR08bJ0T3IWR68/uwXx8sNo8NEbRjJ3ZfjCLe+UCOUr4b8JZPKfLj0yYwB/H/HyyT9feCvnlWHl/fX7I0Gr17RcbqeXnwqs9xf6zhbs2BflUsPFA9rdRvrW9rcmepVWmoo4fbQTHR3T2k0Ei45ju8Tay29+oLjm7Fzpzkh1kAtNWkdf";

    private VuforiaLocalizer vuforia;

    private TFObjectDetector tfod;



    @Override
    protected String getHardwareConfig() {
        return "default";
    }

    @Override
    protected IInput createInputs(String config) {
        return InputBuilder.createInputs(config);
    }

    @Override
    protected Boolean isUsingDebug() {
        return false;
    }

    @Override
    protected void initializeCamera() {
        return;
    }

    @Override
    public void runOpMode() {
        initVuforia();
        initTfod();
        tfod.setZoom(1.0, 16.0/9.0);
        telemetry.addData(">", "Press Play to start op mode");
        telemetry.update();

        super.runOpMode();
    }

    private void initVuforia() {
        /*
         * Configure Vuforia by creating a Parameter object, and passing it to the Vuforia engine.
         */
        VuforiaLocalizer.Parameters parameters = new VuforiaLocalizer.Parameters();

        parameters.vuforiaLicenseKey = VUFORIA_KEY;
        parameters.cameraName = hardwareMap.get(WebcamName.class, "Camera");

        //  Instantiate the Vuforia engine
        vuforia = ClassFactory.getInstance().createVuforia(parameters);
    }

    /**
     * Initialize the TensorFlow Object Detection engine.
     */
    private void initTfod() {
        int tfodMonitorViewId = hardwareMap.appContext.getResources().getIdentifier(
                "tfodMonitorViewId", "id", hardwareMap.appContext.getPackageName());
        TFObjectDetector.Parameters tfodParameters = new TFObjectDetector.Parameters(tfodMonitorViewId);
        tfodParameters.minResultConfidence = 0.75f;
        tfodParameters.isModelTensorFlow2 = true;
        tfodParameters.inputSize = 300;
        tfod = ClassFactory.getInstance().createTFObjectDetector(tfodParameters, vuforia);

        // Use loadModelFromAsset() if the TF Model is built in as an asset by Android Studio
        // Use loadModelFromFile() if you have downloaded a custom team model to the Robot Controller's FLASH.
        tfod.loadModelFromAsset(TFOD_MODEL_ASSET, LABELS);
        // tfod.loadModelFromFile(TFOD_MODEL_FILE, LABELS);


    }

}
