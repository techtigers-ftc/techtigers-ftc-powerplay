package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;

/**
 * Input for driver controller
 */
public class DriverGamepadInput implements IInput {
    private Gamepad gamepad;
    private DistanceSensor distanceSensor;
    private double intakeSlidePos;
    private int gearIndex;
    private boolean isWaiting;

    private final ElapsedTime time;
    private final double[] GEARS = new double[]{1, 0.5};
    private static final double CONE_DISTANCE = 10;

    /**
     * Initialize driver input using HardwareManager
     */
    public DriverGamepadInput() {
        this.intakeSlidePos = 0;
        this.gearIndex = 0;
        this.time = new ElapsedTime();
        this.isWaiting = false;
    }

    @Override
    public void init(State state) {
        state.setValue(StateKeys.DRIVE_POWER_X, 0);
        state.setValue(StateKeys.DRIVE_POWER_Y, 0);
        state.setValue(StateKeys.TURN_POWER, 0);

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, 0);
        state.setValue(StateKeys.INTAKE_SERVO_POS, 0);
        state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 0);
        state.setValue(StateKeys.INTAKE_GOTO_POS, 0);
        state.setValue(StateKeys.INTAKE_CLAW, 0.3);
        state.setValue(StateKeys.INTAKE_CLAW_DISTANCE, 0);

        state.setValue(StateKeys.START_P2P_DRIVE, 0);
        state.setValue(StateKeys.DRIVER_CANCEL, 0);

        time.reset();
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        intakeSlidePos = (-gamepad.left_trigger + gamepad.right_trigger) * 10;

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, intakeSlidePos);

        double intakePos = 0;
        if (time.seconds() > 0.3) {
            if (gamepad.left_bumper) {
                intakePos = -0.05;
                time.reset();
            } else if (gamepad.right_bumper) {
                intakePos = 0.05;
                time.reset();
            }
        }
        state.setValue(StateKeys.INTAKE_SERVO_POS, intakePos);

//        if (gamepad.dpad_up && !isWaiting) {
//            state.setValue(StateKeys.INTAKE_GOTO_POS, 4);
//            isWaiting = true;
//        } else if (gamepad.dpad_up && isWaiting) {
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 1);
//            isWaiting = false;
//        } else if (gamepad.x) {
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 2);
//        } else if (gamepad.right_stick_button) {
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 3);
//        } else if (gamepad.y) {
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 4);
//        } else if (gamepad.guide) {
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 5);
//        } else if (gamepad.back) {
//            state.setValue(StateKeys.INTAKE_GOTO_POS, 2);
//        } else {
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 0);
//            state.setValue(StateKeys.INTAKE_GOTO_POS, 0);
//        }

        if (gamepad.a) {
            state.setValue(StateKeys.INTAKE_CLAW, 1);
        } else if (gamepad.b) {
            state.setValue(StateKeys.INTAKE_CLAW, 0);
        }

//        if (gamepad.dpad_down) {
//            state.setValue(StateKeys.INTAKE_GOTO_POS, 2);
//        } else if (gamepad.dpad_up) {
//            if (isWaiting) {
//                state.setValue(StateKeys.INTAKE_GOTO_POS, 4);
//            } else {
//                state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 1);
//            }
//        } else {
//            state.setValue(StateKeys.INTAKE_GOTO_POS, 0);
//            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 0);
//        }

//        if (distanceSensor.getDistance(DistanceUnit.CM) < CONE_DISTANCE) {
//            state.setValue(StateKeys.INTAKE_CLAW_DISTANCE, 1);
//        } else {
//            state.setValue(StateKeys.INTAKE_CLAW_DISTANCE, 0);
//        }

        if (gamepad.x && time.seconds() > 0.5) {
            gearIndex = Math.floorMod(gearIndex + 1, GEARS.length);
            time.reset();
        }

            // Regular Drive (Left Stick)
//        state.setValue(StateKeys.DRIVE_POWER_X, gamepad.left_stick_y * GEARS[gearIndex]);
//        state.setValue(StateKeys.DRIVE_POWER_Y, gamepad.left_stick_x * GEARS[gearIndex]);

            // D-Pad Drive
        state.setValue(StateKeys.DRIVE_POWER_X, (gamepad.dpad_up ? -0.5 : 0.0) + (gamepad.dpad_down ? 0.5 : 0.0));
        state.setValue(StateKeys.DRIVE_POWER_Y, (gamepad.dpad_right ? 1 : 0.0) + (gamepad.dpad_left ? -1 : 0.0));

        if (gearIndex == 0) {
            state.setValue(StateKeys.TURN_POWER, 0.5 * gamepad.right_stick_x * GEARS[gearIndex]);
        } else {
            state.setValue(StateKeys.TURN_POWER, 0.5 * gamepad.right_stick_x * GEARS[gearIndex]);
        }
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.GAMEPAD_1,
//                Hardware.DISTANCE_SENSOR,
        };
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        gamepad = (Gamepad) hardwareManager.getHardware(Hardware.GAMEPAD_1);
        distanceSensor = (DistanceSensor) hardwareManager.getHardware(Hardware.DISTANCE_SENSOR);
    }
}
