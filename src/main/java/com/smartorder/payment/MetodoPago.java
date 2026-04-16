package com.smartorder.payment;

import java.math.BigDecimal;

public interface MetodoPago {
    String getNombreMetodo();
    void procesarPago(BigDecimal monto);
}
