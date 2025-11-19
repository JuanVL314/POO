public class Principal2 {
    public static void main(String[] args) {

        Producto producto1 = new Producto("A101", "Audífonos Bluetooth", 2, 150000);

        System.out.println("===== PRODUCTO =====");
        System.out.println(producto1.toString());

        double subtotal = producto1.calcularSubtotal();
        System.out.println("\nSubtotal: $" + subtotal);

        double totalConDescuento = producto1.aplicarDescuento(10);
        System.out.println("Total con descuento del 10%: $" + totalConDescuento);

        double totalConImpuesto = producto1.aplicarImpuesto(totalConDescuento);
        System.out.println("Total final con impuesto del 8%: $" + totalConImpuesto);

        producto1.incrementarCantidad(3);

        System.out.println("\n===== PRODUCTO ACTUALIZADO =====");
        System.out.println(producto1.toString());
    }
}
