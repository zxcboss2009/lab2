package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public final class Mantine extends Mantyke {
    public Mantine(String name, int level) {
        super(name, level);

        setStats(85, 40, 70, 80, 140, 70);

        addMove(new Psybeam());
    }
}
