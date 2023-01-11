package team.techtigers.ftc.core.exceptions;

/**
 * Invoked when an invalid argument to the motion profiles would cause the robot to do something it cannot
 */
public class InvalidMotionProfileCalculationException extends Exception {
    public InvalidMotionProfileCalculationException(String field) {
        super(field);
    }
}
