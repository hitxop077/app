package H1;

import android.os.Build;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static String aXYSYCVY() {
        return SDKConstants.OS_TYPE;
    }

    public static String eLbhX59K() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static String eszJ2B0a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static JSONObject zDWsfFRp() {
        JSONObject jSONObject = new JSONObject();
        RFQ3AA8.rjljd6i(jSONObject, "deviceType", eszJ2B0a());
        RFQ3AA8.rjljd6i(jSONObject, "osVersion", eLbhX59K());
        RFQ3AA8.rjljd6i(jSONObject, "os", aXYSYCVY());
        return jSONObject;
    }
}
