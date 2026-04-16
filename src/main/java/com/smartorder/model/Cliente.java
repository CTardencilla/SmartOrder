package com.smartorder.model;

import java.util.Objects;
import java.util.UUID;

public class Cliente {
    private final String id;
    private String nombre;
    private String telefono;
    private String direccion;

    public Cliente(String nombre, String telefono, String direccion) {
        this.id = UUID.randomUUID().toString();
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarCampo("nombre", nombre);
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = validarCampo("telefono", telefono);
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = validarCampo("direccion", direccion);
    }

    private String validarCampo(String campo, String valor) {
        Objects.requireNonNull(valor, "El " + campo + " no puede ser nulo");
        String limpio = valor.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El " + campo + " no puede estar vacío");
        }
        return limpio;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", telefono='" + telefono + '\'' +
                ", direccion='" + direccion + '\'' +
                '}';
    }
}
