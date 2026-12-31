package com.mapsband.app;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Memilih simbol panah dari teks arahan Google Maps (Indonesia / Inggris). */
final class Arrow {
    private static final Pattern P = Pattern.compile(
            "\\b(?:(putar balik|u-turn)|((?:serong|agak|tetap di|slight|keep)(?: ke)? (?:kiri|left))"
            + "|((?:serong|agak|tetap di|slight|keep)(?: ke)? (?:kanan|right))"
            + "|(kiri|left)|(kanan|right)|(lurus|terus|straight|continue|head))\\b",
            Pattern.CASE_INSENSITIVE);
    private static final String[] ARROWS = {"↓", "↖", "↗", "←", "→", "↑"};

    /** Kata arah untuk simbol di awal judul, kosong jika tidak ada panah. */
    static String label(String title) {
        if (title.startsWith("←")) return "KIRI";
        if (title.startsWith("→")) return "KANAN";
        if (title.startsWith("↑")) return "LURUS";
        if (title.startsWith("↓")) return "PUTAR BALIK";
        if (title.startsWith("↖")) return "SERONG KIRI";
        if (title.startsWith("↗")) return "SERONG KANAN";
        return "";
    }

    static String of(String instruction) {
        Matcher m = P.matcher(instruction);
        if (!m.find()) return "";
        for (int i = 1; i <= ARROWS.length; i++) {
            if (m.group(i) != null) return ARROWS[i - 1];
        }
        return "";
    }
}
