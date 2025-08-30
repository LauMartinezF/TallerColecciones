package co.edu.uniquindio.FacturaOrdenEscaneo;

import java.util.LinkedHashMap;
import java.util.Map;

public class FacturaSupermercado {
    private LinkedHashMap<String, Detalle> factura = new LinkedHashMap<>();
    private static final double IVA = 0.19; // 19% IVA

    // Escanear producto
    public void escanearProducto(String codigo, String nombre, double precioUnitario) {
        if (factura.containsKey(codigo)) {
            factura.get(codigo).agregarCantidad(1);
        } else {
            factura.put(codigo, new Detalle(nombre, 1, precioUnitario));
        }
    }

    // Imprimir factura
    public void imprimirFactura() {
        double subtotal = 0;
        System.out.println("---- FACTURA ----");
        for (Map.Entry<String, Detalle> entry : factura.entrySet()) {
            Detalle d = entry.getValue();
            System.out.println(d);
            subtotal += d.getSubtotal();
        }
        double iva = subtotal * IVA;
        double total = subtotal + iva;
        System.out.println("-----------------");
        System.out.println("Subtotal: " + subtotal);
        System.out.println("IVA (19%): " + iva);
        System.out.println("TOTAL: " + total);
    }

    public static void main(String[] args) {
        FacturaSupermercado factura = new FacturaSupermercado();

        // Escaneo en orden
        factura.escanearProducto("A01", "Leche", 3000);
        factura.escanearProducto("B02", "Pan", 2500);
        factura.escanearProducto("A01", "Leche", 3000); // ya existe, suma cantidad
        factura.escanearProducto("C03", "Huevos", 12000);
        factura.escanearProducto("B02", "Pan", 2500); // suma cantidad

        factura.imprimirFactura();
    }
}