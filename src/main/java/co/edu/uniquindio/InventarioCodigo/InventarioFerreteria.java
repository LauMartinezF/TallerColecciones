package co.edu.uniquindio.InventarioCodigo;

import java.util.HashMap;
import java.util.Map;

public class InventarioFerreteria {
    private HashMap<String, Producto> inventario;

    public InventarioFerreteria() {
        inventario = new HashMap<>();
    }

    // Agregar producto
    public void agregarProducto(Producto producto) {
        inventario.put(producto.getCodigo(), producto);
    }

    // Actualizar stock
    public void actualizarStock(String codigo, int nuevoStock) {
        Producto p = inventario.get(codigo);
        if (p != null) {
            p.setStock(nuevoStock);
        } else {
            System.out.println("Producto con código " + codigo + " no encontrado.");
        }
    }

    // Consultar precio por código
    public void consultarPrecio(String codigo) {
        Producto p = inventario.get(codigo);
        if (p != null) {
            System.out.println("El precio del producto " + p.getNombre() + " es $" + p.getPrecio());
        } else {
            System.out.println("Producto con código " + codigo + " no encontrado.");
        }
    }

    // Listar faltantes (stock = 0)
    public void listarFaltantes() {
        System.out.println("Productos sin stock:");
        for (Map.Entry<String, Producto> entry : inventario.entrySet()) {
            if (entry.getValue().getStock() == 0) {
                System.out.println(entry.getValue());
            }
        }
    }

    // Mostrar todo el inventario
    public void mostrarInventario() {
        System.out.println("Inventario completo:");
        for (Producto p : inventario.values()) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) {
        InventarioFerreteria ferreteria = new InventarioFerreteria();

        // Agregar productos
        ferreteria.agregarProducto(new Producto("A1", "Martillo", 25000, 5));
        ferreteria.agregarProducto(new Producto("B2", "Destornillador", 10000, 0));
        ferreteria.agregarProducto(new Producto("C3", "Taladro", 180000, 2));

        // Mostrar inventario
        ferreteria.mostrarInventario();

        // Consultar precio
        ferreteria.consultarPrecio("C3");

        // Actualizar stock
        ferreteria.actualizarStock("B2", 10);
        ferreteria.mostrarInventario();

        // Listar faltantes
        ferreteria.listarFaltantes();
    }
}
