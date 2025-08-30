package co.edu.uniquindio.SoporteTecnicoSeveridad;

public class Ticket {
    private String descripcion;
    private Severidad severidad;
    private long fechaCreacion; // milisegundos desde epoch

    public Ticket(String descripcion, Severidad severidad, long fechaCreacion) {
        this.descripcion = descripcion;
        this.severidad = severidad;
        this.fechaCreacion = fechaCreacion;
    }

    public String getDescripcion() { return descripcion; }
    public Severidad getSeveridad() { return severidad; }
    public long getFechaCreacion() { return fechaCreacion; }

    @Override
    public String toString() {
        return "[" + severidad + "] " + descripcion + " (fecha=" + fechaCreacion + ")";
    }
}