package co.edu.uniquindio.TurnosLaboratorio;

public class Main {
    public static void main(String[] args) {
        TurnosLaboratorio laboratorio = new TurnosLaboratorio();

        // Turnos normales
        laboratorio.agregarTurnoNormal("Laura");
        laboratorio.agregarTurnoNormal("Carlos");
        laboratorio.agregarTurnoNormal("Ana");

        // Turno preferencial
        laboratorio.agregarTurnoPreferencial("Esteban (Reservado)");

        System.out.println(" Estado actual de la cola:");
        laboratorio.mostrarCola();

        System.out.println("\n Atendiendo estudiantes:");
        System.out.println("Atendido: " + laboratorio.atenderTurno());
        System.out.println("Atendido: " + laboratorio.atenderTurno());

        System.out.println("\n Cola después de atender:");
        laboratorio.mostrarCola();
    }
}