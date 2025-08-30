package co.edu.uniquindio;

import java.util.ArrayDeque;

public class procesamientoLotes {
    public static class Lote {
        private String nombre;

        public Lote(String nombre) {
            this.nombre = nombre;
        }

        @Override
        public String toString() {
            return nombre;
        }
    }

    private ArrayDeque<Lote> cola = new ArrayDeque<>();

    public void agregarLote(Lote lote) {
        cola.addLast(lote);
    }

    public void agregarLoteUrgente(Lote lote) {
        cola.addFirst(lote);
    }

    public void procesar() {
        System.out.println("🔽 Procesamiento de lotes:");
        while (!cola.isEmpty()) {
            Lote lote = cola.pollFirst(); // siempre desde el inicio
            System.out.println("Procesando -> " + lote);
        }
    }

    public static void main(String[] args) {
        procesamientoLotes sistema = new procesamientoLotes();

        sistema.agregarLote(new Lote("Lote A"));
        sistema.agregarLote(new Lote("Lote B"));
        sistema.agregarLoteUrgente(new Lote("Lote Urgente 1"));
        sistema.agregarLote(new Lote("Lote C"));
        sistema.agregarLoteUrgente(new Lote("Lote Urgente 2"));

        sistema.procesar();
    }
}