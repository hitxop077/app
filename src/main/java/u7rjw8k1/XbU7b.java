package u7rjw8k1;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends ROakya {
    public XbU7b() {
        super(false);
    }

    @Override // u7rjw8k1.ROakya
    public String aXYSYCVY() {
        return "boolean";
    }

    @Override // u7rjw8k1.ROakya
    public /* bridge */ /* synthetic */ void oZ7qYn(Bundle bundle, String str, Object obj) {
        uTIfLNK0(bundle, str, ((Boolean) obj).booleanValue());
    }

    @Override // u7rjw8k1.ROakya
    public Boolean q1ORKN(String value) {
        boolean z10;
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(value, "true")) {
            z10 = true;
        } else {
            if (!Intrinsics.areEqual(value, SDKConstants.FALSE)) {
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    @Override // u7rjw8k1.ROakya
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public Boolean eszJ2B0a(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundleEszJ2B0a = sw8h7mi.RFQ3AA8.eszJ2B0a(bundle);
        if (!sw8h7mi.RFQ3AA8.aXYSYCVY(bundleEszJ2B0a, key) || sw8h7mi.RFQ3AA8.sMxPLer(bundleEszJ2B0a, key)) {
            return null;
        }
        return Boolean.valueOf(sw8h7mi.RFQ3AA8.ivfTYNl(bundleEszJ2B0a, key));
    }

    public void uTIfLNK0(Bundle bundle, String key, boolean z10) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(key, "key");
        sw8h7mi.Lx1jI.eLbhX59K(sw8h7mi.Lx1jI.eszJ2B0a(bundle), key, z10);
    }
}
