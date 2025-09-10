package Ejercicio10;

import java.util.LinkedHashMap;
import java.util.Map;

public class Factura {
    private LinkedHashMap<String, Detalle> items;
    private static final double IVA = 0.19; // 19%

    public Factura() {
        this.items = new LinkedHashMap<>();
    }

    // Agregar producto en orden de escaneo
    public void agregarProducto(String codigo, String nombre, double precioUnitario, int cantidad) {
        if (items.containsKey(codigo)) {
            // si ya existe el producto, solo sumamos cantidad
            items.get(codigo).sumarCantidad(cantidad);
        } else {
            items.put(codigo, new Detalle(nombre, precioUnitario, cantidad));
        }
    }

    // Imprimir factura
    public void imprimirFactura() {
        double subtotal = 0;

        System.out.println("🧾 FACTURA DE COMPRA");
        System.out.println("----------------------------");

        for (Map.Entry<String, Detalle> entry : items.entrySet()) {
            System.out.println(entry.getValue());
            subtotal += entry.getValue().getSubtotal();
        }

        double iva = subtotal * IVA;
        double total = subtotal + iva;

        System.out.println("----------------------------");
        System.out.printf("Subtotal: $%.2f%n", subtotal);
        System.out.printf("IVA (19%%): $%.2f%n", iva);
        System.out.printf("TOTAL: $%.2f%n", total);
    }
}
