package co.edu.uniquindio;

import java.util.*;

public class depuracionCorreos {
    private Set<String> correos = new HashSet<>();
    private Set<String> dominiosVetados = new HashSet<>();

    public void agregarCorreo(String correo) {
        correos.add(correo);
    }

    public void agregarDominioVetado(String dominio) {
        dominiosVetados.add(dominio.toLowerCase());
    }

    public void depurar() {
        System.out.println("Cantidad de correos antes: " + correos.size());

        Iterator<String> it = correos.iterator();
        while (it.hasNext()) {
            String correo = it.next();
            String dominio = correo.substring(correo.indexOf("@") + 1).toLowerCase();

            if (dominiosVetados.contains(dominio)) {
                it.remove();
            }
        }

        System.out.println("Cantidad de correos después: " + correos.size());
    }

    public static void main(String[] args) {
        depuracionCorreos dep = new depuracionCorreos();

        dep.agregarCorreo("juan@gmail.com");
        dep.agregarCorreo("ana@spam.com");
        dep.agregarCorreo("cami@universidad.edu");
        dep.agregarCorreo("luis@spam.com");
        dep.agregarCorreo("sofia@hotmail.com");

        dep.agregarDominioVetado("spam.com");

        dep.depurar();

        System.out.println("Correos válidos: " + dep.correos);
    }
}