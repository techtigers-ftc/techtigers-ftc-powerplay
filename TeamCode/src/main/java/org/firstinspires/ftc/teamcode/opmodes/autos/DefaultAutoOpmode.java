package org.firstinspires.ftc.teamcode.opmodes.autos;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.opmodes.DefaultOpmode;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;

/**
 * Default Auto base for all other auto-ops
 */
@Disabled
public class DefaultAutoOpmode extends DefaultOpmode {
    /**
     * @return A set of steps for the robot to run
     * @throws ProfileCalculationException Happens when a motion profile errors
     */
    protected IStep[] configSteps() throws ProfileCalculationException {
        return new IStep[]{};
    }

    @Override
    protected IInput configInputs() {
        IInput baseInputs = super.configInputs();
        IStep[] steps;
        try {
            steps = configSteps();
        } catch (ProfileCalculationException e) {
            throw new RuntimeException(e.getMessage());
        }

        SleeveDetection sleeveDetection = new SleeveDetection();
        IInput layer2 = new InputSet(new IInput[]{
                new CameraInput(sleeveDetection, StateKeys.CONE_POSITION),
                new AutoOpInput(steps)
        });

        return new InputSet(new IInput[]{baseInputs, layer2});
    }

    @Override
    protected ISubsystem configSubsystems() {
        SubsystemSet subsystems = new SubsystemSet(new ISubsystem[]{
                new Subsystem(new ArmSubprocessor(true), new IOutput[]{
                        new ArmOutput(),
                        new SlidesManipulatorOutput("vertical")
                }),
                new Subsystem(new IntakeSubprocessor(true), new IOutput[]{
                        new IntakeOutput(),
                        new SlidesManipulatorOutput("horizontal")
                }),
                new Subsystem(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),
        });
        return subsystems;
    }

    @Override
    protected boolean resetHorizontals() {
        return true;
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        super.setLogs();
        telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
        telemetry.addData("Robot Y", state.getValue(StateKeys.ROBOT_Y));
        telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180 / Math.PI);
        telemetry.addData("Left Encoder Ticks", HardwareManager.getInstance().getRightFront().getCurrentPosition());
        telemetry.addData("Right Encoder Ticks", HardwareManager.getInstance().getRightBack().getCurrentPosition());
        telemetry.addData("Back Encoder Ticks", HardwareManager.getInstance().getLeftBack().getCurrentPosition());
        telemetry.addData("Cone POs", state.getValue(StateKeys.CONE_POSITION));
        telemetry.addData("Camera Pos", HardwareManager.getInstance().getCameraServo().getPosition());
    }
}
