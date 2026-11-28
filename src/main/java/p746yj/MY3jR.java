package p746yj;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public static /* synthetic */ void aXYSYCVY(MY3jR mY3jR, Context context, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        mY3jR.eszJ2B0a(context, str, str2, str3, str4);
    }

    public final void eLbhX59K(Context context, String str) {
        eszJ2B0a(context, "CACHE_READ_FAILED", "force_cleaned", str, null);
    }

    public final void eszJ2B0a(Context context, String eventLabel, String eventLabel2, String str, String str2) {
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            str = "getListKeys";
        }
        String str3 = str;
        String str4 = ((Intrinsics.areEqual(eventLabel, "FAILED_FROM_SERVER") || Intrinsics.areEqual(eventLabel2, "non_blocking_cache_fallback")) && str2 != null) ? str2 : "";
        Qq2TyU2J.aXYSYCVY(context, "upi_list_keys", "fetch_list_keys", eventLabel, eventLabel2, str4, str3, "TPAP_UPI");
        O0DWnU.eszJ2B0a("ListKeysAnalytics", "track label=" + eventLabel + " label2=" + eventLabel2 + " screen=" + str3 + " value=" + str4);
    }
}
