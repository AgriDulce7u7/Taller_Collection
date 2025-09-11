package Ejercicio19;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;

public class IndiceInvertido {
    private Map<String, TreeSet<Integer>> indice;

    public IndiceInvertido() {
        indice = new HashMap<>();
    }

    // Agregar ocurrencia: palabra en una página
    public void agregar(String palabra, int pagina) {
        indice.putIfAbsent(palabra, new TreeSet<>());
        indice.get(palabra).add(pagina);
    }

    // Consultar páginas donde aparece la palabra
    public TreeSet<Integer> consultar(String palabra) {
        return indice.getOrDefault(palabra, new TreeSet<>());
    }

    // Mostrar todo el índice
    public void mostrarIndice() {
        System.out.println("📖 Índice invertido:");
        for (Map.Entry<String, TreeSet<Integer>> entry : indice.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}
