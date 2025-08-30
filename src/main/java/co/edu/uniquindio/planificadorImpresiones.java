package co.edu.uniquindio;

import java.util.*;

public class planificadorImpresiones {
    public static class Trabajo {
        private static long contadorGlobal = 0;

        private String nombre;
        private int tamanio;
        private long ordenLlegada;

        public Trabajo(String nombre, int tamanio) {
            this.nombre = nombre;
            this.tamanio = tamanio;
            this.ordenLlegada = contadorGlobal++;
        }

        public String getNombre() { return nombre; }
        public int getTamanio() { return tamanio; }
        public long getOrdenLlegada() { return ordenLlegada; }

        @Override
        public String toString() {
            return nombre + " (" + tamanio + " páginas, llegada " + ordenLlegada + ")";
        }
    }

    private PriorityQueue<Trabajo> cola;

    public planificadorImpresiones() {
        this.cola = new PriorityQueue<>(
                Comparator.comparingInt(Trabajo::getTamanio)
                        .thenComparingLong(Trabajo::getOrdenLlegada)
        );
    }

    public void agregarTrabajo(Trabajo t) {
        cola.add(t);
    }

    public void procesarTrabajos() {
        while (!cola.isEmpty()) {
            Trabajo t = cola.poll();
            System.out.println("Imprimiendo -> " + t);
        }
    }

    public static void main(String[] args) {
        planificadorImpresiones planificador = new planificadorImpresiones();

        planificador.agregarTrabajo(new Trabajo("Informe Finanzas", 20));
        planificador.agregarTrabajo(new Trabajo("Contrato Cliente", 5));
        planificador.agregarTrabajo(new Trabajo("Presentación", 10));
        planificador.agregarTrabajo(new Trabajo("Factura", 5));
        planificador.agregarTrabajo(new Trabajo("Manual Usuario", 50));

        System.out.println(" Procesando trabajos en orden óptimo:");
        planificador.procesarTrabajos();
    }
}