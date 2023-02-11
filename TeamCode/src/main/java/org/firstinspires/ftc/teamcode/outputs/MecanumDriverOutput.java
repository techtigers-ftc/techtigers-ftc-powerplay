package org.firstinspires.ftc.teamcode.outputs;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.outputinstructions.DriveInstructions;
import org.firstinspires.ftc.teamcode.utils.HardwareManager;
import org.tinylog.Logger;

import team.techtigers.ftc.core.Hardware;
import team.techtigers.ftc.core.IHardwareManager;
import team.techtigers.ftc.core.IUseHardware;
import team.techtigers.ftc.core.outputs.IOutput;

public class MecanumDriverOutput implements IOutput<DriveInstructions>, IUseHardware {
/**
 * The output controlling the Mecanum drive on the robot
 */
    private  DcMotor leftFront;
    private  DcMotor leftBack;
    private  DcMotor rightFront;
    private  DcMotor rightBack;

    /**
     * Compute the drive without turn
     *
     * @param xPower This is the x-power given from the gamepad to go HORIZONTALLY
     * @param yPower This is the y-power given from the gamepad to go VERTICALLY
     * @return Return a list of doubles representing the individual powers for the motors without turn
     */
    private double[] computeDrive(double xPower, double yPower) {

        double[] rawValues = new double[]{
                yPower - xPower,
                yPower + xPower,
                yPower + xPower,
                yPower - xPower
        };
        double absMax = Math.abs(rawValues[0]);
        for (double value : rawValues) {
            absMax = Math.max(Math.abs(value), absMax);
        }
        double drivePower = Math.sqrt(Math.pow(xPower, 2) + Math.pow(yPower, 2));
        double[] driveValues = new double[rawValues.length];
        for (int index = 0; index < rawValues.length; index++) {
            if (absMax != 0) {
                driveValues[index] = (rawValues[index] * drivePower) / absMax;
            } else {
                driveValues[index] = 0;
            }
        }
        return driveValues;
    }

    /**
     * Computes the required motor powers for a given turn
     *
     * @param motorPowers Motor powers from computeDrive
     * @param turnPower   The x coordinate of the
     * @return The final motor powers for the drive
     */
    private double[] computeTurn(double[] motorPowers, double turnPower) {
        double[] turnValues = new double[motorPowers.length];

        for (int index = 0; index < motorPowers.length; index++) {
            double motorPower = motorPowers[index];
            int sign = (motorPower == 0) ? 1 : (int) Math.signum(motorPower);

            // The last two array values are the right wheels, so they must be turned in the
            // opposite direction.
            if (index > 1) {
                sign *= -1;
            }
            turnValues[index] = motorPower + (sign * turnPower);
        }

        return turnValues;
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
        double[] motorPowers = this.computeDrive(xPower, yPower);
        motorPowers = this.computeTurn(motorPowers, turnPower);

        double normalDivisor = 1;
        for (double value: motorPowers) {
            if (Math.abs(value) > normalDivisor) {
                normalDivisor = Math.abs(value);
            }
        }

        for (int index = 0; index < motorPowers.length; index++) {
            motorPowers[index] = motorPowers[index]/(normalDivisor*2);
        }

        this.leftFront.setPower(motorPowers[0]);
        this.leftBack.setPower(motorPowers[1]);
        this.rightFront.setPower(motorPowers[2]);
        this.rightBack.setPower(motorPowers[3]);

        Logger.tag("telemetry").debug("Turn Power: " + turnPower);
//        System.out.println("Left Front Power: " + leftFront.getPower());
//        System.out.println("Left Back Power: " + leftBack.getPower());
//        System.out.println("Right Front Power: " + rightFront.getPower());
//        System.out.println("Right Back Power: " + rightBack.getPower());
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
