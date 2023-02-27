package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.Junction;
import org.firstinspires.ftc.teamcode.inversekinematics.Quadrant;
import org.opencv.core.Mat;
import org.tinylog.Logger;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.motion.inversekinematics.InverseKinematicsPositionCalculator;

/**
 * Input for manipulator controller
 */
public class ManipulatorGamepadInput implements IInput {
    private Gamepad gamepad;
    private final ElapsedTime time;
    private StateKeys[] currentConfig;
    private final double armSlidePos;
    private double armX;
    private double armY;
    private double armZ;
    private double armDegrees;
    private double armExtension;
    private double clawPos;
    private int multiplier;
    private int selectedHeight;
    private final double[] poleHeights = new double[]{40, 55, 88};

    private final Quadrant Q1 = new Quadrant(Junction.V1, Junction.X3, new Junction[]{
            Junction.Z2, Junction.Y1, Junction.Y2, Junction.Y3, Junction.X2
    });
    private final Quadrant Q2 = new Quadrant(Junction.V1, Junction.X3, new Junction[]{
            Junction.X2, Junction.W1, Junction.W2, Junction.W3, Junction.V2
    });
    private final Quadrant Q3 = new Quadrant(Junction.V1, Junction.X3, new Junction[]{
            Junction.Z4, Junction.Y3, Junction.Y4, Junction.Y5, Junction.X4
    });
    private final Quadrant Q4 = new Quadrant(Junction.V1, Junction.X3, new Junction[]{
            Junction.X4, Junction.W3, Junction.W4, Junction.W5, Junction.V4
    });
    private final Quadrant[] quadrants = new Quadrant[]{Q1, Q2, Q3, Q4};

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(String config) {
        this.armSlidePos = 0;
        this.time = new ElapsedTime();

        this.multiplier = config.equals("right") ? 1 : -1;

        armX = 0;
        armY = 0;
        armZ = 0;
        armDegrees = 0;
        armExtension = 0;
        selectedHeight = 2;
        clawPos = 0;
    }

    /**
     * Will return the current quadrant the robot is in. Null if not in a quadrant
     *
     * @param state The state of the robot
     * @return The current quadrant
     * @throws StatePropertyNotFoundException When a state property isn't found
     */
    private Quadrant getQuadrant(State state) throws StatePropertyNotFoundException {
        double leftBoundX = Q1.bottomLeft.x;
        double bottomBoundY = Q1.bottomLeft.y;
        double rightBoundX = Q4.bottomLeft.x;
        double topBoundY = Q4.bottomLeft.y;

        double robotX = state.getValue(StateKeys.ROBOT_X);
        double robotY = state.getValue(StateKeys.ROBOT_Y);

        double adjRobotX = robotX - leftBoundX;
        double adjRobotY = robotY - bottomBoundY;
        double adjRightBoundX = rightBoundX - leftBoundX;
        double adjTopBoundY = topBoundY - bottomBoundY;

        if (adjRobotX < 0 || adjRobotX > adjRightBoundX || adjRobotY < 0 || adjRobotY > adjTopBoundY) {
            // TODO: Implement Light Warning here
            return null;
        }

        double quadrantXLength = (adjRightBoundX - leftBoundX) / 2;
        double quadrantYLength = (adjTopBoundY - bottomBoundY) / 2;

        int quotientX = (int) (adjRobotX / quadrantXLength);
        int quotientY = (int) (adjRobotY / quadrantYLength);

        int quadrantIndex = (2 * quotientX) + quotientY;

        return quadrants[quadrantIndex];
    }

    /**
     * Sets the IK values given a quadrant and a pole
     *
     * @param quadrant  The quadrant the pole is in
     * @param poleIndex The index of the required pole
     */
    private void setIKValues(Quadrant quadrant, int poleIndex) {
        Junction targetedPole = quadrant.junctions[poleIndex];
        armX = targetedPole.x;
        armY = targetedPole.y;
        armZ = targetedPole.armHeight.height;
    }

    /**
     * Will set IK values in state
     *
     * @param state The state of the robot
     */
    private void setStateValues(State state) {
        state.setValue(StateKeys.ARM_POS_X, armX);
        state.setValue(StateKeys.ARM_POS_Y, armY);
        state.setValue(StateKeys.ARM_POS_Z, armZ);
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_ROTATION_POS, 0.5);
        state.setValue(StateKeys.ARM_BASE_POS, 0);
        state.setValue(StateKeys.ARM_JOINT_POS, 0);
        state.setValue(StateKeys.ARM_CLAW, 0);
        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, 0);

        state.setValue(StateKeys.ARM_POS_X, 0);
        state.setValue(StateKeys.ARM_POS_Y, 0);
        state.setValue(StateKeys.ARM_POS_Z, 0);

        state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 0);
        state.setValue(StateKeys.START_IK_PROFILE, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        if (gamepad.y) {
            selectedHeight = 2;
        } else if (gamepad.x) {
            selectedHeight = 1;
        } else if (gamepad.a) {
            selectedHeight = 0;
        }

        if (time.seconds() > 0.3) {
            if (gamepad.b) {
                clawPos = clawPos == 0? 1: 0;
                time.reset();
                state.setValue(StateKeys.ARM_CLAW, clawPos);
            }

            if (gamepad.left_stick_x != 0 || gamepad.left_stick_y != 0 || gamepad.left_trigger > 0 || gamepad.right_trigger > 0) {

                armExtension += gamepad.left_stick_y;
                armExtension = Math.min(Math.max(armExtension, 0), 56.23);
                armDegrees -= gamepad.left_stick_x * 2;
                armDegrees = Math.min(Math.max(armDegrees, -90), 90);

                armX = (armExtension+10) * Math.cos(Math.toRadians(armDegrees));
                armY = (armExtension+10) * Math.sin(Math.toRadians(armDegrees));

                armZ += (-gamepad.left_trigger + gamepad.right_trigger) * 2;
                armZ = Math.min(90, Math.max(-10, armZ));

                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 1);
            } else if (gamepad.dpad_right) {
                armX = 0;
                armY = -25;
                armZ = poleHeights[selectedHeight];
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - 10;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                time.reset();
            } else if (gamepad.dpad_left) {
                armX = 0;
                armY = 25;
                armZ = poleHeights[selectedHeight];
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - 10;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                time.reset();
            } else if (gamepad.dpad_up) {
                armX = 40;
                armY = 0;
                armZ = poleHeights[selectedHeight];
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - 10;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 3);
                time.reset();
            } else if (gamepad.dpad_down) {
                armX = 34.9;
                armY = 0;
                armZ = -4;
                armDegrees = Math.toDegrees(InverseKinematicsPositionCalculator.calculateRotation(armX, armY, 0));
                armExtension = Math.sqrt(Math.pow(armX, 2) + Math.pow(armY, 2)) - 10;
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 2);
                time.reset();
            } else {
                state.setValue(StateKeys.START_ROBOT_IK_PROFILE, 0);
            }
        }

        Logger.tag("telemetry").debug("Extension: " + armExtension);
        Logger.tag("telemetry").debug("Degrees: " + armDegrees);
        Logger.tag("telemetry").debug("Height: " + selectedHeight);
        setStateValues(state);
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{Hardware.GAMEPAD2};
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD2);
    }
}
