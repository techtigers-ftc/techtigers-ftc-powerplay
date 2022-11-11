package team.techtigers.ftc.core.exceptions;

public class InstructionPropertyNotFoundException extends Exception {
    public InstructionPropertyNotFoundException(String field) {
        super("Instructions do not contain field: " + field);
    }
}
