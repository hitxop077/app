package net.one97.paytm.referral.utility;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public final void aXYSYCVY(HashMap map, String str, String str2) {
        String string = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            map.put(str, string);
        }
    }

    public final HashMap eszJ2B0a(String longLink, String campaignName, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(longLink, "longLink");
        Intrinsics.checkNotNullParameter(campaignName, "campaignName");
        HashMap map = new HashMap();
        map.put("custom_campaign", "invite_campaign");
        map.put("referral_unique_link", longLink);
        map.put("c", campaignName);
        map.put("af_click_lookback", "14d");
        aXYSYCVY(map, "referrer_name", str);
        aXYSYCVY(map, "offer_value", str2);
        aXYSYCVY(map, "mov_value", str3);
        aXYSYCVY(map, "referrerCustId", str4);
        aXYSYCVY(map, "utm_source", str5);
        return map;
    }
}
