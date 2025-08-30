package co.edu.uniquindio.SoporteTecnicoSeveridad;

import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        PriorityQueue<Ticket> mesaAyuda = new PriorityQueue<>(new TicketComparator());

        // Creamos algunos tickets con diferencia de tiempo
        mesaAyuda.add(new Ticket("Servidor caído", Severidad.CRITICA, System.currentTimeMillis()));
        Thread.sleep(10); // para cambiar tiempo de creación
        mesaAyuda.add(new Ticket("Error en login", Severidad.ALTA, System.currentTimeMillis()));
        Thread.sleep(10);
        mesaAyuda.add(new Ticket("Consulta general", Severidad.BAJA, System.currentTimeMillis()));
        Thread.sleep(10);
        mesaAyuda.add(new Ticket("Error intermitente en red", Severidad.CRITICA, System.currentTimeMillis()));
        Thread.sleep(10);
        mesaAyuda.add(new Ticket("Actualización de software", Severidad.MEDIA, System.currentTimeMillis()));

        System.out.println(" Atendiendo tickets en orden de prioridad:");
        while (!mesaAyuda.isEmpty()) {
            System.out.println("Atendido -> " + mesaAyuda.poll());
        }
    }
}