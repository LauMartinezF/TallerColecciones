package co.edu.uniquindio;

import java.util.*;

public class conteoConcurrenteSimple {
    private Hashtable<String, Integer> accesos = new Hashtable<>();

    public void registrarAcceso(String usuario) {
        accesos.merge(usuario, 1, Integer::sum);
    }

    public List<Map.Entry<String, Integer>> topUsuarios(int n) {
        List<Map.Entry<String, Integer>> lista = new ArrayList<>(accesos.entrySet());
        lista.sort((a, b) -> b.getValue().compareTo(a.getValue())); // orden descendente por valor
        return lista.subList(0, Math.min(n, lista.size()));
    }

    public static void main(String[] args) {
        conteoConcurrenteSimple conteo = new conteoConcurrenteSimple();

        conteo.registrarAcceso("cami");
        conteo.registrarAcceso("cami");
        conteo.registrarAcceso("ana");
        conteo.registrarAcceso("juan");
        conteo.registrarAcceso("cami");
        conteo.registrarAcceso("ana");

        System.out.println("Top 3 usuarios con más accesos:");
        conteo.topUsuarios(3).forEach(entry ->
                System.out.println(entry.getKey() + " -> " + entry.getValue())
        );
    }
}