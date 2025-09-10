package Ejercicio12;

import java.util.Hashtable;
import java.util.Map;
import java.util.Comparator;

public class RegistroAccesos {
    private Hashtable<String, Integer> accesos;

    public RegistroAccesos() {
        this.accesos = new Hashtable<>();
    }

    // Incrementar contador de accesos de un usuario
    public void registrarAcceso(String usuario) {
        synchronized (accesos) {
            accesos.put(usuario, accesos.getOrDefault(usuario, 0) + 1);
        }
    }

    // Mostrar los 3 usuarios con más accesos
    public void top3Usuarios() {
        System.out.println("🏆 Top 3 usuarios con más accesos:");

        accesos.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .forEach(entry ->
                        System.out.println(entry.getKey() + " → " + entry.getValue() + " accesos")
                );
    }
}

