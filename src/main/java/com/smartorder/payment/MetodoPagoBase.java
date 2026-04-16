package com.smartorder.payment;

import java.math.BigDecimal;

public abstract class MetodoPagoBase implements MetodoPago {
    protected void validarMonto(BigDecimal monto) {
        if (monto == null || monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto a pagar debe ser mayor a cero");
        }
    }
}
