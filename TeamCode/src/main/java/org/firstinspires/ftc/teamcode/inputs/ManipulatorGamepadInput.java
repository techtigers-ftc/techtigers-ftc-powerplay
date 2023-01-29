package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.inversekinematics.Junction;
import org.firstinspires.ftc.teamcode.inversekinematics.Quadrant;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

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
    private double armSlidePos;
    private double armX;
    private double armZ;
    private int multiplier;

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

    @Override
    public void init(State state) {
        state.setValue(StateKeys.ARM_ROTATION_POS, 0.5);
        state.setValue(StateKeys.ARM_BASE_POS, 0);
        state.setValue(StateKeys.ARM_JOINT_POS, 0);
        state.setValue(StateKeys.ARM_CLAW, 0);

        state.setValue(StateKeys.IK_X, 0);
        state.setValue(StateKeys.IK_HEIGHT, 0);
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {

        if (gamepad.dpad_up) {
            Quadrant quadrant = getQuadrant(state);
            int poleIndex = (2 * multiplier) + 2;
            Junction targetedPole = quadrant.junctions[poleIndex];
        }



        state.setValue(StateKeys.ARM_SLIDE_POSITION_CHANGE, (-gamepad.left_trigger+gamepad.right_trigger)*10);

        if (time.seconds() > 0.3) {
            armX += (gamepad.dpad_left? -5: 0) + (gamepad.dpad_right? 5: 0);
            armZ += (gamepad.dpad_down? -5: 0) + (gamepad.dpad_up? 5: 0);

            state.setValue(StateKeys.IK_X, armX);
            state.setValue(StateKeys.IK_HEIGHT, armZ);

            time.reset();
        }

        // This is an IK test
//        if (gamepad.a) {
//            state.setValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH, 1);
//        } else {
//            state.setValue(StateKeys.ARM_GOTO_TOP_RIGHT_HIGH, 0);
//        }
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
