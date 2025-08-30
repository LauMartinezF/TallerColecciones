package co.edu.uniquindio.ControlAccesoHuella;

import java.util.HashSet;

public class ControlAccesoHuella {
    public static void main(String[] args) {
        // Conjunto para almacenar IDs únicos de huellas
        HashSet<String> huellas = new HashSet<>();

        // Intentos de registro
        registrarHuella(huellas, "ID001");
        registrarHuella(huellas, "ID002");
        registrarHuella(huellas, "ID001"); // Duplicado
        registrarHuella(huellas, "ID003");
        registrarHuella(huellas, "ID002"); // Duplicado

        // Mostrar tamaño final
        System.out.println("\nNúmero total de huellas registradas: " + huellas.size());

        // Mostrar todas las huellas registradas
        System.out.println("Huellas registradas: " + huellas);
    }

    // Método para registrar huella
    public static void registrarHuella(HashSet<String> huellas, String id) {
        if (huellas.add(id)) {
            System.out.println(" Huella " + id + " registrada correctamente.");
        } else {
            System.out.println(" Huella " + id + " ya existe. Registro rechazado.");
        }
    }
}