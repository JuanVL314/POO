public class DemoJuegoRPG {
    public static void main(String[] args) {
        // Crear personajes
        Personaje caballero = new Caballero("Arturo");
        Personaje arquero = new Arquero("Legolas");
        Personaje asesino = new Asesino("Zhongli");
        Personaje mago = new Mago("Furina");

        System.out.println("¡Comienza la batalla épica!\n");

        // Turno 1
        ((Mago) mago).prepararHechizo();
        ((Asesino) asesino).entrarEnSigilo();
        caballero.atacar(asesino);
        asesino.atacar(caballero);
        arquero.atacar(mago);
        mago.atacar(arquero);

        System.out.println("\n--- Estado de los personajes ---");
        caballero.mostrarInfo();
        arquero.mostrarInfo();
        asesino.mostrarInfo();
        mago.mostrarInfo();

        // Turno 2
        System.out.println("\n ¡Segunda ronda de ataques! ");
        ((Mago) mago).prepararHechizo();
        arquero.atacar(asesino);
        asesino.atacar(mago);
        mago.atacar(caballero);
        caballero.atacar(arquero);

        System.out.println("\n--- Estado final ---");
        caballero.mostrarInfo();
        arquero.mostrarInfo();
        asesino.mostrarInfo();
        mago.mostrarInfo();

        System.out.println("\n ¡Fin de la batalla!");
    }
}
