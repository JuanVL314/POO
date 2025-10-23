public class Persona {

    // Atributos
    private int identificacion;
    private String nombres;
    private String apellido;
    private int edad;
    private double estatura;
    private double peso;

    // Constructor
    public Persona(int identificacion, String nombres, String apellido, int edad, double estatura, double peso) {
        this.identificacion = identificacion;
        this.nombres = nombres;
        this.apellido = apellido;
        this.edad = edad;
        this.estatura = estatura;
        this.peso = peso;
    }

    // Métodos
    public void caminar() {
        System.out.println(nombres + " está caminando.");
    }

    public boolean jugar() {
        System.out.println(nombres + " está jugando.");
        return true;
    }

    public void comer() {
        System.out.println(nombres + " está comiendo.");
    }

    public void estudiar() {
        System.out.println(nombres + " está estudiando.");
    }

    // Getters y Setters
    public int getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(int identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getEstatura() {
        return estatura;
    }

    public void setEstatura(double estatura) {
        this.estatura = estatura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }
}