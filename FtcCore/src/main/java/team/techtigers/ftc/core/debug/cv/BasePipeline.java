package team.techtigers.ftc.core.debug.cv;

import org.openftc.easyopencv.OpenCvPipeline;

/**
 * The base pipeline that will be used
 */
public abstract class BasePipeline extends OpenCvPipeline {

    /**
     * Method to return data after processing an image
     *
     * @return An integer representing position, image, etc.
     * Constants for these ints MUST be defined in CameraDataConstants
     */
    public abstract int getData();
}
