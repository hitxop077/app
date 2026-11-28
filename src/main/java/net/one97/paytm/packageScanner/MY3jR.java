package net.one97.paytm.packageScanner;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String eszJ2B0a(boolean z10, boolean z11, boolean z12, boolean z13, String bundledMode) {
        Intrinsics.checkNotNullParameter(bundledMode, "bundledMode");
        if (z10) {
            return "BLOCK";
        }
        if (z11) {
            return "LOG";
        }
        return (!(z12 && z13) && z13) ? bundledMode : "BLOCK";
    }
}
