package co.edu.uniquindio;

import java.util.*;

public class indiceInvertidoSimple {
    private Map<String, TreeSet<Integer>> indice;

    public indiceInvertidoSimple() {
        indice = new HashMap<>();
    }

    public void agregar(String palabra, int pagina) {
        palabra = palabra.toLowerCase();

        indice.putIfAbsent(palabra, new TreeSet<>());

        indice.get(palabra).add(pagina);
    }

    public Set<Integer> consultar(String palabra) {
        palabra = palabra.toLowerCase();
        return indice.getOrDefault(palabra, new TreeSet<>());
    }

    public void mostrarIndice() {
        for (Map.Entry<String, TreeSet<Integer>> entrada : indice.entrySet()) {
            System.out.println(entrada.getKey() + " -> " + entrada.getValue());
        }
    }

    public static void main(String[] args) {
        indiceInvertidoSimple indice = new indiceInvertidoSimple();

        indice.agregar("Java", 3);
        indice.agregar("estructura", 1);
        indice.agregar("Java", 7);
        indice.agregar("colecciones", 2);
        indice.agregar("Java", 1);
        indice.agregar("estructura", 5);
        indice.agregar("colecciones", 2);

        System.out.println("Páginas con 'Java': " + indice.consultar("Java"));
        System.out.println("Páginas con 'colecciones': " + indice.consultar("colecciones"));
        System.out.println("Páginas con 'estructura': " + indice.consultar("estructura"));
        System.out.println("Páginas con 'hashmap': " + indice.consultar("hashmap"));

        System.out.println("\nÍndice completo:");
        indice.mostrarIndice();
    }
}