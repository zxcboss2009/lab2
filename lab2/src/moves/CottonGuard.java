package moves;

import ru.ifmo.se.pokemon.*;

public class CottonGuard extends StatusMove {
    public CottonGuard() {
        super(Type.GRASS, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.DEFENSE, 3);
    }

    @Override
    protected String describe() {
        return "использует Cotton Guard и повышает свою защиту";
    }
}
