public class Producto {
    private String codigo;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    public Producto() {
        this.codigo = "000";
        this.descripcion = "Sin descripción";
        this.cantidad = 1;
        this.precioUnitario = 0.0;
    }

    public Producto(String codigo, String descripcion, int cantidad, double precioUnitario) {
        this.codigo = (codigo != null && !codigo.isEmpty()) ? codigo : "000";
        this.descripcion = (descripcion != null && !descripcion.isEmpty()) ? descripcion : "Sin descripción";
        this.cantidad = (cantidad >= 1) ? cantidad : 1;
        this.precioUnitario = (precioUnitario >= 0) ? precioUnitario : 0.0;
    }

    public Producto(int cantidad) {
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }

    public double aplicarDescuento(double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 50) {
            double descuento = calcularSubtotal() * (porcentaje / 100);
            return calcularSubtotal() - descuento;
        } else {
            System.out.println("Porcentaje de descuento inválido (debe estar entre 0 y 50).");
            return calcularSubtotal();
        }
    }

    public double aplicarImpuesto(double totalConDescuento) {
        double impuesto = totalConDescuento * 0.08;
        return totalConDescuento + impuesto;
    }

    public void incrementarCantidad(int valor) {
        if (valor > 0) {
            cantidad += valor;
            System.out.println("Cantidad incrementada. Nueva cantidad: " + cantidad);
        } else {
            System.out.println("Valor inválido para incrementar cantidad.");
        }
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
               "\nDescripción: " + descripcion +
               "\nCantidad: " + cantidad +
               "\nPrecio Unitario: $" + precioUnitario;
    }
}
