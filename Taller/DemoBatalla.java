public class DemoBatalla {
    public static void main(String[] args) {
        // Creamos varios personajes
        Personaje caballero = new Caballero("Arturo");
        Personaje arquero = new Arquero("Legolas");
        Personaje asesino = new Asesino("Ezio");
        Personaje mago = new Mago("Merlín");

        System.out.println("¡Comienza la gran batalla RPG!\n");

        // Turno 1
        ((Caballero) caballero).levantarEscudo();
        arquero.atacar(caballero);
        caballero.mostrarInfo();
        System.out.println();

        // Turno 2
        ((Asesino) asesino).entrarEnSigilo();
        asesino.atacar(arquero);
        arquero.mostrarInfo();
        System.out.println();

        // Turno 3
        ((Mago) mago).prepararHechizo();
        mago.atacar(asesino);
        asesino.mostrarInfo();
        System.out.println();

        // Turno 4
        arquero.atacar(mago);
        mago.mostrarInfo();
        System.out.println();

        // Turno 5
        caballero.atacar(asesino);
        asesino.mostrarInfo();
        System.out.println();

        System.out.println("¡Fin de la batalla!\n");
        caballero.mostrarInfo();
        arquero.mostrarInfo();
        asesino.mostrarInfo();
        mago.mostrarInfo();
    }
}
