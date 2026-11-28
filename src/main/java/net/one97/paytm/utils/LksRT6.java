package net.one97.paytm.utils;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LksRT6 {
    public static void aXYSYCVY(Context context, String str, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        map.put("user_id", p497q7.LNd998w.gOqrBax(context));
        map.put("vertical_name", eszJ2B0a(str5));
        if (str != null) {
            map.put("screenName", str);
        }
        if (str2 != null) {
            map.put("event_category", str2);
        }
        if (str3 != null) {
            map.put("event_action", str3);
        }
        if (str4 != null) {
            map.put("event_label", str4);
        }
        try {
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void eLbhX59K(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        HashMap map = new HashMap();
        map.put("user_id", p497q7.LNd998w.gOqrBax(context));
        map.put("vertical_name", eszJ2B0a(str6));
        if (str != null) {
            map.put("screenName", str);
        }
        if (str2 != null) {
            map.put("event_category", str2);
        }
        if (str3 != null) {
            map.put("event_action", str3);
        }
        if (str4 != null) {
            map.put("event_label", str4);
        }
        if (str5 != null) {
            map.put("event_label2", str5);
        }
        try {
            net.one97.paytm.gtm.LNd998w.jwHWK("custom_event", map, context);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static String eszJ2B0a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.toLowerCase().contains("flight")) {
                return "flights";
            }
            if (str.toLowerCase().contains("bus")) {
                return "bus";
            }
            if (str.toLowerCase().contains(SFConstants.ITEM_TYPE_HOTEL)) {
                return SFConstants.ITEM_TYPE_HOTEL;
            }
            if (str.toLowerCase().contains("train")) {
                return p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS;
            }
        }
        return p497q7.SFMiYa.ORDER_TYPE_TRAVEL;
    }
}
