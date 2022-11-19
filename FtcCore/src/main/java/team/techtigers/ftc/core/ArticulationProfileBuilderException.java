package team.techtigers.ftc.core;

/**
 * Special error for Articulation Profile
 */
public class ArticulationProfileBuilderException extends Exception {
    /**
     * Initializes error class with message
     */
    public ArticulationProfileBuilderException(String message) {
        super(message + " (ArticulationProfileBuilder)");
    }
}
