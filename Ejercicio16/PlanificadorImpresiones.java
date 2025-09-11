package Ejercicio16;

import java.util.Comparator;
import java.util.PriorityQueue;

public class PlanificadorImpresiones {
    public static void main(String[] args) {
        // Comparator: primero por tamaño, luego por orden de llegada
        Comparator<Trabajo> cmp = Comparator
                .comparingInt(Trabajo::getTamano)
                .thenComparingLong(Trabajo::getOrdenLlegada);

        PriorityQueue<Trabajo> cola = new PriorityQueue<>(cmp);

        // Enviar trabajos a la cola
        cola.add(new Trabajo("Informe A", 15));
        cola.add(new Trabajo("Factura 1", 3));
        cola.add(new Trabajo("Manual Técnico", 50));
        cola.add(new Trabajo("Factura 2", 3));
        cola.add(new Trabajo("Presentación", 20));

        // Simular atención en orden óptimo
        System.out.println("=== Plan de impresión ===");
        while (!cola.isEmpty()) {
            Trabajo t = cola.poll(); // obtiene y elimina el de mayor prioridad
            System.out.println("Imprimiendo → " + t);
        }
    }
}
