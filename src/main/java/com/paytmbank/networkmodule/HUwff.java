package com.paytmbank.networkmodule;

import java.util.Map;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class HUwff {
    public static long aXYSYCVY(Long l10, Long l11) {
        return Math.abs((l10 != null ? l10.longValue() : 0L) - (l11 != null ? l11.longValue() : 0L));
    }

    public static int eszJ2B0a(Map map) {
        if (map != null) {
            try {
                return MathKt.roundToInt(Double.parseDouble(((String) map.getOrDefault("x-server-response-time", "-1")).toString()));
            } catch (NumberFormatException e10) {
                e10.getMessage();
            }
        }
        return -1;
    }
}
