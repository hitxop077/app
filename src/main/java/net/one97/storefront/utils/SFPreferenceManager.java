package net.one97.storefront.utils;

import com.paytm.network.CJRCommonNetworkCall;
import net.one97.storefront.common.SFArtifact;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFPreferenceManager {
    public static boolean getBoolean(String str, boolean z10, boolean z11) {
        return getPref().qLLw0g(str, z10, z11);
    }

    private static C6.AAnYcst getPref() {
        return C6.AAnYcst.yxejkub(SFArtifact.getInstance().getContext(), CJRCommonNetworkCall.VerticalId.HOME);
    }

    public static String getString(String str, String str2, boolean z10) {
        return getPref().bsO5Vo(str, str2, z10);
    }

    public static void putBoolean(String str, boolean z10, boolean z11) {
        getPref().eImdmIyv(str, z10, z11);
    }

    public static void putString(String str, String str2, boolean z10) {
        getPref().wtGiK9b(str, str2, z10);
    }
}
