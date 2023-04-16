package team.techtigers.ftc.core.inputs;

import com.qualcomm.robotcore.hardware.Servo;

import org.openftc.easyopencv.OpenCvCamera;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.cv.BasePipeline;

/**
 * The input that takes the result from the camera pipeline and puts it into state
 */
public class CameraInput implements IInput {
    BasePipeline pipeline;
    StateKeys key;
    OpenCvCamera openCvCamera;
    Servo cameraServo;
    boolean writePos;

    /**
     * Initialize the input with a specific pipeline and key where values will be set
     * This is to avoid using many pipelines simultaneously
     *
     * @param pipeline The initial pipeline to be used
     * @param key      The StateKey which will be used
     */
    public CameraInput(BasePipeline pipeline, StateKeys key) {
        this.pipeline = pipeline;
        this.key = key;
        this.writePos = true;
    }

    /**
     * Set the pipeline
     *
     * @param pipeline The pipeline that will be set
     */
    public void setPipeline(BasePipeline pipeline) {
        this.pipeline = pipeline;
    }

    @Override
    public void init(State state) {
        state.setValue(this.key, 0);
        cameraServo.setPosition(0.5);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (writePos) {
            state.setValue(this.key, this.pipeline.getData());
            writePos = false;
            cameraServo.setPosition(0.9);
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.OPENCV_CAMERA, Hardware.CAMERA_SERVO};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        this.openCvCamera = (OpenCvCamera) hardwareManager.getHardware(Hardware.OPENCV_CAMERA);
        this.cameraServo = (Servo) hardwareManager.getHardware(Hardware.CAMERA_SERVO);
        openCvCamera.setPipeline(pipeline);
    }
}