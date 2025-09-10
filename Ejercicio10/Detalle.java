package Ejercicio10;

public class Detalle {
    private String nombre;
    private double precioUnitario;
    private int cantidad;

    public Detalle(String nombre, double precioUnitario, int cantidad) {
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    public void sumarCantidad(int extra) {
        this.cantidad += extra;
    }

    public double getSubtotal() {
        return precioUnitario * cantidad;
    }

    @Override
    public String toString() {
        return nombre + " x" + cantidad + " @ $" + precioUnitario + " = $" + getSubtotal();
    }
}

