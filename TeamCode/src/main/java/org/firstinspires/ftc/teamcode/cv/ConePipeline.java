package org.firstinspires.ftc.teamcode.cv;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;

import team.techtigers.ftc.core.cv.BasePipeline;

/**
 * The pipeline for cone placement detection
 */
public class ConePipeline extends BasePipeline {
    private int position;
    private Mat mat;

    // TODO: Adjust constants below
    private static final Rect ROI = new Rect();
    private final double PERCENT_COLOR_THRESHOLD = 0.3;
    private static Scalar LOWER_BOUND_LEFT = new Scalar(0, 0, 0);
    private static Scalar UPPER_BOUND_LEFT = new Scalar(0, 0, 0);
    private static Scalar LOWER_BOUND_RIGHT = new Scalar(0, 0, 0);
    private static Scalar UPPER_BOUND_RIGHT = new Scalar(0, 0, 0);
    private static Scalar LOWER_BOUND_MIDDLE = new Scalar(0, 0, 0);
    private static Scalar UPPER_BOUND_MIDDLE = new Scalar(0, 0, 0);
    Scalar[][] bounds = new Scalar[][] {
            new Scalar[] {
                    LOWER_BOUND_LEFT, UPPER_BOUND_LEFT
            },
            new Scalar[] {
                    LOWER_BOUND_RIGHT, UPPER_BOUND_RIGHT
            },
            new Scalar[] {
                    LOWER_BOUND_MIDDLE, UPPER_BOUND_MIDDLE
            }
    };


    private boolean isReady;


    /**
     * Initialize position to non-value
     */
    public ConePipeline() {
        this(ConePositions.CONE_LEFT);
    }

    /**
     * Initialize the pipeline with a default position
     * @param defaultPosition The default position to use if no position is detected.
     */
    public ConePipeline(int defaultPosition) {
        this.position = defaultPosition;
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

        double[] percs = new double[3];
        this.isReady = true;
        Imgproc.cvtColor(input, mat, Imgproc.COLOR_RGB2HSV);
        Mat tempMat = new Mat();

        for (int i = 0; i < 3; i++) {
            Core.inRange(mat, bounds[i][0], bounds[i][1], tempMat);
            Imgproc.rectangle(mat, ROI, new Scalar(100, 0, 0), 3);
            Mat subWithROI = mat.submat(ROI);
            double colorValue = Core.sumElems(subWithROI).val[0] / ROI.area() / 255;
            percs[i] = colorValue;
            subWithROI.release();
        }
        int maxIndex = maxIndex(percs);
        if (maxIndex == 0) {
            this.position = ConePositions.CONE_LEFT;
        }
        else if (maxIndex == 1) {
            this.position = ConePositions.CONE_MIDDLE;
        }
        else if (maxIndex == 2) {
            this.position = ConePositions.CONE_RIGHT;
        }
        return mat;
    }

    public static int maxIndex(double[] elements) {
        int index = -1;
        double maxSoFar = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < elements.length; i ++) {
            if (elements[i] > maxSoFar) {
                maxSoFar = elements[i];
                index = i;
            }
        }
        return index;
    }



    /**
     * Is the pipeline ready
     * @return if it is ready or not
     */
    public boolean isReady(){
        return this.isReady;
    }


//    // Change given RGB to HSV to simplify color comparison.
//        Imgproc.cvtColor(input, mat, Imgproc.COLOR_RGB2HSV);
//
//
//    // Filter colors not in between bounds for hue.
//        Core.inRange(mat, LOWER_BOUND, UPPER_BOUND, mat);
//
//        Imgproc.rectangle(mat, LEFT_ROI, new Scalar(100, 0, 0), 3);
//        Imgproc.rectangle(mat, RIGHT_ROI, new Scalar(100, 0, 0), 3);
//
//    // Extract regions of interest, where we expect the shipping hub to be
//    Mat left = mat.submat(LEFT_ROI);
//    Mat right = mat.submat(RIGHT_ROI);
//
//    // Determine the percentage of pixels that are inside the color bound
//    double leftValue = Core.sumElems(left).val[0] / LEFT_ROI.area() / 255;
//    double rightValue = Core.sumElems(right).val[0] / RIGHT_ROI.area() / 255;
//
//    // TODO: Adjust below logic as necessary
//        if (leftValue > PERCENT_COLOR_THRESHOLD) {
//        this.position = ConePositions.CONE_LEFT;
//    } else if (rightValue > PERCENT_COLOR_THRESHOLD) {
//        this.position = ConePositions.CONE_MIDDLE;
//    } else {
//        this.position = ConePositions.CONE_RIGHT;
//    }
//
//        left.release();
//        right.release();
//
//        return mat;
}
