package moves;

import ru.ifmo.se.pokemon.*;

public class SeismicToss extends PhysicalMove {
    public SeismicToss() {
        super(Type.FIGHTING, 0, 100);
    }

    @Override
    protected double calcBaseDamage(Pokemon att, Pokemon def) {
        return att.getLevel(); // фиксированный урон = уровень
    }

    @Override
    protected String describe() {
        return "использует Seismic Toss";
    }
}
