package team.techtigers.ftc.core.icantspell;

/**
 * An idiot. Does everything but think
 */
public class Rishabh implements ICantSpell {
    @Override
    public int getAge() {
        return 15;
    }

    @Override
    public int getBrainAge() {
        return -9999999;
    }

    @Override
    public String[] getMisspellings() {
        return new String[]{
                "Duirartion (Duration)",
                "Ioff (Off)",
                "Acti9ons (Actions)",
                "Quiz (Quick)",
                "Majoruity (Majority)",
                "Mesore (Measure)",
                "telemtru (Telemetry)",
                "JOIN_SERVO (JOINT_SERVO)"
        };
    }
}
