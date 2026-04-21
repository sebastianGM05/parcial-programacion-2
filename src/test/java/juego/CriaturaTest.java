package juego;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CriaturaTest {

    @Test
    public void testVida() {
        Arma espada = new Arma("Espada", 10);
        Guerrero g = new Guerrero("Test", 100, espada);

        g.recibirDanio(20);
        assertEquals(80, g.getVida());
    }
}