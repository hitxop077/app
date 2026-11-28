package net.one97.paytm.passbook.utility;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AL02fFI {
    public static final AL02fFI eszJ2B0a = new AL02fFI();

    public final String aXYSYCVY(double d10) {
        long jRoundToLong = MathKt.roundToLong(d10);
        NumberFormat numberFormat = NumberFormat.getInstance(new Locale("en", "IN"));
        Intrinsics.checkNotNull(numberFormat, "null cannot be cast to non-null type java.text.DecimalFormat");
        DecimalFormat decimalFormat = (DecimalFormat) numberFormat;
        decimalFormat.applyPattern("##,##,##,##,##,###");
        String str = decimalFormat.format(jRoundToLong);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String eLbhX59K(double d10) {
        return String.valueOf(MathKt.roundToInt(d10));
    }

    public final String eszJ2B0a(double d10) {
        if (d10 < 1000.0d) {
            return eLbhX59K(d10);
        }
        return MathKt.roundToInt(d10 / 1000.0d) + "k";
    }
}
