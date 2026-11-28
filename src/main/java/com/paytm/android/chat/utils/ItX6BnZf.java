package com.paytm.android.chat.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ItX6BnZf {
    public static /* synthetic */ String aXYSYCVY(double d10, int i10, RoundingMode roundingMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        if ((i11 & 2) != 0) {
            roundingMode = RoundingMode.FLOOR;
        }
        return eszJ2B0a(d10, i10, roundingMode);
    }

    public static /* synthetic */ String dUI84(Number number, int i10, RoundingMode roundingMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        if ((i11 & 2) != 0) {
            roundingMode = RoundingMode.FLOOR;
        }
        return osx7Pl0E(number, i10, roundingMode);
    }

    public static final boolean eLbhX59K(double d10) {
        return d10 % ((double) 1) == 0.0d;
    }

    public static final String eszJ2B0a(double d10, int i10, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        boolean zELbhX59K = eLbhX59K(d10);
        Double dValueOf = Double.valueOf(d10);
        return (zELbhX59K ? dUI84(dValueOf, 0, null, 2, null) : osx7Pl0E(dValueOf, i10, roundingMode)).toString();
    }

    public static /* synthetic */ double ivfTYNl(Number number, int i10, RoundingMode roundingMode, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        if ((i11 & 2) != 0) {
            roundingMode = RoundingMode.FLOOR;
        }
        return zDWsfFRp(number, i10, roundingMode);
    }

    public static final String osx7Pl0E(Number number, int i10, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        String string = new BigDecimal(String.valueOf(number.doubleValue())).setScale(i10, roundingMode).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final double zDWsfFRp(Number number, int i10, RoundingMode roundingMode) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Intrinsics.checkNotNullParameter(roundingMode, "roundingMode");
        return new BigDecimal(String.valueOf(number.doubleValue())).setScale(i10, roundingMode).doubleValue();
    }
}
