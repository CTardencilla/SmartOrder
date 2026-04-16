package com.smartorder.report;

import java.math.BigDecimal;
import java.util.Objects;

public class ReporteVentas {
    private BigDecimal totalVentas;
    private int cantidadPedidosRealizados;

    public ReporteVentas() {
        this.totalVentas = BigDecimal.ZERO;
        this.cantidadPedidosRealizados = 0;
    }

    public void registrarPedidoRealizado() {
        cantidadPedidosRealizados++;
    }

    public void registrarVenta(BigDecimal monto) {
        Objects.requireNonNull(monto, "El monto no puede ser nulo");
        if (monto.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        totalVentas = totalVentas.add(monto);
    }

    public BigDecimal getTotalVentas() {
        return totalVentas;
    }

    public int getCantidadPedidosRealizados() {
        return cantidadPedidosRealizados;
    }
}
