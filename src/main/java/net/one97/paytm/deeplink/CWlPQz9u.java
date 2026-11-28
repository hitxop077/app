package net.one97.paytm.deeplink;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class CWlPQz9u {
    public static JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        return Sf.Bv3FS.eszJ2B0a.aXYSYCVY(deepLinkData);
    }

    public static boolean eszJ2B0a(DeepLinkData deepLinkData) {
        if (TextUtils.isEmpty(deepLinkData.getUrlType())) {
            return false;
        }
        for (String str : Sf.Lx1jI.aXYSYCVY.eszJ2B0a()) {
            String mDeepLinkUrl = deepLinkData.getMDeepLinkUrl();
            if (str.equalsIgnoreCase(deepLinkData.getUrlType()) || "https://paytm.com/movies".equalsIgnoreCase(mDeepLinkUrl)) {
                return true;
            }
        }
        return false;
    }
}
