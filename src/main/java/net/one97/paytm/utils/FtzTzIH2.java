package net.one97.paytm.utils;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FtzTzIH2 {
    public static final FtzTzIH2 eszJ2B0a = new FtzTzIH2();

    public static final void aXYSYCVY(final HashMap map, final Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (context == null || !net.one97.paytm.phoenix.util.PGzD6265.eszJ2B0a.eszJ2B0a(net.one97.paytm.phoenix.util.TPlO3.HAWKEYE_STATUS)) {
            return;
        }
        PNhZ1c.eszJ2B0a.execute(new Runnable() { // from class: net.one97.paytm.utils.IGmZk
            @Override // java.lang.Runnable
            public final void run() {
                FtzTzIH2.eLbhX59K(map, context);
            }
        });
    }

    public static final void eLbhX59K(HashMap map, Context context) {
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.vBYu1("H5");
        String str = (String) map.get("flowName");
        if (str == null) {
            str = "";
        }
        n1vNRFSd.tV9jQB5(str);
        String str2 = (String) map.get("screenName");
        if (str2 == null) {
            str2 = "";
        }
        n1vNRFSd.qTUhfZ(str2);
        String str3 = (String) map.get("categoryId");
        if (str3 == null) {
            str3 = "";
        }
        n1vNRFSd.iQPti(str3);
        String str4 = (String) map.get("mid");
        if (str4 == null) {
            str4 = "";
        }
        n1vNRFSd.bYzRfh(str4);
        String str5 = (String) map.get("uri");
        if (str5 == null) {
            str5 = "";
        }
        n1vNRFSd.hykDcAq(str5);
        String str6 = (String) map.get("customMessage");
        if (str6 == null) {
            str6 = "";
        }
        n1vNRFSd.pIeOLUO0(str6);
        String str7 = (String) map.get("customMessage1");
        if (str7 == null) {
            str7 = "";
        }
        n1vNRFSd.cNOKsX(str7);
        String str8 = (String) map.get("errorMessage");
        if (str8 == null) {
            str8 = "";
        }
        n1vNRFSd.pfHToxF(str8);
        String str9 = (String) map.get(p497q7.SFMiYa.KEY_RESPONSE_TYPE);
        n1vNRFSd.leZeY(str9 != null ? str9 : "");
        if (map.containsKey("responseTime") && !TextUtils.isEmpty((CharSequence) map.get("responseTime"))) {
            String str10 = (String) map.get("responseTime");
            n1vNRFSd.tF6en9aP(str10 != null ? Long.parseLong(str10) : 0L);
        }
        n1vNRFSd.zgyCN88q((String) map.get("cm3"));
        String str11 = (String) map.get("eventType");
        if (str11 == null) {
            str11 = PI2oT3rO.RFQ3AA8.LocalError.stringValue;
        }
        PI2oT3rO.qLLw0g(n1vNRFSd, str11, context);
    }
}
