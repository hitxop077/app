package com.paytm.onboarding.helper;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface Gyx10a {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ boolean eszJ2B0a(Gyx10a gyx10a, Context context, String str, boolean z10, boolean z11, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBoolean");
            }
            if ((i10 & 8) != 0) {
                z11 = true;
            }
            return gyx10a.aXYSYCVY(context, str, z10, z11);
        }
    }

    boolean aXYSYCVY(Context context, String str, boolean z10, boolean z11);

    String eszJ2B0a(Context context, String str, String str2, boolean z10);
}
