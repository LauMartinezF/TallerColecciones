package co.edu.uniquindio;

import java.time.LocalDate;
import java.util.*;

public class agendaAcademicaFecha {

    private TreeMap<LocalDate, List<Actividad>> agenda = new TreeMap<>();

    public static class Actividad {
        private String nombre;

        public Actividad(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }

        @Override
        public String toString() {
            return nombre;
        }
    }

    public void agregarActividad(LocalDate fecha, Actividad actividad) {
        agenda.computeIfAbsent(fecha, f -> new ArrayList<>()).add(actividad);
    }

    public Map.Entry<LocalDate, List<Actividad>> obtenerProxima() {
        LocalDate hoy = LocalDate.now();
        LocalDate clave = agenda.ceilingKey(hoy);
        return clave != null ? Map.entry(clave, agenda.get(clave)) : null;
    }

    public SortedMap<LocalDate, List<Actividad>> reporte(LocalDate inicio, LocalDate fin) {
        return agenda.subMap(inicio, true, fin, true);
    }

    public static void main(String[] args) {
        agendaAcademicaFecha agenda = new agendaAcademicaFecha();

        agenda.agregarActividad(LocalDate.of(2025, 8, 28), new Actividad("Examen Estructuras de Datos"));
        agenda.agregarActividad(LocalDate.of(2025, 8, 29), new Actividad("Entrega Proyecto Infraestructura"));
        agenda.agregarActividad(LocalDate.of(2025, 9, 2), new Actividad("Reunión con profesor"));

        System.out.println("Próxima actividad:");
        Map.Entry<LocalDate, List<Actividad>> proxima = agenda.obtenerProxima();
        if (proxima != null) {
            System.out.println(proxima.getKey() + " -> " + proxima.getValue());
        }

        System.out.println("\nReporte entre 2025-08-28 y 2025-09-01:");
        SortedMap<LocalDate, List<Actividad>> reporte = agenda.reporte(
                LocalDate.of(2025, 8, 28),
                LocalDate.of(2025, 9, 1)
        );
        reporte.forEach((fecha, actividades) -> System.out.println(fecha + " -> " + actividades));
    }
}