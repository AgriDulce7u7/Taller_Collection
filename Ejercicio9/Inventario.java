package Ejercicio9;

import java.util.HashMap;
import java.util.Map;

public class Inventario {
    private Map<String, Producto> productos;

    public Inventario() {
        this.productos = new HashMap<>();
    }

    // Agregar producto
    public void agregarProducto(String codigo, Producto producto) {
        productos.put(codigo, producto);
    }

    // Actualizar stock
    public void actualizarStock(String codigo, int nuevoStock) {
        Producto p = productos.get(codigo);
        if (p != null) {
            p.setStock(nuevoStock);
        } else {
            System.out.println("⚠️ Producto con código " + codigo + " no encontrado.");
        }
    }

    // Consultar precio por código
    public Double consultarPrecio(String codigo) {
        Producto p = productos.get(codigo);
        if (p != null) {
            return p.getPrecio();
        } else {
            System.out.println("⚠️ Producto con código " + codigo + " no encontrado.");
            return null;
        }
    }

    // Listar productos faltantes (stock = 0)
    public void listarFaltantes() {
        System.out.println("📦 Productos faltantes en inventario:");
        for (Map.Entry<String, Producto> entry : productos.entrySet()) {
            if (entry.getValue().getStock() == 0) {
                System.out.println("Código: " + entry.getKey() + " → " + entry.getValue());
            }
        }
    }

    // Mostrar todo el inventario
    public void listarInventario() {
        System.out.println("📋 Inventario completo:");
        for (Map.Entry<String, Producto> entry : productos.entrySet()) {
            System.out.println("Código: " + entry.getKey() + " → " + entry.getValue());
        }
    }
}
