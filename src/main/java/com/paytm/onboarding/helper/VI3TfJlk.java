package com.paytm.onboarding.helper;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class VI3TfJlk implements Gyx10a {
    @Override // com.paytm.onboarding.helper.Gyx10a
    public boolean aXYSYCVY(Context context, String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).qLLw0g(key, z10, z11);
    }

    @Override // com.paytm.onboarding.helper.Gyx10a
    public String eszJ2B0a(Context context, String key, String defVal, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defVal, "defVal");
        String strBsO5Vo = C6.AAnYcst.aXYSYCVY.dUI84(context, CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).bsO5Vo(key, defVal, z10);
        return strBsO5Vo == null ? defVal : strBsO5Vo;
    }
}
