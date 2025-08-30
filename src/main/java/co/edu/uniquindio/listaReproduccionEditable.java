package co.edu.uniquindio;

import java.util.LinkedList;
import java.util.ListIterator;

public class listaReproduccionEditable {
    public static class Cancion {
        private String titulo;
        private String artista;

        public Cancion(String titulo, String artista) {
            this.titulo = titulo;
            this.artista = artista;
        }

        @Override
        public String toString() {
            return "\"" + titulo + "\" de " + artista;
        }
    }

    private LinkedList<Cancion> playlist = new LinkedList<>();
    private ListIterator<Cancion> cursor = playlist.listIterator();
    private Cancion actual = null;

    public void agregarCancion(Cancion c) {
        playlist.add(c);
        if (playlist.size() == 1) {
            cursor = playlist.listIterator();
            if (cursor.hasNext()) {
                actual = cursor.next();
            }
        }
    }

    public Cancion siguiente() {
        if (cursor.hasNext()) {
            actual = cursor.next();
        } else {
            System.out.println(" Fin de la lista.");
        }
        return actual;
    }

    public Cancion anterior() {
        if (cursor.hasPrevious()) {
            actual = cursor.previous();
        } else {
            System.out.println(" Inicio de la lista.");
        }
        return actual;
    }

    public void moverCancion(int origen, int destino) {
        if (origen < 0 || origen >= playlist.size() || destino < 0 || destino >= playlist.size()) {
            System.out.println(" Posiciones inválidas.");
            return;
        }
        Cancion c = playlist.remove(origen);
        playlist.add(destino, c);
        System.out.println(" Movida " + c + " de " + origen + " a " + destino);
        resetCursor();
    }

    private void resetCursor() {
        int idx = playlist.indexOf(actual);
        cursor = playlist.listIterator(idx >= 0 ? idx : 0);
        if (cursor.hasNext()) {
            actual = cursor.next();
        }
    }

    public void mostrarPlaylist() {
        System.out.println(" Playlist:");
        int i = 0;
        for (Cancion c : playlist) {
            System.out.println(" " + (i++) + ". " + c + (c.equals(actual) ? "  actual" : ""));
        }
    }

    public static void main(String[] args) {
        listaReproduccionEditable lista = new listaReproduccionEditable();

        lista.agregarCancion(new Cancion("Imagine", "John Lennon"));
        lista.agregarCancion(new Cancion("Bohemian Rhapsody", "Queen"));
        lista.agregarCancion(new Cancion("Billie Jean", "Michael Jackson"));
        lista.agregarCancion(new Cancion("Smells Like Teen Spirit", "Nirvana"));

        lista.mostrarPlaylist();

        System.out.println("\n Reproduciendo siguiente: " + lista.siguiente());
        System.out.println(" Reproduciendo siguiente: " + lista.siguiente());
        System.out.println(" Retrocediendo: " + lista.anterior());

        System.out.println("\n🔧 Reordenando:");
        lista.moverCancion(3, 1);
        lista.mostrarPlaylist();
    }
}