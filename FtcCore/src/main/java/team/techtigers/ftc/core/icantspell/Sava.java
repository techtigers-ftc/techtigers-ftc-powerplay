package team.techtigers.ftc.core.icantspell;

/**
 * Mech team lead. Is very bossy
 */
public class Sava implements ICantSpell {
    @Override
    public int getAge() {
        return 16;
    }

    @Override
    public int getBrainAge() {
        return 3;
    }

    @Override
    public String[] getMisspellings() {
        return new String[]{
                "Few (Phew)",
                "Week (Weak)",
                "Sell (Spell)",
                "Way (Weigh)",
        };
    }
}
