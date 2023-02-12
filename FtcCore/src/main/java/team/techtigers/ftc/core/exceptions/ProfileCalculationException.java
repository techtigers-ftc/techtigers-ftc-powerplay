package team.techtigers.ftc.core.exceptions;

/**
 * Invoked when an invalid argument to a profile would cause the robot to do something it cannot
 */
public class ProfileCalculationException extends Exception {
    public ProfileCalculationException(String field) {
        super(field);
    }
}
