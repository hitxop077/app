package net.one97.paytm.base;

import android.app.Activity;
import android.os.Bundle;
import com.paytm.network.model.NetworkCustomError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AAnYcst {
    public static final boolean eszJ2B0a(Activity activity, int i10, NetworkCustomError networkCustomError, Bundle bundle, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(networkCustomError, "networkCustomError");
        net.one97.paytm.scanner.utils.RFQ3AA8 rfq3aa8 = net.one97.paytm.scanner.utils.RFQ3AA8.eszJ2B0a;
        boolean zAXYSYCVY = rfq3aa8.aXYSYCVY(i10);
        if (zAXYSYCVY) {
            rfq3aa8.eszJ2B0a(activity, i10, networkCustomError, bundle, str);
        }
        return zAXYSYCVY;
    }
}
