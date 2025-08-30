package co.edu.uniquindio.DeshacerEdicionImagenes;

public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();

        // Aplicar operaciones
        editor.aplicarOperacion(new Operacion("Rotar 90°"));
        editor.aplicarOperacion(new Operacion("Recortar"));
        editor.aplicarOperacion(new Operacion("Ajustar brillo"));
        editor.aplicarOperacion(new Operacion("Agregar filtro sepia"));
        editor.aplicarOperacion(new Operacion("Redimensionar"));

        System.out.println();
        editor.mostrarHistorial();

        // Deshacer 3 veces
        System.out.println("\n Deshacer 3 operaciones:");
        editor.deshacerOperacion();
        editor.deshacerOperacion();
        editor.deshacerOperacion();

        System.out.println();
        editor.mostrarHistorial();
    }
}