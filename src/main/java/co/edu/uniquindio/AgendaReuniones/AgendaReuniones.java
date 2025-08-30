package co.edu.uniquindio.AgendaReuniones;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.NavigableSet;
import java.util.TreeSet;

public class AgendaReuniones {
    public static void main(String[] args) {
        TreeSet<Reunion> agenda = new TreeSet<>();

        // Agregamos reuniones
        agenda.add(new Reunion(LocalDateTime.of(2025, Month.AUGUST, 29, 10, 0), "Reunión de proyecto"));
        agenda.add(new Reunion(LocalDateTime.of(2025, Month.SEPTEMBER, 1, 15, 30), "Presentación de avances"));
        agenda.add(new Reunion(LocalDateTime.of(2025, Month.AUGUST, 29, 8, 0), "Revisión de informes"));
        agenda.add(new Reunion(LocalDateTime.of(2025, Month.SEPTEMBER, 10, 9, 0), "Plan estratégico"));

        System.out.println(" Reuniones en orden cronológico:");
        agenda.forEach(System.out::println);

        // Obtener la primera reunión (la más próxima)
        System.out.println("\n Primera reunión: " + agenda.first());

        // Obtener la última reunión (la más lejana)
        System.out.println(" Última reunión: " + agenda.last());

        // Subrango: desde hoy hasta fin de mes
        LocalDateTime hoy = LocalDateTime.of(2025, Month.AUGUST, 29, 0, 0);
        LocalDateTime finMes = LocalDateTime.of(2025, Month.AUGUST, 31, 23, 59);

        NavigableSet<Reunion> rango = agenda.subSet(
                new Reunion(hoy, ""),
                true,
                new Reunion(finMes, ""),
                true
        );

        System.out.println("\n Reuniones de hoy hasta fin de mes:");
        rango.forEach(System.out::println);
    }
}