package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.exceptions.InvalidMotionProfileCalculationException;
import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.debug.DebugServer;
import team.techtigers.ftc.core.motion.MotionProfile;
import team.techtigers.ftc.core.motion.MotionProfileBuilder;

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

    public void init(double maxVelocity, double maxAcceleration) throws InvalidMotionProfileCalculationException {
        this.xProfile = MotionProfileBuilder.build(this.xChange, this.time, maxVelocity, maxAcceleration);
        this.yProfile = MotionProfileBuilder.build(this.yChange, this.time, maxVelocity, maxAcceleration);
    }


    @Override
    public void runOpMode() {
        HardwareManager.reset();
        State.reset();

        HardwareManager hwManager = HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2, "default");
        hwManager.resetEncoders();
        State state = State.getInstance();
        DebugServer server = new DebugServer(state);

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
            state.setValue(StateKeys.DRIVE_POWER_X, this.xProfile.getMotionState(currentTime - initialTime).velocity);
            state.setValue(StateKeys.DRIVE_POWER_Y, this.yProfile.getMotionState(currentTime - initialTime).velocity);
        }
    }
}
