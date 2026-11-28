package p745yi;

import android.app.Activity;
import android.content.Context;
import java.net.URLEncoder;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.Jg4Z0Io9;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(Context context, String str) {
        Gyx10a.eszJ2B0a.rjljd6i(context, str, null);
    }

    public static void eLbhX59K(Context context, String str, Jg4Z0Io9 jg4Z0Io9) {
        Gyx10a.eszJ2B0a.zPJpxWz(context, str, null, jg4Z0Io9);
    }

    public static void eszJ2B0a(Activity activity, String str) {
        Gyx10a.eszJ2B0a.rjljd6i(activity, str, null);
    }

    public static String ivfTYNl(String str, String str2) {
        return zDWsfFRp() + "min_kyc?call_back_url" + SFMiYa.EQUAL_TO + URLEncoder.encode(str, "UTF-8") + "&vertical" + SFMiYa.EQUAL_TO + str2;
    }

    public static String zDWsfFRp() {
        return "paytmmp://";
    }
}
