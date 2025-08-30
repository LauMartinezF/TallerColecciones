package co.edu.uniquindio;

import java.util.LinkedHashMap;
import java.util.Map;

public class cacheLruMini<K, V> extends LinkedHashMap<K, V> {
    private final int capacidadMaxima;

    public cacheLruMini(int capacidadMaxima) {
        super(capacidadMaxima, 0.75f, true);
        this.capacidadMaxima = capacidadMaxima;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacidadMaxima;
    }

    public static void main(String[] args) {
        cacheLruMini<Integer, String> cache = new cacheLruMini<>(3);

        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        System.out.println("Cache inicial: " + cache);

        cache.get(1);

        cache.put(4, "D");
        System.out.println("Cache después de acceso a 1 y agregar 4: " + cache);

        cache.get(3);

        cache.put(5, "E");
        System.out.println("Cache final: " + cache);
    }
}
