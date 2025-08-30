package co.edu.uniquindio.CatalogoLibrosFiltros;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.agregarLibro(new Libro("Cien años de soledad", "Gabriel García Márquez", 1967, "111"));
        biblioteca.agregarLibro(new Libro("El amor en los tiempos del cólera", "Gabriel García Márquez", 1985, "222"));
        biblioteca.agregarLibro(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "333"));
        biblioteca.agregarLibro(new Libro("Rayuela", "Julio Cortázar", 1963, "444"));
        biblioteca.agregarLibro(new Libro("La ciudad y los perros", "Mario Vargas Llosa", 1963, "555"));
        biblioteca.agregarLibro(new Libro("Los detectives salvajes", "Roberto Bolaño", 1998, "666"));
        biblioteca.agregarLibro(new Libro("2666", "Roberto Bolaño", 2004, "777"));

        System.out.println("\n Libros por año ascendente:");
        for (Libro libro : biblioteca.listarPorAnioAscendente()) {
            System.out.println(libro);
        }

        System.out.println("\n Buscar por autor (Gabriel García Márquez):");
        for (Libro libro : biblioteca.buscarPorAutor("Gabriel García Márquez")) {
            System.out.println(libro);
        }

        System.out.println("\n Los 5 más recientes:");
        for (Libro libro : biblioteca.obtenerCincoMasRecientes()) {
            System.out.println(libro);
        }

        System.out.println("\n Eliminar libro ISBN 333:");
        biblioteca.eliminarPorISBN("333");
        for (Libro libro : biblioteca.listarPorAnioAscendente()) {
            System.out.println(libro);
        }
    }
}