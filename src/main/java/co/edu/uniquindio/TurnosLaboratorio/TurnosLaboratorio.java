package co.edu.uniquindio.TurnosLaboratorio;

import java.util.LinkedList;

public class TurnosLaboratorio {
    private LinkedList<String> cola = new LinkedList<>();

    // Agregar turno normal (al final de la cola)
    public void agregarTurnoNormal(String estudiante) {
        cola.addLast(estudiante);
    }

    // Agregar turno preferencial (al inicio de la cola)
    public void agregarTurnoPreferencial(String estudiante) {
        cola.addFirst(estudiante);
    }

    // Atender siguiente (sacar de la cabeza de la cola)
    public String atenderTurno() {
        if (!cola.isEmpty()) {
            return cola.pollFirst(); // devuelve y elimina
        }
        return "No hay estudiantes en la cola.";
    }

    // Ver estado de la cola
    public void mostrarCola() {
        if (cola.isEmpty()) {
            System.out.println("Cola vacía.");
        } else {
            for (String estudiante : cola) {
                System.out.println(estudiante);
            }
        }
    }
}