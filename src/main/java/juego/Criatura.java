package juego;

/**
 * Clase abstracta que representa cualquier criatura del juego.
 * Define atributos y comportamientos comunes.
 */
public abstract class Criatura {
    protected String nombre;
    protected int vida;

    public Criatura(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
    }

    public abstract int atacar();

    public void recibirDanio(int danio) {
        vida -= danio;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public int getVida() {
        return vida;
    }

    public String getNombre() {
        return nombre;
    }
}