package org.firstinspires.ftc.teamcode.subsystems;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.Range;

import team.techtigers.ftc.core.Instruction;
import team.techtigers.ftc.core.InstructionPropertyNotFoundException;
import team.techtigers.ftc.core.Output;
import team.techtigers.ftc.core.StatePropertyNotFoundException;

public class MecanumDriver implements Output {
    private DcMotor rightFront;
    private DcMotor rightBack;
    private DcMotor leftFront;
    private DcMotor leftBack;

    /**
     * Compute the drive without turn
     * @param xPower This is the x-power given from the gamepad
     * @param yPower This is the y-power given from the gamepad
     * @return Return a list of doubles representing the individual powers for the motors without turn
     */
    private double[] computeDrive(double xPower, double yPower){

        double[] rawValues = new double[] {
                yPower - xPower,
                yPower + xPower,
                yPower + xPower,
                yPower - xPower
        };
        double absMax = Math.abs(rawValues[0]);
        for(double value: rawValues){
            absMax = Math.max(Math.abs(value), absMax );
        }
        double drivePower = Math.sqrt(Math.pow(xPower, 2) + Math.pow(yPower, 2));
        double[] driveValues = new double [rawValues.length];
        for (int index = 0; index < rawValues.length; index++) {
            driveValues[index] = (rawValues[index]*drivePower)/absMax;
        }
        return driveValues;
    }

    /**
     *
     * @param motorPowers Motor powers from computeDrive
     * @param turnPower The x coordinate of the
     * @return
     */
    private double[] computeTurn(double[] motorPowers, double turnPower) {
        double[] turnValues = new double[motorPowers.length];

        for (int index = 0; index < motorPowers.length; index++) {
            double motorPower = motorPowers[index];
            int sign = (motorPower == 0)? 1: (int) Math.signum(motorPower);

            // The last two array values are the right wheels, so they must be turned in the
            // opposite direction.
            if (index > 1) {
                sign *= -1;
            }
            turnValues[index] = Range.clip(motorPower + (sign * turnPower), -1, 1);
        }

        return turnValues;
    }

    public void drive(Instruction i) throws StatePropertyNotFoundException {
        double xPower = i.getValue("DRIVE_POWER_X");
        double yPower = i.getValue("DRIVE_POWER_Y");
        double[] motorPowers = this.computeDrive(xPower, yPower);
        double magnitude = Math.sqrt(Math.pow(xPower, 2) + Math.pow(yPower, 2));
        motorPowers = this.computeTurn(motorPowers, xPower/magnitude);
        this.leftFront.setPower(motorPowers[0]);
        this.leftBack.setPower(motorPowers[1]);
        this.rightFront.setPower(motorPowers[2]);
        this.rightBack.setPower(motorPowers[3]);
    }

    /**
     * Drives the robot based on Instruction set
     * @param i This is the instruction
     * @throws StatePropertyNotFoundException
     */
    @Override
    public void update(Instruction i) throws StatePropertyNotFoundException { // add InstructionPropertyNotFoundException
        drive(i);
//        verifyInstruction(i);
    }

    /**
     * Checks if the instruction is valid
     * @param i This is the instruction
     * @throws InstructionPropertyNotFoundException
     */
    public void verifyInstruction(Instruction i) throws InstructionPropertyNotFoundException {
        for (String field : i.data.keySet()) {
            if (field == null || i.getValue(field) == null ) {
                throw new InstructionPropertyNotFoundException(field);
            }
        }
    }
}
