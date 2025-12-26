import pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Pokemon p1 = new Maractus("", 1);
        Pokemon p2 = new Mantyke("", 1);
        Pokemon p3 = new Happiny("", 1);

        Pokemon e1 = new Mantine("", 1);
        Pokemon e2 = new Chansey("", 1);
        Pokemon e3 = new Blissey("", 1);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);

        b.addFoe(e1);
        b.addFoe(e2);
        b.addFoe(e3);

        b.go();
    }
}
