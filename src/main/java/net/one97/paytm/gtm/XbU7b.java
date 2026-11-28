package net.one97.paytm.gtm;

import android.content.Context;
import java.util.Map;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class XbU7b {
    public static void aXYSYCVY(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        LNd998w.sxIF4R1(context, str, str2, str3, str4, str5, str6, Boolean.valueOf(CJRJarvisApplication.isPaytmDarkModeEnabled()));
    }

    public static void eLbhX59K(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2) {
        LNd998w.znIff(cJRHomePageItem, context, i10, str, str2);
    }

    public static void eszJ2B0a(String str, Map map, Context context) {
        LNd998w.jwHWK(str, map, context);
    }
}
