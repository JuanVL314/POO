public class Caballero extends Personaje {
    private boolean escudoArriba;

    public Caballero(String nombre) {
        super(nombre, 120); // El caballero tiene más vida
        this.escudoArriba = false;
    }

    public void levantarEscudo() {
        escudoArriba = true;
        System.out.println(nombre + " levanta su escudo y se prepara para defenderse!");
    }

    @Override
    public void atacar(Personaje enemigo) {
        int dano = escudoArriba ? 10 : 15; // si tenía el escudo levantado, golpea con menos fuerza
        enemigo.vida -= dano;
        if (dano == 15) {
            System.out.println(nombre + " ataca con su espada a " + enemigo.nombre + " causando " + dano + " de daño!");
        } else {
            System.out.println(nombre + " golpea a " + enemigo.nombre + " causando " + dano + " de daño!");
        }
        escudoArriba = false; // después de atacar, baja el escudo
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        if (escudoArriba) {
            System.out.println(nombre + " tiene su escudo levantado.");
        }
    }
}
