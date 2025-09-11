package Ejercicio20;

import java.math.BigDecimal;
import java.util.TreeMap;
import java.util.Map;

public class Peaje {
    private TreeMap<Integer, BigDecimal> tarifas;

    public Peaje() {
        tarifas = new TreeMap<>();
    }

    // Agregar tramo: peso mínimo a la tarifa
    public void agregarTramo(int pesoMinimo, BigDecimal tarifa) {
        tarifas.put(pesoMinimo, tarifa);
    }

    // Obtener tarifa aplicable según el peso del vehículo
    public BigDecimal obtenerTarifa(int pesoVehiculo) {
        Map.Entry<Integer, BigDecimal> tramo = tarifas.floorEntry(pesoVehiculo);
        if (tramo != null) {
            return tramo.getValue();
        } else {
            return BigDecimal.ZERO; // si no hay tramo aplicable
        }
    }

    // Mostrar tabla de tarifas
    public void mostrarTarifas() {
        System.out.println("📋 Tarifas por tramos (peso mínimo → tarifa):");
        for (Map.Entry<Integer, BigDecimal> entry : tarifas.entrySet()) {
            System.out.println(entry.getKey() + " kg → $" + entry.getValue());
        }
    }
}
