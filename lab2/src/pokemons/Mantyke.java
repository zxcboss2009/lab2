package pokemons;

import moves.*;
import ru.ifmo.se.pokemon.*;

public class Mantyke extends Pokemon {
    public Mantyke(String name, int level) {
        super(name, level);
        setType(Type.WATER, Type.FLYING);
        setStats(45, 20, 50, 60, 120, 50);

        setMove(
                new Headbutt(),
                new RockSlide(),
                new ConfuseRay()
        );
    }
}
