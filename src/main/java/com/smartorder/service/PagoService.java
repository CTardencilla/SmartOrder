package com.smartorder.service;

import com.smartorder.model.Pedido;
import com.smartorder.payment.MetodoPago;
import com.smartorder.report.ReporteVentas;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class PagoService {
    private final ReporteVentas reporteVentas;
    private final Set<String> pedidosPagados;

    public PagoService(ReporteVentas reporteVentas) {
        this.reporteVentas = Objects.requireNonNull(reporteVentas, "El reporte de ventas no puede ser nulo");
        this.pedidosPagados = new HashSet<>();
    }

    public void procesarPago(Pedido pedido, MetodoPago metodoPago) {
        Objects.requireNonNull(pedido, "El pedido no puede ser nulo");
        Objects.requireNonNull(metodoPago, "El método de pago no puede ser nulo");
        if (pedido.getProductos().isEmpty()) {
            throw new IllegalStateException("No se puede pagar un pedido sin productos");
        }
        if (pedidosPagados.contains(pedido.getId())) {
            throw new IllegalStateException("El pedido " + pedido.getId() + " ya fue pagado");
        }

        BigDecimal monto = pedido.getTotal();
        metodoPago.procesarPago(monto);
        pedidosPagados.add(pedido.getId());
        reporteVentas.registrarVenta(monto);
    }

    public boolean estaPagado(String pedidoId) {
        return pedidosPagados.contains(pedidoId);
    }
}
