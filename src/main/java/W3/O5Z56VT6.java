package W3;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    public final boolean aXYSYCVY(float f10) {
        return Math.abs(f10 - ((float) Math.rint((double) f10))) < 0.05f;
    }

    public final String eszJ2B0a(float f10) {
        String strValueOf;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f10, 0.0f);
        if (aXYSYCVY(fCoerceAtLeast)) {
            strValueOf = String.valueOf((int) Math.rint(fCoerceAtLeast));
        } else {
            strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(fCoerceAtLeast)}, 1));
            Intrinsics.checkNotNullExpressionValue(strValueOf, "format(...)");
        }
        return strValueOf + "x";
    }
}
