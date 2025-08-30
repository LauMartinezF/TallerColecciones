package co.edu.uniquindio.NavegacionAdelanteAtras;

import java.util.ArrayDeque;

public class Navegador {
    private ArrayDeque<String> pilaAtras = new ArrayDeque<>();
    private ArrayDeque<String> pilaAdelante = new ArrayDeque<>();
    private String paginaActual = null;

    // Visitar nueva página
    public void visitar(String url) {
        if (paginaActual != null) {
            pilaAtras.push(paginaActual);
        }
        paginaActual = url;
        pilaAdelante.clear(); // visitar nueva página limpia "adelante"
        System.out.println(" Visitando: " + paginaActual);
    }

    // Ir atrás
    public void atras() {
        if (!pilaAtras.isEmpty()) {
            pilaAdelante.push(paginaActual);
            paginaActual = pilaAtras.pop();
            System.out.println(" Atrás: " + paginaActual);
        } else {
            System.out.println("️ No hay páginas atrás.");
        }
    }

    // Ir adelante
    public void adelante() {
        if (!pilaAdelante.isEmpty()) {
            pilaAtras.push(paginaActual);
            paginaActual = pilaAdelante.pop();
            System.out.println(" Adelante: " + paginaActual);
        } else {
            System.out.println(" No hay páginas adelante.");
        }
    }

    // Mostrar estado
    public void estado() {
        System.out.println("\n Estado del navegador:");
        System.out.println("Página actual: " + paginaActual);
        System.out.println("Atrás: " + pilaAtras);
        System.out.println("Adelante: " + pilaAdelante);
        System.out.println();
    }
}