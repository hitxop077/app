package com.paytm.paicommon;

import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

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
            try {
                iArr[p6.LNd998w.MY3jR.BANK_SIGNAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final CJRCommonNetworkCall.VerticalId eszJ2B0a(p6.LNd998w.MY3jR sdkType) {
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        int i10 = MY3jR.eszJ2B0a[sdkType.ordinal()];
        if (i10 == 1) {
            return CJRCommonNetworkCall.VerticalId.NOTIFICATION_SDK;
        }
        if (i10 == 2) {
            return CJRCommonNetworkCall.VerticalId.SIGNAL_SDK;
        }
        if (i10 == 3) {
            return CJRCommonNetworkCall.VerticalId.SIGNAL_SDK;
        }
        throw new RuntimeException("Add CJRCommonNetworkCall.VerticalId for the new SDK Type");
    }
}
