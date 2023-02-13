package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.Junction;
import org.firstinspires.ftc.teamcode.inversekinematics.Quadrant;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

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
    private final int multiplier;

    private final Quadrant Q1 = new Quadrant(Junction.V1, Junction.X3, new Junction[] {
           Junction.Z2, Junction.Y1, Junction.Y2, Junction.Y3, Junction.X2
    });
    private final Quadrant Q2 = new Quadrant(Junction.V1, Junction.X3, new Junction[] {
           Junction.X2, Junction.W1, Junction.W2, Junction.W3, Junction.V2
    });
    private final Quadrant Q3 = new Quadrant(Junction.V1, Junction.X3, new Junction[] {
           Junction.Z4, Junction.Y3, Junction.Y4, Junction.Y5, Junction.X4
    });
    private final Quadrant Q4 = new Quadrant(Junction.V1, Junction.X3, new Junction[] {
           Junction.X4, Junction.W3, Junction.W4, Junction.W5, Junction.V4
    });
    private final Quadrant[] quadrants = new Quadrant[] {Q1, Q2, Q3, Q4};

    /**
     * Initialize driver input using HardwareManager
     */
    public ManipulatorGamepadInput(String config){
        this.armSlidePos = 0;
        this.time = new ElapsedTime();

        this.multiplier = config.equals("red")? 1: -1;

        armX = 0;
        armZ = 0;
    }

    /**
     * Will return the current quadrant the robot is in. Null if not in a quadrant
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

        if (adjRobotX < 0 || adjRobotX > adjRightBoundX || adjRobotY < 0 || adjRobotY > adjTopBoundY ) {
            // TODO: Implement Light Warning here
            return null;
        }

        double quadrantXLength = (adjRightBoundX - leftBoundX)/2;
        double quadrantYLength = (adjTopBoundY - bottomBoundY)/2;

        int quotientX = (int) (adjRobotX/quadrantXLength);
        int quotientY = (int) (adjRobotY/quadrantYLength);

        int quadrantIndex = (2 * quotientX) + quotientY;

        return quadrants[quadrantIndex];
    }

    /**
     * Sets the IK values given a quadrant and a pole
     * @param quadrant The quadrant the pole is in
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

        state.setValue(StateKeys.START_IK_PROFILE, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
//        Quadrant quadrant = getQuadrant(state);
//
//        if (quadrant != null) {
//            if (gamepad.dpad_up && gamepad.dpad_down && gamepad.dpad_left && gamepad.dpad_right) {
//                int poleIndex = 2;
//                setIKValues(quadrant, poleIndex);
//            } else if (gamepad.dpad_right) {
//                int poleIndex = (1 * multiplier) + 2;
//                setIKValues(quadrant, poleIndex);
//            } else if (gamepad.dpad_left) {
//                int poleIndex = (-1 * multiplier) + 2;
//                setIKValues(quadrant, poleIndex);
//            } else if (gamepad.dpad_down) {
//                int poleIndex = (-2 * multiplier) + 2;
//                setIKValues(quadrant, poleIndex);
//            } else if (gamepad.dpad_up) {
//                int poleIndex = (2 * multiplier) + 2;
//                setIKValues(quadrant, poleIndex);
//            }
//        }
//
//        armX += gamepad.left_stick_y;
//        armY += gamepad.right_stick_x;
//        armZ += (-gamepad.left_trigger + gamepad.right_trigger) * 10;
//        setStateValues(state);

       if (time.seconds() > 0.3) {
           armX += (gamepad.dpad_left ? -5 : 0) + (gamepad.dpad_right ? 5 : 0);
           armX = Math.max(Math.min(armX, 51), 0);

           armY += (gamepad.dpad_down ? -5 : 0) + (gamepad.dpad_up ? 5 : 0);
           armY = Math.max(Math.min(armY, 51), -51);

           armZ += (gamepad.left_bumper ? -5 : 0) + (gamepad.right_bumper ? 5 : 0);
           armZ = Math.max(Math.min(armZ, 75), 0);

           time.reset();
       }

       if (gamepad.start) {
           state.setValue(StateKeys.ARM_CLAW, 1);
       } else if (gamepad.back) {
           state.setValue(StateKeys.ARM_CLAW, 0);
       }

       if (gamepad.x) {
           armX = 30;
           armY = -35;
           armZ = 0;
       } else if (gamepad.y) {
           armX = 0;
           armY = 40;
           armZ = 75;
       }

        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, (-gamepad.left_trigger + gamepad.right_trigger)*40);

        if (gamepad.a) {
           state.setValue(StateKeys.START_IK_PROFILE, 1);
       } else {
           state.setValue(StateKeys.START_IK_PROFILE, 0);
       }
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
