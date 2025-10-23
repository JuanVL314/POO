public class EjecutarOpeMatGrupo2 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Digite el primer número: ");
            int a = sc.nextInt();
            System.out.print("Digite el segundo número: ");
            int b = sc.nextInt();
            
            OperacionesMatematicas objOp = new OperacionesMatematicas(a, b);
            
            int opcion;
            do {
                System.out.println("\n--- MENÚ DE OPERACIONES ---");
                System.out.println("1. Sumar");
                System.out.println("2. Restar");
                System.out.println("3. Multiplicar");
                System.out.println("4. Dividir");
                System.out.println("5. Elevar al cuadrado (n1)");
                System.out.println("6. Elevar al cubo (n1)");
                System.out.println("7. Elevar n1 a la n2");
                System.out.println("8. Raíz cuadrada de n1");
                System.out.println("9. Raíz cúbica de n1");
                System.out.println("10. Raíz n (n1^(1/n2))");
                System.out.println("0. Salir");
                System.out.print("Seleccione una opción: ");
                opcion = sc.nextInt();
                
                switch (opcion) {
                    case 1 -> System.out.println("Suma: " + objOp.sumar());
                    case 2 -> System.out.println("Resta: " + objOp.restar());
                    case 3 -> System.out.println("Multiplicación: " + objOp.multiplicar());
                    case 4 -> System.out.println("División: " + objOp.dividir());
                    case 5 -> System.out.println("n1^2 = " + objOp.elevarCuadrado());
                    case 6 -> System.out.println("n1^3 = " + objOp.elevarCubo());
                    case 7 -> System.out.println("n1^n2 = " + objOp.elevarN());
                    case 8 -> System.out.println("Raíz cuadrada de n1 = " + objOp.raizCuadrada());
                    case 9 -> System.out.println("Raíz cúbica de n1 = " + objOp.raizCubica());
                    case 10 -> System.out.println("Raíz n (n1^(1/n2)) = " + objOp.raizN());
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida");
                }
                
            } while (opcion != 0);
        }
    }
}
