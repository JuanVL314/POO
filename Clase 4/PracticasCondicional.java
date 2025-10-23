import java.util.Scanner;

public class PracticasCondicional {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ===================== EJERCICIO 4.1.a =====================
        int angulo = 90;
        if (angulo == 90) {
            System.out.println("4.1.a → El ángulo es recto");
        } else {
            System.out.println("4.1.a → El ángulo no es recto");
        }

        // ===================== EJERCICIO 4.1.b =====================
        int temperatura = 105;
        if (temperatura > 100) {
            System.out.println("4.1.b → Por encima del punto de ebullición");
        } else {
            System.out.println("4.1.b → Por debajo del punto de ebullición");
        }

        // ===================== EJERCICIO 4.1.c =====================
        int numero = -3;
        int totalPositivos = 0, totalNegativos = 0;
        if (numero > 0) {
            totalPositivos += numero;
        } else {
            totalNegativos += numero;
        }
        System.out.println("4.1.c → Positivos: " + totalPositivos + " | Negativos: " + totalNegativos);

        // ===================== EJERCICIO 4.1.d =====================
        int x = 25, y = 10, z = 15, p = 0;
        if (x > y && z < 20) {
            p = 100;
            System.out.println("4.1.d → p = " + p);
        } else {
            System.out.println("4.1.d → La condición no se cumple");
        }

        // ===================== EJERCICIO 4.1.e =====================
        int distancia = 30, tiempo = 0;
        if (distancia > 20 && distancia < 35) {
            tiempo = 60;
            System.out.println("4.1.e → Tiempo = " + tiempo);
        } else {
            System.out.println("4.1.e → La condición no se cumple");
        }

        // ===================== EJERCICIO 4.2 =====================
        int num1 = 15, num2 = 20;
        if (num1 > num2) {
            System.out.println("4.2 → El primer número es mayor");
        } else if (num1 < num2) {
            System.out.println("4.2 → El primer número es menor");
        } else {
            System.out.println("4.2 → Son iguales");
        }

        // ===================== EJERCICIO 4.3 =====================
        int a = 15, b = 10, c = 20;
        if ((a > b && a < c) || (a > c && a < b)) {
            System.out.println("4.3 → El número central es: " + a);
        } else if ((b > a && b < c) || (b > c && b < a)) {
            System.out.println("4.3 → El número central es: " + b);
        } else {
            System.out.println("4.3 → El número central es: " + c);
        }

        // ===================== EJERCICIO 4.4 =====================
        double n = -9;
        if (n >= 0) {
            System.out.println("4.4 → Raíz cuadrada: " + Math.sqrt(n));
        } else {
            System.out.println("4.4 → No se puede calcular raíz de número negativo");
        }

        // ===================== EJERCICIO 4.5 =====================
        int valor = 548958;
        if (valor % 2 == 0) {
            System.out.println("4.5 Método 1 → Par");
        } else {
            System.out.println("4.5 Método 1 → Impar");
        }
        if ((valor / 2) * 2 == valor) {
            System.out.println("4.5 Método 2 → Par");
        } else {
            System.out.println("4.5 Método 2 → Impar");
        }
        if ((valor & 1) == 0) {
            System.out.println("4.5 Método 3 → Par");
        } else {
            System.out.println("4.5 Método 3 → Impar");
        }

        // ===================== EJERCICIO 4.6 =====================
        System.out.print("4.6 → Ingrese día: ");
        int dia = sc.nextInt();
        System.out.print("Ingrese mes: ");
        int mes = sc.nextInt();
        System.out.print("Ingrese año: ");
        int anio = sc.nextInt();

        dia++;
        if ((mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10) && dia > 31) {
            dia = 1;
            mes++;
        } else if ((mes == 4 || mes == 6 || mes == 9 || mes == 11) && dia > 30) {
            dia = 1;
            mes++;
        } else if (mes == 2) {
            boolean bisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
            int maxFebrero = bisiesto ? 29 : 28;
            if (dia > maxFebrero) {
                dia = 1;
                mes++;
            }
        }
        if (mes > 12) {
            mes = 1;
            anio++;
        }
        System.out.println("4.6 → Día siguiente: " + dia + "/" + mes + "/" + anio);

        // ===================== EJERCICIO 4.7 =====================
        System.out.print("4.7 → Ingrese peso: ");
        double peso = sc.nextDouble();
        if (peso < 40) {
            System.out.println("Menos de 40 kg");
        } else if (peso < 50) {
            System.out.println("Entre 40 y 50 kg");
        } else if (peso < 60) {
            System.out.println("Entre 50 y 60 kg");
        } else {
            System.out.println("Mayor o igual a 60 kg");
        }

        // ===================== EJERCICIO 4.8 =====================
        System.out.print("4.8 → Ingrese primer número: ");
        int n1 = sc.nextInt();
        System.out.print("Ingrese segundo número: ");
        int n2 = sc.nextInt();
        if (n1 % n2 == 0 || n2 % n1 == 0) {
            System.out.println("Uno es divisor del otro");
        } else {
            System.out.println("No son divisores");
        }

        // ===================== EJERCICIO 4.9 =====================
        System.out.print("4.9 → Ingrese ángulo: ");
        int ang = sc.nextInt();
        if (ang < 90) {
            System.out.println("Ángulo agudo");
        } else if (ang > 90) {
            System.out.println("Ángulo obtuso");
        } else {
            System.out.println("Ángulo recto");
        }

        // ===================== EJERCICIO 4.10 =====================
        System.out.print("4.10 → Ingrese nota (0-100): ");
        int nota = sc.nextInt();
        if (nota >= 90) {
            System.out.println("Calificación: A");
        } else if (nota >= 80) {
            System.out.println("Calificación: B");
        } else if (nota >= 70) {
            System.out.println("Calificación: C");
        } else if (nota >= 69) {
            System.out.println("Calificación: D");
        } else {
            System.out.println("Calificación: F");
        }

        // ===================== EJERCICIO 4.11 =====================
        System.out.print("4.11 → Seleccione operación (1=suma, 2=resta, 3=mult, 4=div): ");
        int seleccionOp = sc.nextInt();
        System.out.print("Ingrese primer número: ");
        double op1 = sc.nextDouble();
        System.out.print("Ingrese segundo número: ");
        double op2 = sc.nextDouble();

        switch (seleccionOp) {
            case 1 -> System.out.println("Resultado suma: " + (op1 + op2));
            case 2 -> System.out.println("Resultado resta: " + (op1 - op2));
            case 3 -> System.out.println("Resultado mult: " + (op1 * op2));
            case 4 -> {
                if (op2 != 0) {
                    System.out.println("Resultado div: " + (op1 / op2));
                } else {
                    System.out.println("No se puede dividir entre 0");
                }
            }
            default -> System.out.println("Opción inválida");
        }

        // ===================== EJERCICIO 4.12 =====================
        System.out.print("4.12 → Ingrese primer número real: ");
        double numA = sc.nextDouble();
        System.out.print("Ingrese segundo número real: ");
        double numB = sc.nextDouble();
        System.out.print("Ingrese código (1=suma, 2=mult, 3=div): ");
        int codigo = sc.nextInt();

        if (codigo == 1) {
            System.out.println("Resultado suma: " + (numA + numB));
        } else if (codigo == 2) {
            System.out.println("Resultado mult: " + (numA * numB));
        } else if (codigo == 3) {
            if (numB != 0) {
                System.out.println("Resultado div: " + (numA / numB));
            } else {
                System.out.println("Error: división entre cero");
            }
        } else {
            System.out.println("Código inválido");
        }

        sc.close();
    }
}
