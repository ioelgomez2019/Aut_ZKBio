package com.ngtest.core.utils;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class FormatUtil {

    private FormatUtil() {
    }

    public static String fecha(LocalDate fecha, String patron) {
        return fecha.format(DateTimeFormatter.ofPattern(patron));
    }

    public static String monto(BigDecimal valor, Locale locale) {
        NumberFormat format = NumberFormat.getNumberInstance(locale);
        format.setMinimumFractionDigits(2);
        format.setMaximumFractionDigits(2);
        return format.format(valor);
    }

    public static String textoPlano(String value) {
        return value == null ? "" : value.trim().replaceAll("\\s+", " ");
    }
}
