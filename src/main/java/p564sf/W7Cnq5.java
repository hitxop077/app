package p564sf;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class W7Cnq5 {
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Double eszJ2B0a(String currentNumpadInput, String displayAmount, boolean z10) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(currentNumpadInput, "currentNumpadInput");
        Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
        if (z10) {
            Double doubleOrNull = StringsKt.toDoubleOrNull(currentNumpadInput);
            if (doubleOrNull != null) {
                dDoubleValue = doubleOrNull.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
        } else {
            Double doubleOrNull2 = StringsKt.toDoubleOrNull(StringsKt.replace$default(displayAmount, ",", "", false, 4, (Object) null));
            if (doubleOrNull2 != null) {
                dDoubleValue = doubleOrNull2.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
        }
        if (dDoubleValue == 0.0d) {
            return null;
        }
        return Double.valueOf(dDoubleValue);
    }
}
