package juego;

/**
 * Clase Guerrero que hereda de Criatura.
 * Usa composición con la clase Arma para calcular el daño.
 */
public class Guerrero extends Criatura {
    private Arma arma;

    public Guerrero(String nombre, int vida, Arma arma) {
        super(nombre, vida);
        this.arma = arma;
    }

    @Override
    public int atacar() {
        return arma.getDanio();
    }
}