package com.smartorder.service;

import com.smartorder.model.Cliente;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ClienteService {
    private final Map<String, Cliente> clientes;

    public ClienteService() {
        this.clientes = new LinkedHashMap<>();
    }

    public Cliente registrarCliente(String nombre, String telefono, String direccion) {
        Cliente cliente = new Cliente(nombre, telefono, direccion);
        clientes.put(cliente.getId(), cliente);
        return cliente;
    }

    public List<Cliente> consultarClientesRegistrados() {
        return new ArrayList<>(clientes.values());
    }

    public Cliente obtenerClientePorId(String clienteId) {
        Cliente cliente = clientes.get(clienteId);
        if (cliente == null) {
            throw new IllegalArgumentException("No existe cliente con id: " + clienteId);
        }
        return cliente;
    }
}
