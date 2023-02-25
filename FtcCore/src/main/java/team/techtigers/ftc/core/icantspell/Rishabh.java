package team.techtigers.ftc.core.icantspell;

public class Rishabh implements ICantSpell {
    @Override
    public int getAge() {
        return 15;
    }

    @Override
    public int getBrainAge() {
        return -2;
    }

    @Override
    public String[] getMisspellings() {
        return new String[] {
                "Duirartion (Duration)",
                "Ioff (Off)",
                "Acti9ons (Actions)",
                "Quiz (Quick)",
                "Majoruity (Majority)",
                "Mesore (Measure)"
        };
    }
}
