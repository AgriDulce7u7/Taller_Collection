package Ejercicio16;

public class Trabajo {
    private static long contadorGlobal = 0; // Para marcar el orden de llegada

    private final String nombre;
    private final int tamano;  // tamaño de páginas
    private final long ordenLlegada;

    public Trabajo(String nombre, int tamano) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.ordenLlegada = contadorGlobal++;
    }

    public int getTamano() {
        return tamano;
    }

    public long getOrdenLlegada() {
        return ordenLlegada;
    }

    @Override
    public String toString() {
        return nombre + " (" + tamano + " páginas)";
    }
}
