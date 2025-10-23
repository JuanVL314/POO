public class Caballero extends Personaje {
    public Caballero(String nombre) {
        super(nombre, 120);
    }

    @Override
    public void atacar(Personaje enemigo) {
        int dano = 15;
        enemigo.vida -= dano;
        System.out.println(nombre + " golpea con su espada a " + enemigo.nombre + " causando " + dano + " de daño.");
    }
}
