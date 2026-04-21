package juego;

public class Main {

    public static void main(String[] args) {

        Arma espada = new Arma("Espada", 15);
        Guerrero guerrero = new Guerrero("Conan", 100, espada);

        Mago mago = new Mago("Merlin", 80, 50);
        Dragon dragon = new Dragon("Smaug", 150);

        System.out.println(guerrero.getNombre() + " ataca con " + guerrero.atacar());
        System.out.println(mago.getNombre() + " ataca con " + mago.atacar());
        System.out.println(dragon.getNombre() + " ataca con " + dragon.atacar());
    }
}