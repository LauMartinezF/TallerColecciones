package co.edu.uniquindio.FavoritosCursos;

import java.util.Set;

public class FavoritosPlataforma {
    public static void main(String[] args) {
            Set<Curso> favoritos = new LinkedHashSet<>();

        // Agregar cursos a favoritos
        favoritos.add(new Curso("Java Básico"));
        favoritos.add(new Curso("Estructuras de Datos"));
        favoritos.add(new Curso("Bases de Datos"));
        favoritos.add(new Curso("Java Básico")); // Duplicado, no se agrega

        System.out.println("Favoritos iniciales:");
        mostrar(favoritos);

        // Eliminar un curso
        favoritos.remove(new Curso("Estructuras de Datos"));

        // Insertar uno nuevo
        favoritos.add(new Curso("Programación Funcional"));

        // Volver a agregar el eliminado (queda al final)
        favoritos.add(new Curso("Estructuras de Datos"));

        System.out.println("\nFavoritos después de modificaciones:");
        mostrar(favoritos);
    }

    private static void mostrar(Set<Curso> favoritos) {
        for (Curso c : favoritos) {
            System.out.println(" - " + c);
        }
    }
}