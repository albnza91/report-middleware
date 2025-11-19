package com.gg.middleware.utils;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class UtilNumberFormat {

    public static String formatFactura(Number n) {
        return String.format("%07d", n);
    }

    public static String format(Number n) {
        return format(n, "#,##0");
    }

    public static String formatDecimal(Number n) {
        return format(n, "#,##0.##");
    }

    public static String format(Number n, String pattern) {
        return format(n, pattern, '.', ',');
    }

    public static String format(Number n, String pattern, char groupingSeparator, char decimalSeparator) {
        if (n == null) return "";
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator(groupingSeparator);
        symbols.setDecimalSeparator(decimalSeparator);
        DecimalFormat df = new DecimalFormat(pattern, symbols);
        df.setGroupingUsed(true);
        return df.format(n);
    }
}
