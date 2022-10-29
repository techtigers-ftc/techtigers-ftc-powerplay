package team.techtigers.ftc.core.cv;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;

/**
 * The pipeline for cone placement detection
 */
public class ConePipeline extends BasePipeline{
    private int position;
    private Mat mat;
    // TODO: Adjust constants below
    private static final Rect LEFT_ROI = new Rect();
    private static final Rect RIGHT_ROI = new Rect();
    private final double PERCENT_COLOR_THRESHOLD = 0;
    private static Scalar LOWER_BOUND = new Scalar(0, 0, 0);
    private static Scalar UPPER_BOUND = new Scalar(0, 0, 0);

    private boolean isReady;


    /**
     * Initialize position to non-value
     */
    public ConePipeline() {
        this.position = -1;
    }

    /**
     * Determine the position of the cone
     * @return the position of the cone as an integer
     */
    @Override
    public int getData() {
        return this.position;
    }


    @Override
    public Mat processFrame(Mat input) {
        this.isReady = true;
        // Change given RGB to HSV to simplify color comparison.
        Imgproc.cvtColor(input, mat, Imgproc.COLOR_RGB2HSV);

        // Filter colors not in between bounds for hue.
        Core.inRange(mat, LOWER_BOUND, UPPER_BOUND, mat);

        Imgproc.rectangle(mat, LEFT_ROI, new Scalar(100, 0, 0), 3);
        Imgproc.rectangle(mat, RIGHT_ROI, new Scalar(100, 0, 0), 3);

        // Extract regions of interest, where we expect the shipping hub to be
        Mat left = mat.submat(LEFT_ROI);
        Mat right = mat.submat(RIGHT_ROI);

        // Determine the percentage of pixels that are inside the color bound
        double leftValue = Core.sumElems(left).val[0] / LEFT_ROI.area() / 255;
        double rightValue = Core.sumElems(right).val[0] / RIGHT_ROI.area() / 255;

        // TODO: Adjust below logic as necessary
        if (leftValue > PERCENT_COLOR_THRESHOLD) {
            this.position = CameraDataConstants.CONE_LEFT;
        } else if (rightValue > PERCENT_COLOR_THRESHOLD) {
            this.position = CameraDataConstants.CONE_MIDDLE;
        } else {
            this.position = CameraDataConstants.CONE_RIGHT;
        }

        left.release();
        right.release();

        return mat;
    }

    /**
     * Is the pipeline ready
     * @return if it is ready or not
     */
    public boolean isReady(){
        return this.isReady;
    }
}
