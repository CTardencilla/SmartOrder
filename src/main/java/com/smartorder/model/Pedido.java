package com.smartorder.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Pedido {
    private final String id;
    private final Cliente cliente;
    private final List<Producto> productos;

    public Pedido(String id, Cliente cliente) {
        Objects.requireNonNull(id, "El id del pedido no puede ser nulo");
        this.id = id;
        this.cliente = Objects.requireNonNull(cliente, "El cliente no puede ser nulo");
        this.productos = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public void agregarProducto(Producto producto) {
        Objects.requireNonNull(producto, "El producto no puede ser nulo");
        if (!producto.isDisponible()) {
            throw new IllegalStateException("No se puede agregar un producto no disponible: " + producto.getNombre());
        }
        productos.add(producto);
    }

    public boolean eliminarProductoPorId(String productoId) {
        Objects.requireNonNull(productoId, "El id del producto no puede ser nulo");
        return productos.removeIf(producto -> producto.getId().equals(productoId));
    }

    public BigDecimal getTotal() {
        return productos.stream()
                .map(Producto::getPrecio)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
