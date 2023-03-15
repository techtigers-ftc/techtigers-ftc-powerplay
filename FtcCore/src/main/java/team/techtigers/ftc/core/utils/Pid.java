package team.techtigers.ftc.core.utils;

import com.qualcomm.robotcore.util.ElapsedTime;

// TODO: Write tests for this class

/**
 * Computes an output based input and PID values
 */
public class Pid {
    private final ElapsedTime runTime;
    private final double kp;
    private final double ki;
    private final double kd;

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
        this.ki = ki * 0.000001;
        this.kd = kd;

        this.lastError = 0;
        this.lastTime = runTime.milliseconds();
        System.out.println("New Pid Created!");
    }

    /**
     * Reset values to 0 and reset the clock
     */
    public void reset() {
        this.runTime.reset();

        this.lastError = 0;
        this.lastTime = runTime.milliseconds();
    }

    /**
     * Calculates the PID output with error derivative calculations
     *
     * @param error The error reported from external sources
     * @return The PID correction
     */
    public double calculateOutput(double error) {
        double currentTime = this.runTime.milliseconds();
        double elapsedTime = currentTime - lastTime;
        double errorChange = (error - lastError) / elapsedTime;

        return calculateOutput(error, errorChange);
    }

    /**
     * Calculate the PID output with a given derivative calculation, most likely the velocity
     *
     * @param error      The error reported from an external source
     * @param deltaError The given derivative calculation, most likely the velocity
     * @return The PID correction
     */
    public double calculateOutput(double error, double deltaError) {
        double currentTime = this.runTime.milliseconds();

        double elapsedTime = currentTime - lastTime;
        lastTime = currentTime;

        if (elapsedTime > 0) {
            // Integral (Trapezoid style)
            totalError += 0.5 * (lastError + error) * elapsedTime;
        }

        lastError = error;

        double output = error * kp;
        output += deltaError * kd;
        output += totalError * ki;

        return output;
    }
}