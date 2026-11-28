package com.paytm.android.chat.utils;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR aXYSYCVY(Context context, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        return com.paytm.utility.imagelib.VVpVRy.dhljW.eszJ2B0a(context).e13FQ6(z11).asrpyB(z10);
    }

    public static /* synthetic */ com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR eLbhX59K(Context context, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            z11 = true;
        }
        return aXYSYCVY(context, z10, z11);
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR eszJ2B0a(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        return eLbhX59K(context, z10, false, 4, null);
    }
}
