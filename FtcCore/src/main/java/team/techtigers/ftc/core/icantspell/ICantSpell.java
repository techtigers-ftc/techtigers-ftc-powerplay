package team.techtigers.ftc.core.icantspell;

/**
 * Class to denote people who can't spell properly
 */
public interface ICantSpell {
    /**
     * @return The actual age of the person
     */
    int getAge();

    /**
     * @return The brain age of the person
     */
    int getBrainAge();

    /**
     * @return A list of misspellings by the person
     */
    String[] getMisspellings();
}
