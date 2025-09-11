package Ejercicio17;

import java.util.ArrayDeque;

public class ProcesadorLotes {
    public static void main(String[] args) {
        ArrayDeque<Lote> cola = new ArrayDeque<>();

        // Lotes normales
        cola.addLast(new Lote("Lote 1"));
        cola.addLast(new Lote("Lote 2"));
        cola.addLast(new Lote("Lote 3"));

        // Inyección de urgente al inicio
        cola.addFirst(new Lote("Urgente A"));
        cola.addFirst(new Lote("Urgente B"));

        // Otro lote normal al final
        cola.addLast(new Lote("Lote 4"));

        // Mostrar orden de ejecución a tiempo real
        System.out.println("=== Orden de ejecución ===");
        while (!cola.isEmpty()) {
            Lote lote = cola.pollFirst(); // obtiene y elimina del frente
            System.out.println("Procesando → " + lote);
        }
    }
}
