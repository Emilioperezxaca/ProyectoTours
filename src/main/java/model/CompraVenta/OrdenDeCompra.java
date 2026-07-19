package model.CompraVenta;

import java.util.ArrayList;
import java.util.List;

public class OrdenDeCompra {
    private int id;
    private List<Producto> productos;

    public OrdenDeCompra(int id) {
        this.id = id;
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::getPrecio).sum();
    }

    @Override
    public String toString() {
        return "Orden #" + id + " - Total: $" + calcularTotal() + " - Productos: " + productos;
    }
}