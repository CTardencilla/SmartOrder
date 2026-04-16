package com.smartorder.service;

import com.smartorder.model.Cliente;
import com.smartorder.model.Pedido;
import com.smartorder.model.Producto;
import com.smartorder.report.ReporteVentas;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class PedidoService {
    private final Map<String, Pedido> pedidos;
    private final ReporteVentas reporteVentas;
    private final AtomicInteger consecutivoPedido;

    public PedidoService(ReporteVentas reporteVentas) {
        this.pedidos = new LinkedHashMap<>();
        this.reporteVentas = Objects.requireNonNull(reporteVentas, "El reporte de ventas no puede ser nulo");
        this.consecutivoPedido = new AtomicInteger(1);
    }

    public Pedido crearPedido(Cliente cliente) {
        String pedidoId = "PED-" + consecutivoPedido.getAndIncrement();
        Pedido pedido = new Pedido(pedidoId, cliente);
        pedidos.put(pedidoId, pedido);
        reporteVentas.registrarPedidoRealizado();
        return pedido;
    }

    public void agregarProducto(String pedidoId, Producto producto) {
        Pedido pedido = obtenerPedidoPorId(pedidoId);
        pedido.agregarProducto(producto);
    }

    public boolean eliminarProducto(String pedidoId, String productoId) {
        Pedido pedido = obtenerPedidoPorId(pedidoId);
        return pedido.eliminarProductoPorId(productoId);
    }

    public Pedido obtenerPedidoPorId(String pedidoId) {
        Pedido pedido = pedidos.get(pedidoId);
        if (pedido == null) {
            throw new IllegalArgumentException("No existe pedido con id: " + pedidoId);
        }
        return pedido;
    }

    public List<Pedido> consultarPedidos() {
        return new ArrayList<>(pedidos.values());
    }
}
