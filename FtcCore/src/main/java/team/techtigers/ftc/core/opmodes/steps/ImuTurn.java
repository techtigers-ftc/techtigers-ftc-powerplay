package team.techtigers.ftc.core.opmodes.steps;

import team.techtigers.ftc.core.State;
import team.techtigers.ftc.core.StateKeys;
import team.techtigers.ftc.core.StatePropertyNotFoundException;
import team.techtigers.ftc.core.utils.Pid;

import com.qualcomm.hardware.bosch.BNO055IMU;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.AxesOrder;
import org.firstinspires.ftc.robotcore.external.navigation.AxesReference;
import org.firstinspires.ftc.robotcore.external.navigation.Orientation;


/**
 * A mode that takes inputs from the IMU and uses a pid to return a turnPower that will help the
 * robot orient itself towards a target angle.
 */

public class ImuTurn implements IStep {
    private Pid pid;
    private BNO055IMU imu;
    private double targetAngle;
    private double tolerance;
    private double turnPower;
    private boolean isFinished;
    private  ElapsedTime runtime;
    private boolean isDebouncing;
    private  ElapsedTime debounceTime;

    /**
     * Initializes all of the values
     * @param pid pid object
     * @param targetAngle target angle for the robot
     * @param tolerance tolerence of the target angle
     */
    public ImuTurn(Pid pid, double targetAngle, double tolerance){
        this.pid = pid;
        this.targetAngle = targetAngle;
        this.tolerance = tolerance;
        this.turnPower = 0;
        this.isFinished = false;
        this.runtime = new ElapsedTime();
        this.runtime.reset();
        this.isDebouncing = false;
        this.debounceTime = new ElapsedTime();
    }

    /**
     * Allows mode to initialize itself
     */
    public void init(State state) {
        pid.reset();
        this.runtime.reset();
        state.setValue(StateKeys.TURN_POWER, 0);
    }

    /**
     * Updates all of the values of the turn
     */
    public void update(State state){
        double actual = 0;
        try {
            actual = state.getValue(StateKeys.IMU_ROBOT_HEADING);
        } catch (StatePropertyNotFoundException e) {
            e.printStackTrace();
        }
        double error = actual - targetAngle;

        if (isDebouncing){
            if (debounceTime.seconds() >= 0.3){
                isDebouncing = false;
                isFinished = isAtTarget(error);
            } else{
                turnPower = 0;
            }
        } else if( isAtTarget(error)){
            isDebouncing = true;
            debounceTime.reset();
            turnPower = 0;
        } else{
            this.turnPower = pid.calculateOutput(error);
        }

        state.setValue(StateKeys.TURN_POWER, turnPower);

    }

    /**
     * Tells you if mode has finished executing
     *
     * @return True if finished, false otherwise
     */
    @Override
    public boolean isFinished() {
        return this.isFinished;
    }


    /**
     * Returns the target power at which the robot will turn.
     *
     * @return target power of turn. Range -1 to 1
     */
    private boolean isAtTarget(double error){
        if(error > 180){
            error = error - 360;
        }
        if (error < -180){
            error = error + 360;
        }

        return  Math.abs(error) <= tolerance;
    }
}