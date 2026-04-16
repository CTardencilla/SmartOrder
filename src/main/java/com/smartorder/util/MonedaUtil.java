package com.smartorder.util;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public final class MonedaUtil {
    private MonedaUtil() {
        throw new UnsupportedOperationException("Clase utilitaria");
    }

    public static String formatearMoneda(BigDecimal monto) {
        NumberFormat formato = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        return formato.format(monto);
    }
}
