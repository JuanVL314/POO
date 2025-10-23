public class Asesino extends Personaje {
    private boolean enSigilo;

    public Asesino(String nombre) {
        super(nombre, 85);
        this.enSigilo = false;
    }

    public void entrarEnSigilo() {
        enSigilo = true;
        System.out.println(nombre + " desaparece en las sombras... ");
    }

    @Override
    public void atacar(Personaje enemigo) {
        int dano;
        if (enSigilo) {
            dano = 30;
            System.out.println(nombre + " ataca desde las sombras causando " + dano + " de daño crítico!");
        } else {
            dano = 12;
            System.out.println(nombre + " apuñala rápidamente a " + enemigo.nombre + " causando " + dano + " de daño!");
        }
        enemigo.vida -= dano;
        enSigilo = false;
    }
}
