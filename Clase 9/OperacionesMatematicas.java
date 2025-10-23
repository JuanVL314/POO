public class OperacionesMatematicas {
    
    //Atributos
    private final int n1;
    private final int n2;

    //Constructor
    public OperacionesMatematicas(int n1, int n2){
        this.n1 = n1;
        this.n2 = n2;
    }

    //Métodos básicos
    public int sumar(){
        return n1 + n2;
    }

    public int restar(){
        return n1 - n2;
    }

    public int multiplicar(){
        return n1 * n2;
    }

    public double dividir(){
        if (n2 == 0){
            return 0.0; 
        } else {
            return (double) n1 / (double) n2;  
        }
    }

    // Métodos nuevos
    public int elevarCuadrado() {
        return (int) Math.pow(n1, 2);
    }

    public int elevarCubo() {
        return (int) Math.pow(n1, 3);
    }

    public double elevarN() {
        return Math.pow(n1, n2);
    }

    public double raizCuadrada() {
        return Math.sqrt(n1);
    }

    public double raizCubica() {
        return Math.cbrt(n1);
    }

    public double raizN() {
        return Math.pow(n1, 1.0 / n2);
    }
}