package juego;

/**
 * Clase Mago que implementa la interfaz Magico.
 * Puede lanzar hechizos y consumir mana.
 */
public class Mago extends Criatura implements Magico {

    private int mana;

    public Mago(String nombre, int vida, int mana) {
        super(nombre, vida);
        this.mana = mana;
    }

    @Override
    public int atacar() {
        if (mana >= 10) {
            mana -= 10;
            return 20;
        }
        return 5;
    }

    @Override
    public void lanzarHechizo() {
        System.out.println(nombre + " lanza un hechizo");
    }
}