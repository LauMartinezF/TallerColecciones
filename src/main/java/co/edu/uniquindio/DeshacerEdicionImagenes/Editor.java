package co.edu.uniquindio.DeshacerEdicionImagenes;

import java.util.Stack;

public class Editor {
    private Stack<Operacion> historial = new Stack<>();

    // Aplicar nueva operación
    public void aplicarOperacion(Operacion op) {
        historial.push(op);
        System.out.println(" Se aplicó " + op);
    }

    // Deshacer última operación
    public void deshacerOperacion() {
        if (!historial.isEmpty()) {
            Operacion op = historial.pop();
            System.out.println(" Se deshizo " + op);
        } else {
            System.out.println(" No hay operaciones para deshacer.");
        }
    }

    // Mostrar historial actual
    public void mostrarHistorial() {
        if (historial.isEmpty()) {
            System.out.println(" Historial vacío.");
        } else {
            System.out.println(" Historial actual:");
            for (Operacion op : historial) {
                System.out.println("   - " + op);
            }
        }
    }
}