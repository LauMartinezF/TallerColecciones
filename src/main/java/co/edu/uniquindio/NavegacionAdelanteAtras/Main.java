package co.edu.uniquindio.NavegacionAdelanteAtras;

public class Main {
    public static void main(String[] args) {
        Navegador navegador = new Navegador();

        navegador.visitar("google.com");
        navegador.visitar("youtube.com");
        navegador.visitar("wikipedia.org");
        navegador.visitar("stackoverflow.com");

        navegador.estado();

        navegador.atras();
        navegador.atras();
        navegador.estado();

        navegador.adelante();
        navegador.estado();

        navegador.visitar("github.com"); // limpiar pila adelante
        navegador.estado();
    }
}