package Ejercicio15;

public class Deportista {
    private String nombre;
    private String apellido;
    private int puntaje;

    public Deportista(String nombre, String apellido, int puntaje) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.puntaje = puntaje;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public String getApellido() {
        return apellido;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return apellido + ", " + nombre + " → " + puntaje + " pts";
    }
}
