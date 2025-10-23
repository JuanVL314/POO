public class Mago extends Personaje {
    private boolean hechizado;

    public Mago(String nombre) {
        super(nombre, 80);
        this.hechizado = false;
    }

    public void prepararHechizo() {
        hechizado = true;
        System.out.println(nombre + " comienza a canalizar energía mágica...");
    }

    @Override
    public void atacar(Personaje enemigo) {
        int dano = hechizado ? 25 : 10;
        enemigo.vida -= dano;
        System.out.println(nombre + " lanza un hechizo a " + enemigo.nombre + " causando " + dano + " de daño mágico!");
        hechizado = false;
    }
}
