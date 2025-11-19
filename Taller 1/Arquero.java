public class Arquero extends Personaje {
    private int flechas;

    public Arquero(String nombre) {
        super(nombre, 90);
        this.flechas = 5;
    }

    @Override
    public void atacar(Personaje enemigo) {
        if (flechas > 0) {
            enemigo.vida -= 20;
            flechas--;
            System.out.println(nombre + " dispara una flecha a " + enemigo.nombre
                    + " causando 20 de daño. Flechas restantes: " + flechas);
        } else {
            System.out.println(nombre + " no tiene flechas y realiza un ataque débil de 5 de daño.");
            enemigo.vida -= 5;
        }
    }
}
