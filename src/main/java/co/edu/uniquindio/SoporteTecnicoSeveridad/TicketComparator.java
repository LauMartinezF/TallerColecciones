package co.edu.uniquindio.SoporteTecnicoSeveridad;

import java.util.Comparator;

public class TicketComparator implements Comparator<Ticket> {
    @Override
    public int compare(Ticket t1, Ticket t2) {
        // 1. Ordenar por severidad (mayor prioridad primero)
        int cmp = Integer.compare(t2.getSeveridad().getPrioridad(), t1.getSeveridad().getPrioridad());
        if (cmp != 0) return cmp;

        // 2. Si tienen misma severidad, ordenar por fecha (más antiguo primero)
        return Long.compare(t1.getFechaCreacion(), t2.getFechaCreacion());
    }
}
