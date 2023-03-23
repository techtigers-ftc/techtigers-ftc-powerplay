package org.firstinspires.ftc.teamcode.cv;

import static org.opencv.imgproc.Imgproc.drawContours;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.MatOfPoint;
import org.opencv.core.MatOfPoint2f;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

import java.util.ArrayList;
import java.util.List;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.cv.BasePipeline;

public class PoleDetection extends BasePipeline {
    private Mat mat;
    static final Scalar minBound = new Scalar(15, 70, 70);
    static final Scalar maxBound = new Scalar(40, 255, 255);
    private double answer = 0;
    public State state;
//    static final Scalar minBound = new Scalar(0, 0, 0);
//    static final Scalar maxBound = new Scalar(359, 255, 255);
    public PoleDetection (State state) {
        this.state = state;
    }
    @Override
    public double getData() {
//        return this.answer;
        return this.answer;
    }


    @Override
    public Mat processFrame(Mat input) {
        Mat original = input.clone();

        int erosion_size = 5;
        int dilation_size = 5;

        Imgproc.cvtColor(input, input, Imgproc.COLOR_RGB2HSV);
//        Rect ROI = new Rect(new Point(75, 52),
//                new Point(80, 57));
//
//        Imgproc.rectangle(
//                original,
//                new Point(75, 52),
//                new Point(80, 57),
//                new Scalar(85, 255, 255),
//                2
//        );
//        Mat testRoi = input.submat(ROI);
//        Scalar thing = Core.sumElems(testRoi);
//        this.state.setValue(StateKeys.TEST_HUE, Core.sumElems(testRoi).val[0]/ROI.area());
//        this.state.setValue(StateKeys.TEST_SATURATION, Core.sumElems(testRoi).val[1]/ROI.area());
//        this.state.setValue(StateKeys.TEST_VALUE, Core.sumElems(testRoi).val[2]/ROI.area());
//        this.state.setValue(StateKeys.TEST_HUE, 10);
//        this.state.setValue(StateKeys.TEST_SATURATION, 10);
//        this.state.setValue(StateKeys.TEST_SATURATION, 10);
//        this.answer = (int) thing.val[0];

        Mat eroded = new Mat();
        Mat erodeElement = Imgproc.getStructuringElement(Imgproc.MORPH_RECT, new  Size(2*erosion_size + 1, 2*erosion_size+1));
        Imgproc.erode(input, input, erodeElement);

        Mat dilated = new Mat();
        Mat dilateElement = Imgproc.getStructuringElement(Imgproc.MORPH_RECT, new  Size(2*dilation_size + 1, 2*dilation_size+1));
        Imgproc.dilate(input, input, dilateElement);

        Mat finalMat = new Mat();
//        return input;
        Core.inRange(input, minBound, maxBound, input);
//        Core.bitwise_not(input, input);

        List<MatOfPoint> contours = new ArrayList<>();
        Mat hierarchy = new Mat();
        eroded.release();
        dilated.release();
        finalMat.release();
//        this.answer = (int) Core.sumElems(input).val[0] / (480*360 * 255);
        Imgproc.findContours(input, contours, hierarchy, Imgproc.RETR_TREE,
                Imgproc.CHAIN_APPROX_SIMPLE);


//        Scalar color = new Scalar(0, 0, 255);
//        Imgproc.drawContours(input, contours, -1, color, 2, Imgproc.LINE_8,
//                hierarchy, 2, new Point() ) ;

        MatOfPoint2f approxCurve = new MatOfPoint2f();
        double maxArea = 0;
        Rect maxRect = new Rect();
        for (int i=0; i<contours.size(); i++) {
            MatOfPoint2f contour2f = new MatOfPoint2f( contours.get(i).toArray() );
            double approxDistance = Imgproc.arcLength(contour2f, true)*0.02;
            Imgproc.approxPolyDP(contour2f, approxCurve, approxDistance, true);

            MatOfPoint points = new MatOfPoint( approxCurve.toArray() );

//            points.

            Rect rect = Imgproc.boundingRect(points);
            if (rect.area() > maxRect.area()) {
                maxRect = rect;
            }

            Imgproc.rectangle(original, new Point(rect.x,rect.y), new Point(rect.x+rect.width,rect.y+rect.height), new Scalar(255, 0, 0, 255), 3);
//            System.out.println("Contour " + i + "(" + rect.x + ", " + rect.y + ") and (" + (rect.x+rect.width) + ", " + (rect.y+rect.height + ")"));
        }
        Imgproc.rectangle(original, new Point(maxRect.x,maxRect.y), new Point(maxRect.x+maxRect.width,maxRect.y+maxRect.height), new Scalar(255, 0, 0, 255), 3);
        if (maxRect.width == 0) {
            this.answer = 0;
        } else {
//            y = 14.23015 + (42.64205 - 14.23015) / (1 + (x/42.49586)^(4.66991))
//            y = 1355.303x^(-1)
            double regressionAdjustment = -0.146486173 * maxRect.height + 1.796723169;
            this.answer = (1005.32)/maxRect.height * 1.118 - 1.42;
        }
        state.setValue(StateKeys.YELLOW_AMOUNT, this.answer);
        return original;
    }

    private List<Point> getCornersFromPoints(final List<Point> points) {
        double minX = 0;
        double minY = 0;
        double maxX = 0;
        double maxY = 0;
        int minXIndex = -1;
        int minYIndex = -1;
        int maxXIndex = -1;
        int maxYIndex = -1;

        for (int i  = 0; i < points.size(); i++) {
            Point point = points.get(i);
            double x = point.x;
            double y = point.y;

            if (minX == 0 || x < minX) {
                minX = x;
                minXIndex = i;
            }
            if (minY == 0 || y < minY) {
                minY = y;
                minYIndex = i;
            }
            if (maxX == 0 || x > maxX) {
                maxX = x;
                maxXIndex = i;
            }
            if (maxY == 0 || y > maxY) {
                maxY = y;
                maxYIndex = i;
            }
        }

        List<Point> corners = new ArrayList<>(4);
        corners.add(points.get(minXIndex));
        corners.add(points.get(minYIndex));
        corners.add(points.get(maxXIndex));
        corners.add(points.get(maxYIndex));

        return corners;
    }

}
