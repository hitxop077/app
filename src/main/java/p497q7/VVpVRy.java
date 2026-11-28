package p497q7;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.paytm.network.model.NetworkCustomError;
import java.util.Map;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class VVpVRy {
    public static String aXYSYCVY(NetworkCustomError networkCustomError) {
        if (networkCustomError == null || networkCustomError.getNetworkResponse() == null || networkCustomError.getNetworkResponse().headers == null) {
            return null;
        }
        for (Map.Entry<String, String> entry : networkCustomError.getNetworkResponse().headers.entrySet()) {
            entry.getKey();
            entry.getValue();
            if (entry.getKey().equalsIgnoreCase("akamai-corelationId") && !entry.getValue().isEmpty()) {
                return entry.getValue();
            }
        }
        return null;
    }

    public static String eLbhX59K(Context context) {
        if (context == null) {
            return null;
        }
        String strWtGiK9b = LNd998w.wtGiK9b(context, "cart_id", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String eszJ2B0a(String str, Boolean bool) {
        if (!bool.booleanValue()) {
            return str;
        }
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        builderBuildUpon.appendQueryParameter("theme", SFConstants.UI_TYPE_DARK);
        return builderBuildUpon.build().toString();
    }

    public static boolean ivfTYNl(NetworkCustomError networkCustomError) {
        if (networkCustomError == null || networkCustomError.getNetworkResponse() == null || networkCustomError.getNetworkResponse().headers == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : networkCustomError.getNetworkResponse().headers.entrySet()) {
            entry.getKey();
            entry.getValue();
            if (entry.getKey().equalsIgnoreCase("akamai-corelationId") && !entry.getValue().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public static boolean osx7Pl0E(Context context) {
        return !TextUtils.isEmpty(LNd998w.d3penA(context));
    }

    public static String zDWsfFRp(Context context) {
        return LNd998w.d3penA(context);
    }
}
