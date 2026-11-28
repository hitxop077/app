package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtzTzIH2 extends ROakya {
    public FtzTzIH2() {
        super(true);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "string";
    }

    @Override // u7rjw8k1.ROakya
    public String q1ORKN(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL)) {
            return null;
        }
        return value;
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public String eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return sw8h7mi.RFQ3AA8.jAM6dcNA(bundleEszJ2B0a, key);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uTIfLNK0, reason: merged with bridge method [inline-methods] */
    public void oZ7qYn(Bundle bundle, String key, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.Lx1jI.eszJ2B0a(bundle);
        if (str != null) {
            sw8h7mi.Lx1jI.mTWLV(bundleEszJ2B0a, key, str);
        } else {
            sw8h7mi.Lx1jI.qLLw0g(bundleEszJ2B0a, key);
        }
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: uYRSwDm, reason: merged with bridge method [inline-methods] */
    public String rjljd6i(String str) {
        String strELbhX59K;
        return (str == null || (strELbhX59K = AjKBk.eLbhX59K(AjKBk.eszJ2B0a, str, null, 2, null)) == null) ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : strELbhX59K;
    }
}
