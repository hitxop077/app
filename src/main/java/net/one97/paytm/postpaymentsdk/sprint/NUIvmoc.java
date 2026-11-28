package net.one97.paytm.postpaymentsdk.sprint;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class NUIvmoc {
    public static volatile Function0 aXYSYCVY;
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();
    public static final int eLbhX59K = 8;

    public final boolean aXYSYCVY(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return Intrinsics.areEqual(url, "paytmpps://conversion_details/dismiss") || StringsKt.contains$default((CharSequence) url, (CharSequence) "conversion_details/dismiss", false, 2, (Object) null);
    }

    public final void eLbhX59K(Function0 function0) {
        aXYSYCVY = function0;
    }

    public final Function0 eszJ2B0a() {
        return aXYSYCVY;
    }
}
