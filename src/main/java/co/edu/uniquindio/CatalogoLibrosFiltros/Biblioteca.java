package co.edu.uniquindio.CatalogoLibrosFiltros;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Biblioteca {
    private ArrayList<Libro> libros = new ArrayList<>();

    // Agregar libro
    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    // Eliminar por ISBN
    public boolean eliminarPorISBN(String isbn) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getIsbn().equals(isbn)) {
                libros.remove(i);
                return true;
            }
        }
        return false;
    }

    // Buscar libros por autor
    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> encontrados = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                encontrados.add(libro);
            }
        }
        return encontrados;
    }

    // Listar por año ascendente
    public List<Libro> listarPorAnioAscendente() {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(new Comparator<Libro>() {
            @Override
            public int compare(Libro l1, Libro l2) {
                return Integer.compare(l1.getAnio(), l2.getAnio());
            }
        });
        return copia;
    }

    // Obtener los 5 más recientes
    public List<Libro> obtenerCincoMasRecientes() {
        List<Libro> copia = new ArrayList<>(libros);
        copia.sort(new Comparator<Libro>() {
            @Override
            public int compare(Libro l1, Libro l2) {
                return Integer.compare(l2.getAnio(), l1.getAnio());
            }
        });
        if (copia.size() > 5) {
            return copia.subList(0, 5);
        } else {
            return copia;
        }
    }
}
