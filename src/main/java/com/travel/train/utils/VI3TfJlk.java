package com.travel.train.utils;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class VI3TfJlk {
    public static final MY3jR eszJ2B0a = new MY3jR(null);
    public static final CJRCommonNetworkCall.VerticalId aXYSYCVY = CJRCommonNetworkCall.VerticalId.TRAVEL_HOME;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ boolean aXYSYCVY(MY3jR mY3jR, C6.AAnYcst aAnYcst, String str, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return mY3jR.eszJ2B0a(aAnYcst, str, z10);
        }

        public final C6.AAnYcst eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, VI3TfJlk.aXYSYCVY);
        }

        public final boolean eszJ2B0a(C6.AAnYcst aAnYcst, String key, boolean z10) {
            Intrinsics.checkNotNullParameter(aAnYcst, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            return aAnYcst.dUI84(key, z10);
        }

        public MY3jR() {
        }
    }

    public static final C6.AAnYcst aXYSYCVY(Context context) {
        return eszJ2B0a.eLbhX59K(context);
    }
}
