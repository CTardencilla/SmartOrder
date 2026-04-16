package com.smartorder.model;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.UUID;

public class Producto {
    private final String id;
    private String nombre;
    private BigDecimal precio;
    private boolean disponible;

    public Producto(String nombre, BigDecimal precio, boolean disponible) {
        this.id = UUID.randomUUID().toString();
        setNombre(nombre);
        setPrecio(precio);
        this.disponible = disponible;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Objects.requireNonNull(nombre, "El nombre no puede ser nulo");
        String limpio = nombre.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        this.nombre = limpio;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        Objects.requireNonNull(precio, "El precio no puede ser nulo");
        if (precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a cero");
        }
        this.precio = precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", disponible=" + disponible +
                '}';
    }
}
