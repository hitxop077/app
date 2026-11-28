package net.one97.paytm.vipcashback.utils;

import kotlin.concurrent.internal.IXFl.pdEt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class H8UuVVi {
    public static final H8UuVVi eszJ2B0a = new H8UuVVi();

    public final void aXYSYCVY(String str) {
        try {
            net.one97.paytm.vipcashback.helper.HicDZW hicDZWELbhX59K = net.one97.paytm.vipcashback.helper.N1vNRFSd.eLbhX59K();
            if (hicDZWELbhX59K != null) {
                hicDZWELbhX59K.logNonFatalExceptionFromCashback(str);
            }
        } catch (Exception unused) {
        }
    }

    public static final void eszJ2B0a(String tag, String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        eszJ2B0a.aXYSYCVY(tag + pdEt.HbTzRW + message + " — " + throwable.getMessage());
    }
}
