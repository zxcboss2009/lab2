package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public final class Maractus extends Pokemon {
    public Maractus(String name, int level) {
        super(name, level);

        setType(Type.GRASS);
        setStats(75, 86, 67, 106, 67, 60);

        setMove(
                new CottonSpore(),
                new PetalBlizzard(),
                new CottonGuard(),
                new Confide()
        );
    }
}
