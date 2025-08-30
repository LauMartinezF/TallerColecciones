package co.edu.uniquindio;

import java.math.BigDecimal;
import java.util.Map;
import java.util.TreeMap;

public class tarifasTramos {
    private TreeMap<Integer, BigDecimal> tarifas;

    public tarifasTramos() {
        tarifas = new TreeMap<>();
    }

    public void agregarTramo(int limitePeso, BigDecimal tarifa) {
        tarifas.put(limitePeso, tarifa);
    }

    public BigDecimal obtenerTarifa(int pesoVehiculo) {
        Map.Entry<Integer, BigDecimal> entry = tarifas.floorEntry(pesoVehiculo);
        if (entry != null) {
            return entry.getValue();
        } else {
            return tarifas.firstEntry().getValue();
        }
    }

    public void mostrarTarifas() {
        System.out.println("Tarifas por tramos:");
        for (Map.Entry<Integer, BigDecimal> e : tarifas.entrySet()) {
            System.out.println("≤ " + e.getKey() + " kg -> $" + e.getValue());
        }
    }

    public static void main(String[] args) {
        tarifasTramos peaje = new tarifasTramos();

        peaje.agregarTramo(1000, new BigDecimal("5000"));
        peaje.agregarTramo(2000, new BigDecimal("8000"));
        peaje.agregarTramo(3000, new BigDecimal("12000"));
        peaje.agregarTramo(5000, new BigDecimal("20000"));

        peaje.mostrarTarifas();

        int[] vehiculos = {900, 1500, 2800, 3500, 6000};
        for (int peso : vehiculos) {
            System.out.println("Vehículo " + peso + " kg -> Tarifa $" + peaje.obtenerTarifa(peso));
        }
    }
}