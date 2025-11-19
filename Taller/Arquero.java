public class Arquero extends Personaje {
    private int flechas;

    public Arquero(String nombre) {
        super(nombre, 90); // El arquero empieza con 90 de vida
        this.flechas = 3; // Solo tiene 3 flechas especiales
    }

    public void recargar() {
        flechas++;
        System.out.println(nombre + " recarga una flecha. Ahora tiene " + flechas + " flechas.");
    }

    @Override
    public void atacar(Personaje enemigo) {
        if (flechas > 0) {
            enemigo.vida -= 20;
            flechas--;
            System.out.println(nombre + " dispara una flecha a " + enemigo.nombre + " causando 20 de daño!");
        } else {
            System.out.println(nombre + " no tiene flechas, hace un ataque débil.");
            enemigo.vida -= 5;
        }
    }
}
