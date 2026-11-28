package net.one97.paytm.pluginupi.mapperhome.repository.helper;

import android.content.Context;
import com.paytm.network.utils.RedirectTrail;
import java.util.HashMap;
import java.util.Locale;
import kotlin.io.ConstantsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    public static /* synthetic */ void aXYSYCVY(LNd998w lNd998w, Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        if ((i10 & 8) != 0) {
            str3 = "";
        }
        if ((i10 & 16) != 0) {
            str4 = "";
        }
        if ((i10 & 32) != 0) {
            str5 = "";
        }
        if ((i10 & 64) != 0) {
            str6 = "";
        }
        if ((i10 & 128) != 0) {
            str7 = "";
        }
        if ((i10 & 256) != 0) {
            str8 = "";
        }
        if ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            str9 = "";
        }
        if ((i10 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            str10 = "quick_mapper_interstitial_native";
        }
        lNd998w.eszJ2B0a(context, str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    public final void eszJ2B0a(Context context, String action, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        HashMap map = new HashMap();
        Locale ENGLISH = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
        String lowerCase = "VERTICAL_NAME".toLowerCase(ENGLISH);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        map.put(lowerCase, "TPAP_UPI");
        map.put("screenName", screenName);
        map.put("event_category", "upi_mapper");
        map.put("event_action", action);
        map.put("event_label", str == null ? "" : str);
        map.put("event_label2", str3 == null ? "" : str3);
        map.put("event_label3", str4 == null ? "" : str4);
        map.put("event_label4", str5 == null ? "" : str5);
        map.put("event_label5", str6 == null ? "" : str6);
        map.put("event_label6", str7 != null ? str7 : "");
        Qq2TyU2J.eszJ2B0a.eLbhX59K(context, map);
        MY3jR.eszJ2B0a.eszJ2B0a(context, action + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str2 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str3 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str4 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str5 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str6 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str7 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + str8, screenName);
        O0DWnU.aXYSYCVY("MAPPER_PULSE", "sendPulse    :    CATEGORY - upi_mapper    ACTION - " + action + "   LABEL - " + str + "   LABEL1 - " + str2 + "   LABEL2 - " + str3 + "   LABEL3 - " + str4 + "   LABEL4 - " + str5 + "   LABEL5 - " + str6 + "   LABEL6 - " + str7 + "   EXTRA_LOG - " + str8 + "   SCREEN - " + screenName);
    }
}
