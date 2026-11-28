package p746yj;

import android.content.Context;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GMtmhHQ {
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();

    public static /* synthetic */ void aXYSYCVY(GMtmhHQ gMtmhHQ, Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        if ((i10 & 256) != 0) {
            str8 = null;
        }
        gMtmhHQ.eszJ2B0a(context, str, str2, str3, str4, str5, str6, str7, str8, str9);
    }

    public final void eszJ2B0a(Context mContext, String category, String apiUrl, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(apiUrl, "apiUrl");
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        if (str7 == null) {
            str7 = "";
        }
        map.put("screenName", str7);
        map.put("event_category", category);
        map.put("event_action", apiUrl);
        if (str == null) {
            str = "";
        }
        map.put("event_label", str);
        map.put("event_label2", "");
        map.put("event_label3", "");
        if (str2 == null) {
            str2 = "";
        }
        map.put("event_label4", str2);
        if (str3 == null) {
            str3 = "";
        }
        map.put("event_label5", str3);
        if (str4 == null) {
            str4 = "";
        }
        map.put("event_label6", str4);
        if (str5 == null) {
            str5 = "";
        }
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_1, str5);
        if (str6 == null) {
            str6 = "";
        }
        map.put(SDKConstants.EVENT_KEY_EVENT_VALUE_2, str6);
        Qq2TyU2J.eszJ2B0a.eLbhX59K(mContext, map);
    }
}
