package net.one97.paytm.phoenix.util;

import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.GAUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Gyx10a {
    public static final Gyx10a eszJ2B0a = new Gyx10a();

    public final void eszJ2B0a(String str, String str2, String appCategory, String str3, String str4, String aId) {
        Intrinsics.checkNotNullParameter(appCategory, "appCategory");
        Intrinsics.checkNotNullParameter(aId, "aId");
        HashMap map = new HashMap();
        map.put("Event Category", "Consent Analytics");
        map.put("Event Action", str);
        map.put("Event Label", str2);
        map.put("Event Label 2", appCategory);
        map.put("Event Label 3", str3);
        if (!TextUtils.isEmpty(str4)) {
            map.put("Event Label 4", str4);
        }
        map.put("Screen Name", aId);
        net.one97.paytm.gtm.LNd998w.aB0u11(map, "custom_event", GAUtil.KEY_CUSTOM_EVENT);
    }
}
