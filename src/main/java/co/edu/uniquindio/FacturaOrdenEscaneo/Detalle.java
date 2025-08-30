package co.edu.uniquindio.FacturaOrdenEscaneo;

public class Detalle {
    String nombre;
    int cantidad;
    double precioUnitario;

    public Detalle(String nombre, int cantidad, double precioUnitario) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public void agregarCantidad(int c) {
        this.cantidad += c;
    }

    public double getSubtotal() {
        return cantidad * precioUnitario;
    }

    @Override
    public String toString() {
        return nombre + " x" + cantidad + " @ " + precioUnitario + " = " + getSubtotal();
    }
}