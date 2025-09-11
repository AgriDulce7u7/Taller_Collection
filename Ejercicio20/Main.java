package Ejercicio20;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Peaje peaje = new Peaje();

        // Definimos tramos (peso mínimo → tarifa)
        peaje.agregarTramo(0, new BigDecimal("5000"));   // hasta <1000 kg
        peaje.agregarTramo(1000, new BigDecimal("10000")); // 1000–1999
        peaje.agregarTramo(2000, new BigDecimal("20000")); // 2000–2999
        peaje.agregarTramo(3000, new BigDecimal("35000")); // 3000 en adelante

        // Mostrar tabla de tarifas
        peaje.mostrarTarifas();

        // Consultar tarifas para distintos vehículos
        int[] pesos = {800, 1500, 2500, 4000};
        System.out.println("\n🚙 Consultas de tarifas:");
        for (int peso : pesos) {
            System.out.println("Vehículo " + peso + " kg → $" + peaje.obtenerTarifa(peso));
        }
    }
}
