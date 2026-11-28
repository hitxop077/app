package net.one97.paytm.utils;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IGWlX {
    public static final IGWlX eszJ2B0a = new IGWlX();

    public final void eszJ2B0a(D7.RFQ3AA8 trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (CJRJarvisApplication.INSTANCE.ivfTYNl()) {
            trace.aXYSYCVY("subFlow", SFConstants.UI_TYPE_DARK);
        } else {
            trace.aXYSYCVY("subFlow", "normal");
        }
    }
}
