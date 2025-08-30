package co.edu.uniquindio.FavoritosCursos;

public class Curso {
    private String nombre;

    public Curso(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Curso)) return false;
        Curso curso = (Curso) o;
        return nombre.equals(curso.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}