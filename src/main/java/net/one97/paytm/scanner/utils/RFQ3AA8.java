package net.one97.paytm.scanner.utils;

import android.app.Activity;
import android.os.Bundle;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
    public static final int aXYSYCVY = 1010;

    public final boolean aXYSYCVY(int i10) {
        return i10 == 401 || i10 == 410 || i10 == 403;
    }

    public final void eszJ2B0a(Activity activity, int i10, NetworkCustomError networkCustomError, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        if (aXYSYCVY(i10)) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = bundle;
            if (str != null) {
                bundle2.putString(ScanNPayPaymentsConstants.KEY_RELOGIN_TAG, str);
            }
            Ec.MY3jR.eszJ2B0a().handleSessionTimeout(activity, networkCustomError, null, bundle2, str != null, str == null);
        }
    }
}
