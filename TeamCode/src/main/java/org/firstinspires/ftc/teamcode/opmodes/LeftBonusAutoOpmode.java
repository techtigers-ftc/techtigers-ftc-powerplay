package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import org.firstinspires.ftc.teamcode.cv.SleeveDetection;
import org.firstinspires.ftc.teamcode.inputs.DriverGamepadInput;
import org.firstinspires.ftc.teamcode.inputs.ManipulatorGamepadInput;
import org.firstinspires.ftc.teamcode.opmodes.steps.ParkingStep;
import org.firstinspires.ftc.teamcode.outputs.ArmOutput;
import org.firstinspires.ftc.teamcode.outputs.IntakeOutput;
import org.firstinspires.ftc.teamcode.outputs.MecanumDriverOutput;
import org.firstinspires.ftc.teamcode.outputs.SlidesManipulatorOutput;
import org.firstinspires.ftc.teamcode.subprocesses.ArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.AutoArmSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.DriverSubprocessor;
import org.firstinspires.ftc.teamcode.subprocesses.IntakeSubprocessor;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.exceptions.ProfileCalculationException;
import team.techtigers.ftc.core.exceptions.StatePropertyNotFoundException;
import team.techtigers.ftc.core.inputs.CameraInput;
import team.techtigers.ftc.core.inputs.CombinedLocalizer;
import team.techtigers.ftc.core.inputs.DeadwheelLocalizer;
import team.techtigers.ftc.core.inputs.EncoderInput;
import team.techtigers.ftc.core.inputs.IInput;
import team.techtigers.ftc.core.inputs.ImuInput;
import team.techtigers.ftc.core.inputs.InputSet;
import team.techtigers.ftc.core.inputs.TimeInput;
import team.techtigers.ftc.core.motion.inversekinematics.Pose2D;
import team.techtigers.ftc.core.inputs.AutoOpInput;
import team.techtigers.ftc.core.opmodes.BaseOpMode;
import team.techtigers.ftc.core.opmodes.steps.ActionStep;
import team.techtigers.ftc.core.opmodes.steps.IKFieldStep;
import team.techtigers.ftc.core.opmodes.steps.IKRobotStep;
import team.techtigers.ftc.core.opmodes.steps.IStep;
import team.techtigers.ftc.core.opmodes.steps.NoOpStep;
import team.techtigers.ftc.core.opmodes.steps.P2PDriveStep;
import team.techtigers.ftc.core.opmodes.steps.ParallelStep;
import team.techtigers.ftc.core.opmodes.steps.SerialStep;
import team.techtigers.ftc.core.outputs.IOutput;
import team.techtigers.ftc.core.processors.ISubsystem;
import team.techtigers.ftc.core.processors.Subsystem;
import team.techtigers.ftc.core.processors.SubsystemSet;
import team.techtigers.ftc.core.utils.Pid;

@Autonomous(name = "Left Bonus Auto", group = "TEST")
public class LeftBonusAutoOpmode extends BaseOpMode {
    private SerialStep coneDrop() {
        return new SerialStep(new IStep[] {
                new IKFieldStep(126, 88, 37, 0.65), // 0.5
                new IKRobotStep(27, 20, 88, 0.75), // 0.67
                new IKFieldStep(162, -31, 88,0.5), // 0.49
                new NoOpStep(0.5),
                new ActionStep(StateKeys.ARM_CLAW, 1, 0.45),
        });
    }

    private SerialStep coneReceive(double receiveHeight) {
        return new SerialStep(new IStep[] {
                new IKRobotStep(20, 0, 40, 0.6), // 0.55
                new IKFieldStep(126, 78, receiveHeight, 0.65), // 0.57
                new NoOpStep(0.5),
                new IKFieldStep(126, 88, receiveHeight, 0.5), // 0.35
                new ActionStep(StateKeys.ARM_CLAW, 0, 0.35),
        });
    }

    @Override
    protected IHardwareManager createHardwareManager() {
        return HardwareManager.initialize(hardwareMap, telemetry, gamepad1, gamepad2);
    }

    @Override
    protected IInput configInputs() {
        Pid[] LONG_X_PID = new Pid[] {new Pid(0.02, 2.5, 2), new Pid(0, 0, 0), new Pid(-0.2, 0, 0)};
        Pid[] SHORT_Y_PID = new Pid[] {new Pid(0, 0, 0), new Pid(0.1, 0, -3), new Pid(-0.2, 0, 0)};
        IInput  baseInputs = new InputSet(new IInput[]{
                new TimeInput(),
                new DriverGamepadInput(),
                new ManipulatorGamepadInput("blue"),
                new ImuInput(),
                new EncoderInput(StateKeys.DELTA_BACK_DIST),
                new EncoderInput(StateKeys.DELTA_RIGHT_DIST),
                new EncoderInput(StateKeys.DELTA_LEFT_DIST),
//                new CameraInput(sleeveDetection, StateKeys.CONE_POSITION),
                new DeadwheelLocalizer(29.633, 7.3, 0, 0, 0),
                new CombinedLocalizer(0, 0, 0),
        });

        IStep[] steps;
        try {
            steps = new IStep[] {
                    new NoOpStep(0.1),
                    new ParallelStep(new IStep[] {
                            new P2PDriveStep(3, new Pose2D(0, 0, 0), new Pose2D(124, 0, 0), LONG_X_PID),
                            new SerialStep(new IStep[] {
                                    new IKRobotStep(20, 0, 83,1.5), // 0.5
                                    new IKRobotStep(20, 5, 83,0.3), // 0.05
                                    new IKRobotStep(20, 10, 83,0.3), // 0.06
                                    new IKRobotStep(20, 15, 83,0.3), // 0.08
                                    new IKRobotStep(20, 20, 83,0.3), // 0.08
                                    new IKRobotStep(20, 22, 83,0.3), // 0.03
                            })
                    }),
                    new ActionStep(StateKeys.DEADWHEEL_ROBOT_Y, 0,0.01),
                    new IKFieldStep(162, -31, 83,0.4), // 0.3
                    new ActionStep(StateKeys.ARM_CLAW, 1, 0.45),
                    new ParallelStep(new IStep[] {
                            new P2PDriveStep(1, new Pose2D(124, 0, 0), new Pose2D(124, 22, 0), SHORT_Y_PID),
                            new IKRobotStep(20, 0, 30, 1), // 0.5
                    }),
                    new IKFieldStep(126, 78, 14, 0.65), // 0.54
                    new NoOpStep(0.5),
                    new IKFieldStep(126, 88, 14, 0.5), // 0.34
                    new ActionStep(StateKeys.ARM_CLAW, 0, 0.35), // 0.27
//                    coneDrop(),
//                    coneReceive(11),
//                    coneDrop(),
//                    coneReceive(9),
//                    coneDrop(),
//                    coneReceive(7),
//                    coneDrop(),
//                    coneReceive(6),
//                    coneDrop(),
//                    new ParkingStep(StateKeys.CONE_POSITION, "left")
            };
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
        return new SubsystemSet(new ISubsystem[]{
                new Subsystem(new AutoArmSubprocessor(), new IOutput[]{
                        new ArmOutput(),
                        new SlidesManipulatorOutput("vertical")
                }),
                new Subsystem(new IntakeSubprocessor(), new IOutput[]{
                        new IntakeOutput(),
                        new SlidesManipulatorOutput("horizontal")
                }),
                new Subsystem(new DriverSubprocessor(), new IOutput[]{
                        new MecanumDriverOutput(),
                }),
        });
    }

    @Override
    protected void setLogs() throws StatePropertyNotFoundException {
        telemetry.addData("Robot X: ", state.getValue(StateKeys.ROBOT_X));
        telemetry.addData("Robot Y", state.getValue(StateKeys.ROBOT_Y));
        telemetry.addData("Robot Heading: ", state.getValue(StateKeys.ROBOT_HEADING) * 180 / Math.PI);
        telemetry.addData("IK X:", state.getValue(StateKeys.ARM_POS_X));
        telemetry.addData("IK Y:", state.getValue(StateKeys.ARM_POS_Y));
        telemetry.addData("IK Z:", state.getValue(StateKeys.ARM_POS_Z));
        telemetry.addData("SLEeve POS:", state.getValue(StateKeys.CONE_POSITION));
    }
}