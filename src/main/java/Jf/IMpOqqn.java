package Jf;

import Vn.PYiNAdIe;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class IMpOqqn {
    public static final IMpOqqn eszJ2B0a = new IMpOqqn();

    public final String aXYSYCVY(Integer num) {
        return (num != null && num.intValue() == 1) ? "ENRICHED" : "FALLBACK";
    }

    public final String eLbhX59K(String str, boolean z10) {
        return (z10 || Intrinsics.areEqual(str, "FULL_PENDING") || Intrinsics.areEqual(str, "TERMINAL_FINAL") || Intrinsics.areEqual(str, "POLL_UPDATE")) ? "ENRICHED" : "FALLBACK";
    }

    public final String eszJ2B0a(String str) {
        return Intrinsics.areEqual(str, PYiNAdIe.eszJ2B0a.qUyc9v()) ? "CONTROL" : "SSE";
    }

    public final int zDWsfFRp(boolean z10, boolean z11, boolean z12) {
        if (z10) {
            return (z11 && z12) ? 0 : 1;
        }
        return 0;
    }
}
