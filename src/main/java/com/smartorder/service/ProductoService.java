package com.smartorder.service;

import com.smartorder.model.Producto;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductoService {
    private final Map<String, Producto> productos;

    public ProductoService() {
        this.productos = new LinkedHashMap<>();
    }

    public Producto registrarProducto(String nombre, BigDecimal precio, boolean disponible) {
        Producto producto = new Producto(nombre, precio, disponible);
        productos.put(producto.getId(), producto);
        return producto;
    }

    public List<Producto> consultarProductos() {
        return new ArrayList<>(productos.values());
    }

    public Producto obtenerProductoPorId(String productoId) {
        Producto producto = productos.get(productoId);
        if (producto == null) {
            throw new IllegalArgumentException("No existe producto con id: " + productoId);
        }
        return producto;
    }
}
