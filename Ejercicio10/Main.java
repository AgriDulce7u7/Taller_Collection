package Ejercicio10;

public class Main {
    public static void main(String[] args) {
        Factura factura = new Factura();

        // Simulamos orden de escaneo
        factura.agregarProducto("A101", "Leche", 4500, 2);
        factura.agregarProducto("B202", "Pan", 1500, 1);
        factura.agregarProducto("C303", "Huevos", 600, 12);
        factura.agregarProducto("B202", "Pan", 1500, 2); // vuelve a escanear Pan

        factura.imprimirFactura();
    }
}
