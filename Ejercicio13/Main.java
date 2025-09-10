package Ejercicio13;

public class Main {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(3);

        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");
        System.out.println("Inicial: " + cache);

        // Accedemos a la clave 1 → se promueve como "más reciente"
        cache.get(1);

        // Insertamos nueva clave 4 → se elimina la más antigua (clave 2)
        cache.put(4, "D");

        System.out.println("Final: " + cache);
    }
}
