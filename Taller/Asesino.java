public class Asesino extends Personaje {
    private boolean enSigilo; // habilidad especial: modo sigilo

    public Asesino(String nombre) {
        super(nombre, 85); // vida base menor, pero ataques muy fuertes
        this.enSigilo = false;
    }

    // Habilidad especial del asesino
    public void entrarEnSigilo() {
        enSigilo = true;
        System.out.println(nombre + " desaparece en las sombras... 🕶️");
    }

    @Override
    public void atacar(Personaje enemigo) {
        int dano;
        if (enSigilo) {
            dano = 30; // ataque crítico desde las sombras
            System.out.println(nombre + " ataca desde las sombras y causa " + dano + " de daño crítico!");
        } else {
            dano = 12; // ataque normal
            System.out.println(nombre + " apuñala rápidamente a " + enemigo.nombre + " causando " + dano + " de daño!");
        }
        enemigo.vida -= dano;
        enSigilo = false; // pierde el sigilo al atacar
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        if (enSigilo) {
            System.out.println(nombre + " está oculto en sigilo...");
        }
    }
}
