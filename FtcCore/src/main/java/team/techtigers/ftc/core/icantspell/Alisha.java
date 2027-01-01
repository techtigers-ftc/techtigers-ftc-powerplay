package team.techtigers.ftc.core.icantspell;

/**
 * DETROIT, ILLINOIS
 */
public class Alisha implements ICantSpell {
    @Override
    public int getAge() {
        return 17;
    }

    @Override
    public int getBrainAge() {
        return 5;
    }

    @Override
    public String[] getMisspellings() {
        return new String[]{
                "Something about Rishabh",
        };
    }
}
