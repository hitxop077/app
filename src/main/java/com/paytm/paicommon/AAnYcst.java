package com.paytm.paicommon;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p6.LNd998w.MY3jR.values().length];
            try {
                iArr[p6.LNd998w.MY3jR.PUSH_SIGNAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p6.LNd998w.MY3jR.SIGNAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final String aXYSYCVY(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        int i10 = MY3jR.eszJ2B0a[sdkType.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "" : p466p6.LNd998w.eszJ2B0a.eszJ2B0a();
        }
        return p466p6.LNd998w.eszJ2B0a.aXYSYCVY();
    }

    public final String eszJ2B0a(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        int i10 = MY3jR.eszJ2B0a[sdkType.ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? "" : "SIGNAL_";
        }
        return "PUSH_SIGNAL_";
    }
}
