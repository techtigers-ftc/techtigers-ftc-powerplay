package team.techtigers.ftc.core.utils;

import com.qualcomm.robotcore.util.ElapsedTime;

// TODO: Write tests for this class
/**
 * Computes an output based input and PID values
 */
public class Pid {
    private ElapsedTime runTime;
    private double kp;
    private double ki;
    private double kd;

    private double lastError;
    private double lastTime;
    private double totalError;

    /**
     * Creates a new instance
     *
     * @param kp proportional value
     * @param ki integral value
     * @param kd derivative value
     */
    public Pid(double kp, double ki, double kd) {
        this.runTime = new ElapsedTime();

        this.kp = kp;
        this.ki = ki;
        this.kd = kd;

        this.lastError = 0;
        this.lastTime = 0;
        this.lastTime = 0;
    }

    /**
     * Reset values to 0 and reset the clock
     */
    public void reset() {
        this.runTime.reset();

        this.lastError = 0;
        this.lastTime = runTime.milliseconds();
        this.lastTime = 0;
    }

    /**
     * Calculate the PID output based class properties and input error
     *
     * @param error The error reported from an external source
     * @return The PID correction
     */
    public double calculateOutput(double error) {
        double currentTime = this.runTime.milliseconds();
        double errorChange = 0;

        double elapsedTime = currentTime - lastTime;
        lastTime = currentTime;

        if (elapsedTime > 0) {
            // Slope
            errorChange = (error - lastError) / elapsedTime;

            // Integral
            totalError += lastError * elapsedTime;
        }

        lastError = error;

        double output = error * kp;
        output += errorChange * kd;
        output += totalError * ki;

        return output;
    }
}