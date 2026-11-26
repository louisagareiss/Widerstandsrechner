package com.louisagareiss.widertstandsrechner;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/**
 * Berechnet den Widerstandswert aus den Farbringen (3 Ziffern + Multiplikator)
 * und formatiert ihn in Ohm, kOhm oder MOhm.
 * Farbindex: 0 = Schwarz, 1 = Braun, ..., 9 = Weiß.
 */
public final class ResistorCode {

    /** Höchster Farbindex eines Ziffernrings (Weiß). */
    public static final int MAX_DIGIT = 9;
    /** Höchster Farbindex des Multiplikatorrings (Blau = 10^6). */
    public static final int MAX_MULTIPLIER = 6;

    private static final DecimalFormat FORMAT =
            new DecimalFormat("#.##", DecimalFormatSymbols.getInstance(Locale.US));

    private ResistorCode() {
    }

    /** Widerstand in Ohm, z. B. (4, 7, 0, 2) → 470 · 10² = 47000. */
    public static long ohms(int digit1, int digit2, int digit3, int multiplier) {
        long value = digit1 * 100L + digit2 * 10L + digit3;
        for (int i = 0; i < multiplier; i++) {
            value *= 10;
        }
        return value;
    }

    /** Formatiert z. B. 2740 als "2.74 k Ohm" und 2740000 als "2.74 M Ohm". */
    public static String format(long ohms) {
        if (ohms >= 1_000_000) {
            return FORMAT.format(ohms / 1_000_000.0) + " M Ohm";
        }
        if (ohms >= 1_000) {
            return FORMAT.format(ohms / 1_000.0) + " k Ohm";
        }
        return ohms + " Ohm";
    }
}
