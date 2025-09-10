package Ejercicio9;

public class Main {
    public static void main(String[] args) {
        Inventario inv = new Inventario();

        inv.agregarProducto("A101", new Producto("Martillo", 25000, 10));
        inv.agregarProducto("B202", new Producto("Taladro", 150000, 0));
        inv.agregarProducto("C303", new Producto("Caja de clavos", 5000, 50));

        inv.listarInventario();

        System.out.println("\n💰 Precio de B202: " + inv.consultarPrecio("B202"));

        inv.actualizarStock("A101", 5);

        System.out.println("\n📋 Después de actualizar stock:");
        inv.listarInventario();

        System.out.println("\n🔍 Productos faltantes:");
        inv.listarFaltantes();
    }
}

