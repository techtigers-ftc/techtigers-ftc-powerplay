package team.techtigers.ftc.core.exceptions;

public class InvalidMotionProfileCalculationException extends Exception {
    public InvalidMotionProfileCalculationException(String field) {
        super(field);
    }
}
