package Ejercicio18;

import java.util.LinkedList;
import java.util.ListIterator;

public class ListaReproduccion {
    private LinkedList<Cancion> canciones;
    private ListIterator<Cancion> cursor;
    private Cancion actual;

    public ListaReproduccion() {
        canciones = new LinkedList<>();
        cursor = canciones.listIterator();
    }

    // Agregar canción al final
    public void agregarCancion(Cancion c) {
        canciones.add(c);
        if (actual == null) {
            cursor = canciones.listIterator();
            if (cursor.hasNext()) actual = cursor.next();
        }
    }

    // Avanzar a la siguiente canción
    public void siguiente() {
        if (cursor.hasNext()) {
            actual = cursor.next();
        } else {
            System.out.println("🚫 Ya estás en la última canción.");
        }
    }

    // Retroceder a la canción anterior
    public void anterior() {
        if (cursor.hasPrevious()) {
            actual = cursor.previous();
        } else {
            System.out.println("🚫 Ya estás en la primera canción.");
        }
    }

    // Reordenar canción: mover de una posición a otra
    public void mover(int origen, int destino) {
        if (origen < 0 || origen >= canciones.size() || destino < 0 || destino >= canciones.size()) {
            System.out.println("⚠️ Posiciones inválidas");
            return;
        }
        Cancion c = canciones.remove(origen);
        canciones.add(destino, c);
        cursor = canciones.listIterator();
        while (cursor.hasNext()) {
            Cancion temp = cursor.next();
            if (temp == actual) break;
        }
    }

    public void mostrarLista() {
        System.out.println("🎵 Lista de reproducción:");
        for (int i = 0; i < canciones.size(); i++) {
            String marcador = (canciones.get(i) == actual) ? "👉 " : "   ";
            System.out.println(marcador + i + ". " + canciones.get(i));
        }
    }
}
