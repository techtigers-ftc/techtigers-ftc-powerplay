package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.firstinspires.ftc.teamcode.utils.MotionProfile;
import org.firstinspires.ftc.teamcode.utils.MotionProfileBuilder;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;

public class PointToPointDriveOpMode extends LinearOpMode {
    double yChange;
    double xChange;
    double time;
    MotionProfile xProfile;
    MotionProfile yProfile;

    PointToPointDriveOpMode (double yChange, double xChange, double time) {
        this.yChange = yChange;
        this.xChange = xChange;
        this.time = time;
    }

    public void init(double maxVelocity, double maxAcceleration, double jerk) {
        this.xProfile = new MotionProfileBuilder(this.xChange, this.time, maxVelocity, maxAcceleration, jerk).build();
        this.yProfile = new MotionProfileBuilder(this.yChange, this.time, maxVelocity, maxAcceleration, jerk).build();
    }


    @Override
    public void runOpMode() {
        HardwareManager.reset();
        State.reset();

        HardwareManager hwManager = HardwareManager.getInstance(hardwareMap, telemetry, gamepad1, gamepad2);
        hwManager.resetEncoders();
        DebugServer server = new DebugServer();

        State state = State.getInstance();
        double initialTime = 0;
        try {
            initialTime = state.getValue(StateKeys.TIME);
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }
        double currentTime = initialTime;

        while (opModeIsActive()) {
            try {
                currentTime = state.getValue(StateKeys.TIME);
            } catch (StatePropertyNotFoundException e) {
                e.printStackTrace();
            }
            state.setValue(StateKeys.DRIVE_POWER_X, this.xProfile.getMotionState(currentTime - initialTime).VELOCITY);
            state.setValue(StateKeys.DRIVE_POWER_Y, this.yProfile.getMotionState(currentTime - initialTime).VELOCITY);
        }
    }
}
