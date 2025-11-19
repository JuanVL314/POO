public class Principal {
    public static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria("Juan Perez", "123456", 1000);
        CuentaBancaria cuenta2 = new CuentaBancaria("", "12", -500);

        System.out.println("===== CUENTA 1 =====");
        System.out.println(cuenta1.toString());

        System.out.println("\n===== CUENTA 2 =====");
        System.out.println(cuenta2.toString());

        System.out.println("\n===== OPERACIONES =====");
        cuenta1.depositar(500);    // saldo = 1500
        cuenta1.retirar(1550);     // saldo = -50 (sobregiro máximo permitido)
        cuenta1.retirar(10);       // no debe permitir, saldo ya está en -50

        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println(cuenta1.toString());
    }
}
