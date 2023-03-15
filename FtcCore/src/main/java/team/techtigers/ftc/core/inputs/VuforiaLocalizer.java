package team.techtigers.ftc.core.inputs;

import static org.firstinspires.ftc.robotcore.external.navigation.AngleUnit.DEGREES;
import static org.firstinspires.ftc.robotcore.external.navigation.AngleUnit.RADIANS;
import static org.firstinspires.ftc.robotcore.external.navigation.AxesOrder.XYZ;
import static org.firstinspires.ftc.robotcore.external.navigation.AxesOrder.XZY;
import static org.firstinspires.ftc.robotcore.external.navigation.AxesReference.EXTRINSIC;

import static java.lang.Math.PI;

import org.firstinspires.ftc.robotcore.external.ClassFactory;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.robotcore.external.matrices.OpenGLMatrix;
import org.firstinspires.ftc.robotcore.external.matrices.VectorF;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;
import org.firstinspires.ftc.robotcore.external.navigation.VuforiaTrackable;
import org.firstinspires.ftc.robotcore.external.navigation.VuforiaTrackableDefaultListener;
import org.firstinspires.ftc.robotcore.external.navigation.VuforiaTrackables;

import java.util.ArrayList;
import java.util.List;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Uses the camera and Vuforia VuMarks to localize the robot
 */
public class VuforiaLocalizer implements IInput {

    private static final String VUFORIA_KEY =
            "AS0as6v/////AAABmcQ2o+69u0yGsilP3ShU2NAN3NggpM20Xk1DblpSrFO7Te/1gwdqk3J83LMZSn5iGCqrBX" +
                    "iCUpoIVoBoyZ+1e6z7q4CyJI3bSSMiF/3SnRsiw1aob7uLATsJeADRyvDFq4H+TxD1ARIIYcpoZDcP4B+" +
                    "o3Z3lbRebOehl5ajflzlxMKhXDN58Qy7zPd1rjhR08bJ0T3IWR68/uwXx8sNo8NEbRjJ3ZfjCLe+UCOUr4b8" +
                    "JZPKfLj0yYwB/H/HyyT9feCvnlWHl/fX7I0Gr17RcbqeXnwqs9xf6zhbs2BflUsPFA9rdRvrW9rcmepVWmoo4fbQ" +
                    "THR3T2k0Ei45ju8Tay29+oLjm7Fzpzkh1kAtNWkdf";

    // Since ImageTarget trackables use mm to specifiy their dimensions, we must use mm for all the physical dimension.
    // We will define some constants and conversions here
    private static final float mmPerInch = 25.4f;
    private static final float mmTargetHeight = 6 * mmPerInch;          // the height of the center of the target image above the floor
    private static final float halfField = (float) (70.25 * mmPerInch);
    private static final float halfTile = 12 * mmPerInch;
    private static final float oneAndHalfTile = (float) (35.125 * mmPerInch);


    // Class Members
    private OpenGLMatrix lastLocation = null;

    private VuforiaTrackables targets = null;
    private WebcamName webcamName = null;
    private int cameraMonitorViewId = 0;
    private List<VuforiaTrackable> allTrackables;


    private final String pos;

    public VuforiaLocalizer(String pos) {
        this.pos = pos;
    }

    @Override
    public Hardware[] getRequiredHardware() {
        if (pos.equals("right")) {
            return new Hardware[]{Hardware.RIGHT_CAMERA_REF, Hardware.RIGHT_CAMERA_ID};
        }
        if (pos.equals("left")) {
            return new Hardware[]{Hardware.LEFT_CAMERA_REF, Hardware.LEFT_CAMERA_ID};
        }
        return new Hardware[]{};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {

        if (pos.equals("right")) {
            this.webcamName = (WebcamName) hardwareManager.getHardware(Hardware.RIGHT_CAMERA_REF);
            this.cameraMonitorViewId = (int) hardwareManager.getHardware(Hardware.RIGHT_CAMERA_ID);
        }
        if (pos.equals("left")) {
            this.webcamName = (WebcamName) hardwareManager.getHardware(Hardware.LEFT_CAMERA_REF);
            this.cameraMonitorViewId = (int) hardwareManager.getHardware(Hardware.LEFT_CAMERA_ID);
        }
    }

    /**
     * Used to initialize values in the State object for each input
     *
     * @param state The State object that the values are initialized in
     */
    @Override
    public void init(State state) {
        state.setValue(StateKeys.LEFT_CAM_ROBOT_X, 0);
        state.setValue(StateKeys.LEFT_CAM_ROBOT_Y, 0);
        state.setValue(StateKeys.LEFT_CAM_ROBOT_HEADING, 0);
        state.setValue(StateKeys.RIGHT_CAM_ROBOT_X, 0);
        state.setValue(StateKeys.RIGHT_CAM_ROBOT_Y, 0);
        state.setValue(StateKeys.RIGHT_CAM_ROBOT_HEADING, 0);
        state.setValue(StateKeys.IS_LEFT_CAMERA_DETECTING, 0);
        state.setValue(StateKeys.IS_RIGHT_CAMERA_DETECTING, 0);

        org.firstinspires.ftc.robotcore.external.navigation.VuforiaLocalizer.Parameters parameters = new org.firstinspires.ftc.robotcore.external.navigation.VuforiaLocalizer.Parameters(cameraMonitorViewId);
        // VuforiaLocalizer.Parameters parameters = new VuforiaLocalizer.Parameters();

        parameters.vuforiaLicenseKey = VUFORIA_KEY;

        // We also indicate which camera we wish to use.
        parameters.cameraName = webcamName;

        // Turn off Extended tracking.  Set this true if you want Vuforia to track beyond the target.
        parameters.useExtendedTracking = false;

        //  Instantiate the Vuforia engine
        org.firstinspires.ftc.robotcore.external.navigation.VuforiaLocalizer vuforia = ClassFactory.getInstance().createVuforia(parameters);

        // Load the data sets for the trackable objects. These particular data
        // sets are stored in the 'assets' part of our application.
        targets = vuforia.loadTrackablesFromAsset("PowerPlay");

        // For convenience, gather together all the trackable objects in one easily-iterable collection */
        this.allTrackables = new ArrayList<>();
        allTrackables.addAll(targets);


        // Name and locate each trackable object
        identifyTarget(0, "Red Audience Wall", -halfField, -oneAndHalfTile, mmTargetHeight, 90, 0, 90);
        identifyTarget(1, "Red Rear Wall", halfField, -oneAndHalfTile, mmTargetHeight, 90, 0, -90);
        identifyTarget(2, "Blue Audience Wall", -halfField, oneAndHalfTile, mmTargetHeight, 90, 0, 90);
        identifyTarget(3, "Blue Rear Wall", halfField, oneAndHalfTile, mmTargetHeight, 90, 0, -90);

        final float CAMERA_FORWARD_DISPLACEMENT = 0 * mmPerInch;   // (2) eg: Enter the forward distance from the center of the robot to the camera lens
        final float CAMERA_VERTICAL_DISPLACEMENT = 0 * mmPerInch;   //(12.5) eg: Camera is 6 Inches above ground
        final float CAMERA_LEFT_DISPLACEMENT = 0 * mmPerInch;   // (8f)eg: Enter the left distance from the center of the robot to the camera lens

        OpenGLMatrix cameraLocationOnRobot = OpenGLMatrix
                .translation(CAMERA_FORWARD_DISPLACEMENT, CAMERA_LEFT_DISPLACEMENT, CAMERA_VERTICAL_DISPLACEMENT)
                .multiplied(Orientation.getRotationMatrix(EXTRINSIC, XZY, DEGREES, 90, 90, 0));

        for (VuforiaTrackable trackable : allTrackables) {
            ((VuforiaTrackableDefaultListener) trackable.getListener()).setCameraLocationOnRobot(parameters.cameraName, cameraLocationOnRobot);
        }
    }

    /**
     * Used to update the state object with new values
     *
     * @param state current state of the robot
     */
    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        final double deltaX = 7 / 2.54;
        final double deltaY = 20 / 2.54;

        targets.activate();
        // check all the trackable targets to see which one (if any) is visible.
        boolean targetVisible = false;
        for (VuforiaTrackable trackable : allTrackables) {
            if (((VuforiaTrackableDefaultListener) trackable.getListener()).isVisible()) {
                targetVisible = true;

                // getUpdatedRobotLocation() will return null if no new information is available since
                // the last time that call was made, or if the trackable is not currently visible.
                OpenGLMatrix robotLocationTransform = ((VuforiaTrackableDefaultListener) trackable.getListener()).getUpdatedRobotLocation();
                if (robotLocationTransform != null) {
                    lastLocation = robotLocationTransform;
                }
                break;
            }
        }
        // Provide feedback as to where the robot is located (if we know).
        if (targetVisible) {
            double xC;
            double yC;

            if (pos.equals("right")) {
                state.setValue(StateKeys.IS_RIGHT_CAMERA_DETECTING, 1);

                VectorF translation = lastLocation.getTranslation();
                double x = translation.get(0) / mmPerInch;
                double y = translation.get(1) / mmPerInch;

                double theta = state.getValue(StateKeys.ROBOT_HEADING);

                if (!Double.isNaN(state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE))) {
                    theta = state.getValue(StateKeys.ROBOT_HEADING) + (state.getValue(StateKeys.RIGHT_SWIVEL_ANGLE) * Math.PI / 180);
                }


                double xPrime = deltaX * Math.cos(theta) - deltaY * Math.sin(theta);
                double yPrime = deltaX * Math.sin(theta) + deltaY * Math.cos(theta);

                xC = x + xPrime;
                yC = y + yPrime;

                state.setValue(StateKeys.RIGHT_CAM_ROBOT_X, xC * 2.54);
                state.setValue(StateKeys.RIGHT_CAM_ROBOT_Y, yC * 2.54);

                Orientation rotation = Orientation.getOrientation(lastLocation, EXTRINSIC, XYZ, DEGREES);
                state.setValue(StateKeys.RIGHT_CAM_ROBOT_HEADING, Math.toRadians(rotation.thirdAngle));
            }

            if (pos.equals("left")) {
                state.setValue(StateKeys.IS_LEFT_CAMERA_DETECTING, 1);

                VectorF translation = lastLocation.getTranslation();
                double x = translation.get(0) / mmPerInch;
                double y = translation.get(1) / mmPerInch;

                double theta = state.getValue(StateKeys.ROBOT_HEADING);

                if (!Double.isNaN(state.getValue(StateKeys.LEFT_SWIVEL_ANGLE))) {
                    theta = state.getValue(StateKeys.ROBOT_HEADING) - (state.getValue(StateKeys.LEFT_SWIVEL_ANGLE) * Math.PI / 180);
                }

                double xPrime = deltaX * Math.cos(theta) - (-1 * deltaY) * Math.sin(theta);
                double yPrime = deltaX * Math.sin(theta) + (-1 * deltaY) * Math.cos(theta);

                xC = x + xPrime;
                yC = y + yPrime;

                state.setValue(StateKeys.LEFT_CAM_ROBOT_X, xC * 2.54);
                state.setValue(StateKeys.LEFT_CAM_ROBOT_Y, yC * 2.54);

                Orientation rotation = Orientation.getOrientation(lastLocation, EXTRINSIC, XYZ, DEGREES);
                state.setValue(StateKeys.LEFT_CAM_ROBOT_HEADING, Math.toRadians(rotation.thirdAngle));
            }
            // express position (translation) of robot in inches.

            // express the rotation of the robot in degrees.

        } else {
            if (pos.equals("left")) {
                state.setValue(StateKeys.IS_LEFT_CAMERA_DETECTING, 0);
            }
            if (pos.equals("right")) {
                state.setValue(StateKeys.IS_RIGHT_CAMERA_DETECTING, 0);
            }
        }
    }


    /***
     * Identify a target by naming it, and setting its position and orientation on the field
     * @param targetIndex
     * @param targetName
     * @param dx, dy, dz  Target offsets in x,y,z axes
     * @param rx, ry, rz  Target rotations in x,y,z axes
     */
    void identifyTarget(int targetIndex, String targetName, float dx, float dy, float dz, float rx, float ry, float rz) {
        VuforiaTrackable aTarget = targets.get(targetIndex);
        aTarget.setName(targetName);
        aTarget.setLocation(OpenGLMatrix.translation(dx, dy, dz)
                .multiplied(Orientation.getRotationMatrix(EXTRINSIC, XYZ, DEGREES, rx, ry, rz)));
    }
}
