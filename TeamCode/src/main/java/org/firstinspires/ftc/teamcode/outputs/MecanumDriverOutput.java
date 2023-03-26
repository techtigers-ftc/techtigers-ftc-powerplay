package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.outputs.IOutput;

/**
 * The output controlling the Mecanum drive on the robot
 */
public class MecanumDriverOutput implements IOutput<DriveInstructions>, IUseHardware {
    private DcMotor leftFront;
    private DcMotor leftBack;
    private DcMotor rightFront;
    private DcMotor rightBack;
    private static final double LEFT_ADJUSTMENT = 0.955;
    private static final double FRONT_ADJUSTMENT = 0.95;
    private static final double WHEEL_BASE = 29;
    private static final double TRACK_WIDTH = 30;
    private static final double ANGULAR_VELOCITY_CONST = 0.05 * (WHEEL_BASE + TRACK_WIDTH) / 2;

    /**
     * Compute the drive without turn
     *
     * @param xPower    This is the x-power given from the gamepad
     * @param yPower    This is the y-power given from the gamepad
     * @param turnPower The turn power given to the output
     * @return Return a list of doubles representing the individual powers for the motors
     */
    private double[] computeDrive(double xPower, double yPower, double turnPower) {

        double[] powers = new double[]{
                xPower + yPower + ANGULAR_VELOCITY_CONST * turnPower,
                xPower - yPower - ANGULAR_VELOCITY_CONST * turnPower,
                xPower + yPower - ANGULAR_VELOCITY_CONST * turnPower,
                xPower - yPower + ANGULAR_VELOCITY_CONST * turnPower
        };

        double absMax = 1;
        for (double power : powers) {
            if (Math.abs(power) > absMax) {
                absMax = Math.abs(power);
            }
        }

        for (int index = 0; index < powers.length; index++) {
            powers[index] /= absMax;
        }

        return powers;
    }

    /**
     * Drives the robot given some instruction
     *
     * @param instructions this is the instruction
     */
    public void update(DriveInstructions instructions) {
        double xPower = instructions.getDrivePowerX();
        double yPower = instructions.getDrivePowerY();
        double turnPower = instructions.getTurnPower();
        double[] motorPowers = this.computeDrive(xPower, yPower, turnPower);

        double[] motorFactors = new double[]{
                0.976*FRONT_ADJUSTMENT,
                0.935*LEFT_ADJUSTMENT*FRONT_ADJUSTMENT,
                0.913*LEFT_ADJUSTMENT,
                1
        };
        this.rightFront.setPower(motorPowers[0] * motorFactors[0]);
        this.leftFront.setPower(motorPowers[1] * motorFactors[1]);
        this.leftBack.setPower(motorPowers[2] * motorFactors[2]);
        this.rightBack.setPower(motorPowers[3] * motorFactors[3]);
    }

    @Override
    public Hardware[] getRequiredHardware() {
        return new Hardware[]{
                Hardware.LEFT_BACK,
                Hardware.LEFT_FRONT,
                Hardware.RIGHT_BACK,
                Hardware.RIGHT_FRONT
        };
    }

    @Override
    public void setHardware(IHardwareManager hardwareManager) {
        leftFront = (DcMotor) hardwareManager.getHardware(Hardware.LEFT_FRONT);
        leftBack = (DcMotor) hardwareManager.getHardware(Hardware.LEFT_BACK);
        rightFront = (DcMotor) hardwareManager.getHardware(Hardware.RIGHT_FRONT);
        rightBack = (DcMotor) hardwareManager.getHardware(Hardware.RIGHT_BACK);
    }
}
