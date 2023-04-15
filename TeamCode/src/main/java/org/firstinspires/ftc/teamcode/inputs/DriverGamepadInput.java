package org.firstinspires.ftc.teamcode.inputs;

import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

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

        state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 0);
        state.setValue(StateKeys.INTAKE_GOTO_POS, 0);

        state.setValue(StateKeys.HORIZONTAL_SAFE_TOGGLE, 0);

        time.reset();
    }

    @Override
    public void update(State state) throws StatePropertyNotFoundException {
        intakeSlidePos = (-gamepad.left_trigger + gamepad.right_trigger) * 30;

        state.setValue(StateKeys.INTAKE_SLIDE_POSITION, intakeSlidePos);

        double intakePos = 0;
        if (time.seconds() > 0.3) {
            if (gamepad.dpad_left) {
                intakePos = -0.05;
                time.reset();
            } else if (gamepad.dpad_right) {
                intakePos = 0.05;
                time.reset();
            }
        }
        state.setValue(StateKeys.INTAKE_SERVO_POS, intakePos);

        if (gamepad.left_bumper) {
            // Grab
            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 1);
        } else if (gamepad.right_bumper) {
            // Transfer
            state.setValue(StateKeys.INTAKE_GOTO_POS, 2);
        } else if (gamepad.dpad_down || gamepad.left_stick_button) {
            // Tuck
            state.setValue(StateKeys.INTAKE_GOTO_POS, 1);
        }
//        else if (gamepad.dpad_right) {
//            // Standby
//            state.setValue(StateKeys.INTAKE_GOTO_POS, 3);
//        }
        else if (gamepad.dpad_up) {
            state.setValue(StateKeys.INTAKE_GOTO_POS, 5);
        } else {
            state.setValue(StateKeys.INTAKE_GOTO_RECEIVE, 0);
            state.setValue(StateKeys.INTAKE_GOTO_POS, 0);
        }

        if (gamepad.a) {
            if (time.seconds() > 0.3) {
                if (state.getValue(StateKeys.INTAKE_CLAW) == 1) {
                    state.setValue(StateKeys.INTAKE_CLAW, 0);
                } else {
                    state.setValue(StateKeys.INTAKE_CLAW, 1);
                }
                time.reset();
            }
//            if
//            state.setValue(StateKeys.INTAKE_CLAW, 1);
        }
//        else if (gamepad.b) {
//            state.setValue(StateKeys.INTAKE_CLAW, 0);
//        }

        if (time.seconds() > 0.5) {
            if (gamepad.guide && state.getValue(StateKeys.HORIZONTAL_SAFE_TOGGLE) == 0) {
                time.reset();
                state.setValue(StateKeys.HORIZONTAL_SAFE_TOGGLE, 1);
            } else if (gamepad.guide && state.getValue(StateKeys.HORIZONTAL_SAFE_TOGGLE) == 1) {
                time.reset();
                HardwareManager.getInstance().resetHorizontalEncoders();
                state.setValue(StateKeys.HORIZONTAL_SAFE_TOGGLE, 0);
            }
        }

        if (gamepad.x && time.seconds() > 0.5) {
            gearIndex = Math.floorMod(gearIndex + 1, GEARS.length);
            time.reset();
        }

            // Regular Drive (Left Stick)
        state.setValue(StateKeys.DRIVE_POWER_X, gamepad.left_stick_y * GEARS[gearIndex]);
        state.setValue(StateKeys.DRIVE_POWER_Y, gamepad.left_stick_x * GEARS[gearIndex]);

//             D-Pad Drive
//        state.setValue(StateKeys.DRIVE_POWER_X, (gamepad.dpad_up ? -1 * GEARS[gearIndex] : 0.0) +
//                (gamepad.dpad_down ? 1 * GEARS[gearIndex]: 0.0));
//        state.setValue(StateKeys.DRIVE_POWER_Y, (gamepad.dpad_right ? 1 * GEARS[gearIndex]: 0.0) +
//                (gamepad.dpad_left ? -1 * GEARS[gearIndex]: 0.0));

        if (gearIndex == 0) {
            state.setValue(StateKeys.TURN_POWER, 0.5 * gamepad.right_stick_x * GEARS[gearIndex]);
        } else {
            state.setValue(StateKeys.TURN_POWER, 0.5 * gamepad.right_stick_x * GEARS[gearIndex]);
        }

        if (gamepad.back || gamepad.right_stick_button) {
            state.setValue(StateKeys.DRIVER_CANCEL, 1);
        } else {
            state.setValue(StateKeys.DRIVER_CANCEL, 0);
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
    }
}
