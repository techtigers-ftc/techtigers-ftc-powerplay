package org.firstinspires.ftc.teamcode.cv;

import static org.opencv.imgproc.Imgproc.drawContours;

import com.sun.tools.javac.util.Pair;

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

public class ConeAlignmentPipeline extends BasePipeline {
    double answer2;
    static final Scalar minBoundCone = new Scalar(30, 100, 150);
    static final Scalar maxBoundCone = new Scalar(200, 255, 255);
//    static final Scalar minBoundCone = new Scalar(85, 230, 225);
//    static final Scalar maxBoundCone = new Scalar(100, 260, 245);
    static final Scalar minBoundStrip = new Scalar(85, 225, 240);
    static final Scalar maxBoundStrip = new Scalar(100, 250, 260);
    private Pair<Double, Double> answer = new Pair<Double, Double>(0., 0.);
    public State state;
    //    static final Scalar minBound = new Scalar(0, 0, 0);
//    static final Scalar maxBound = new Scalar(359, 255, 255);

    public ConeAlignmentPipeline (State state) {
        this.state = state;
    }

    @Override
    public double getData() {
        return this.answer2;
    }

    public Pair<Double, Double> getData2() {
        return this.answer;
//        p.
//        return this.answer;
//        return this.answer;
    }


    @Override
    public Mat processFrame(Mat input) {
        Mat original = input.clone();
        int tuned_x = 50;
        int tuned_y = 100;
        int erosion_size = 5;
        int dilation_size = 5;

        Imgproc.cvtColor(input, input, Imgproc.COLOR_RGB2HSV);
        Rect ROI = new Rect(new Point(75, 52),
                new Point(80, 57));

//        Imgproc.rectangle(
//                original,
//                new Point(75, 52),
//                new Point(80, 57),
//                new Scalar(85, 255, 255),
//                2
//        );
        Mat testRoi = input.submat(ROI);
        Scalar thing = Core.sumElems(testRoi);
        this.state.setValue(StateKeys.TEST_HUE, Core.sumElems(testRoi).val[0]/ROI.area());
        this.state.setValue(StateKeys.TEST_SATURATION, Core.sumElems(testRoi).val[1]/ROI.area());
        this.state.setValue(StateKeys.TEST_VALUE, Core.sumElems(testRoi).val[2]/ROI.area());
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
        Mat maskedCone = new Mat();
        Mat maskedStrip = new Mat();
        Core.inRange(input, minBoundCone, maxBoundCone, maskedCone);
        Core.inRange(input, minBoundStrip, maxBoundStrip, maskedStrip);

        Core.bitwise_or(maskedCone, maskedStrip, input);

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

        double center_x = maxRect.x + maxRect.width/2;
        double center_y = maxRect.y + maxRect.height/2;
        state.setValue(StateKeys.CONE_STRIP_X_CENTER, center_x);
        state.setValue(StateKeys.CONE_STRIP_Y_CENTER, center_y);
        this.answer2 = (center_x-tuned_x)/480;

        this.answer = new Pair<>((center_x-tuned_x)/480, (center_y-tuned_y)/360);

        return original;

    }

}
