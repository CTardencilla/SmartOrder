package com.smartorder.payment;

import java.math.BigDecimal;
import java.util.Objects;

public class PagoTarjeta extends MetodoPagoBase {
    private final String numeroTarjeta;
    private final String titular;

    public PagoTarjeta(String numeroTarjeta, String titular) {
        this.numeroTarjeta = validarTexto("número de tarjeta", numeroTarjeta);
        this.titular = validarTexto("titular", titular);
    }

    @Override
    public String getNombreMetodo() {
        return "Tarjeta";
    }

    @Override
    public void procesarPago(BigDecimal monto) {
        validarMonto(monto);
        if (numeroTarjeta.length() < 12) {
            throw new IllegalArgumentException("El número de tarjeta no es válido");
        }
    }

    public String getNumeroTarjetaOculto() {
        int visibles = Math.min(4, numeroTarjeta.length());
        String ultimos = numeroTarjeta.substring(numeroTarjeta.length() - visibles);
        return "**** **** **** " + ultimos;
    }

    public String getTitular() {
        return titular;
    }

    private String validarTexto(String campo, String valor) {
        Objects.requireNonNull(valor, "El " + campo + " no puede ser nulo");
        String limpio = valor.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El " + campo + " no puede estar vacío");
        }
        return limpio;
    }
}
