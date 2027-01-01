package org.firstinspires.ftc.teamcode.cv;

import org.opencv.core.Core;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.core.Scalar;
import org.opencv.imgproc.Imgproc;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.cv.BasePipeline;

public class ColorTunerPipeline extends BasePipeline {
    State state;

    public ColorTunerPipeline(State state) {
        this.state = state;
    }

    @Override
    public double getData() {
        return 0;
    }

    @Override
    public Mat processFrame(Mat input) {
        Imgproc.cvtColor(input, input, Imgproc.COLOR_RGB2HSV);
        Rect ROI = new Rect(new Point(75, 52),
                new Point(80, 57));

        Imgproc.rectangle(
                input,
                new Point(75, 52),
                new Point(80, 57),
                new Scalar(85, 255, 255),
                2
        );
        Mat testRoi = input.submat(ROI);
        Scalar thing = Core.sumElems(testRoi);
        this.state.setValue(StateKeys.TEST_HUE, Core.sumElems(testRoi).val[0]/ROI.area());
        this.state.setValue(StateKeys.TEST_SATURATION, Core.sumElems(testRoi).val[1]/ROI.area());
        this.state.setValue(StateKeys.TEST_VALUE, Core.sumElems(testRoi).val[2]/ROI.area());

        return input;
    }
}
