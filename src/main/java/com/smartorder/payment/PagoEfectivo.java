package com.smartorder.payment;

import java.math.BigDecimal;

public class PagoEfectivo extends MetodoPagoBase {
    @Override
    public String getNombreMetodo() {
        return "Efectivo";
    }

    @Override
    public void procesarPago(BigDecimal monto) {
        validarMonto(monto);
    }
}
