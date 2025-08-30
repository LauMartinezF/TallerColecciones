package co.edu.uniquindio;

import java.util.*;

public class rankingDeportistas {
    public static class Deportista {
        private String nombre;
        private String apellido;
        private int puntaje;

        public Deportista(String nombre, String apellido, int puntaje) {
            this.nombre = nombre;
            this.apellido = apellido;
            this.puntaje = puntaje;
        }

        public String getNombre() { return nombre; }
        public String getApellido() { return apellido; }
        public int getPuntaje() { return puntaje; }

        @Override
        public String toString() {
            return apellido + ", " + nombre + " (" + puntaje + ")";
        }
    }

    private TreeSet<Deportista> ranking;

    public rankingDeportistas() {
        this.ranking = new TreeSet<>(
                Comparator.comparingInt(Deportista::getPuntaje).reversed()
                        .thenComparing(Deportista::getApellido)
                        .thenComparing(Deportista::getNombre)
        );
    }

    public void agregarDeportista(Deportista d) {
        ranking.add(d);
    }

    public List<Deportista> topN(int n) {
        List<Deportista> lista = new ArrayList<>();
        int count = 0;
        for (Deportista d : ranking) {
            if (count++ >= n) break;
            lista.add(d);
        }
        return lista;
    }

    public static void main(String[] args) {
        rankingDeportistas r = new rankingDeportistas();

        r.agregarDeportista(new Deportista("Ana", "Gomez", 95));
        r.agregarDeportista(new Deportista("Luis", "Perez", 88));
        r.agregarDeportista(new Deportista("Cami", "Rosero", 95));
        r.agregarDeportista(new Deportista("Juan", "Alvarez", 88));
        r.agregarDeportista(new Deportista("Maria", "Zapata", 100));
        r.agregarDeportista(new Deportista("Pedro", "Gomez", 95));
        r.agregarDeportista(new Deportista("Laura", "Perez", 70));
        r.agregarDeportista(new Deportista("Diego", "Castro", 88));
        r.agregarDeportista(new Deportista("Andres", "Rosero", 95));
        r.agregarDeportista(new Deportista("Valeria", "Mora", 80));
        r.agregarDeportista(new Deportista("Sofia", "Zapata", 100));

        System.out.println(" Ranking Top 10:");
        r.topN(10).forEach(System.out::println);
    }
}