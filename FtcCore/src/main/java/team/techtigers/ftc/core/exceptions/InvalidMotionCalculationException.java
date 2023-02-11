package team.techtigers.ftc.core.exceptions;

/**
 * Invoked when an invalid argument to the motion profiles would cause the robot to do something it cannot
 */
public class InvalidMotionCalculationException extends Exception {
    public InvalidMotionCalculationException(String field) {
        super(field);
    }
}
