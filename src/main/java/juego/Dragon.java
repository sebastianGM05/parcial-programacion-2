package juego;

/**
 * Clase Dragon que implementa la interfaz Volador.
 * Representa una criatura que puede volar.
 */
public class Dragon extends Criatura implements Volador {

    public Dragon(String nombre, int vida) {
        super(nombre, vida);
    }

    @Override
    public int atacar() {
        return 25;
    }

    @Override
    public void volar() {
        System.out.println(nombre + " esta volando");
    }
}