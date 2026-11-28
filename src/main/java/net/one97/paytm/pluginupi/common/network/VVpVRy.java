package net.one97.paytm.pluginupi.common.network;

import android.content.Context;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VVpVRy {
    public static final String eszJ2B0a = ZTkvew3.rJCQt16();

    public static Map aXYSYCVY(Context context) {
        HashMap map = new HashMap();
        String strRJCQt16 = net.one97.paytm.pluginupi.common.utils.VVpVRy.rJCQt16(context);
        if (!TextUtils.isEmpty(strRJCQt16)) {
            map.put("deviceId", strRJCQt16);
        }
        map.put("risk-device-id", p497q7.LNd998w.mTWLV(context, (TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE)));
        String strMK94T = p497q7.LNd998w.mK94T(context);
        if (!TextUtils.isEmpty(strMK94T)) {
            map.put("latitude", strMK94T);
        }
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        if (!TextUtils.isEmpty(strGA0EO)) {
            map.put("longitude", strGA0EO);
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (!TextUtils.isEmpty(strValueOf)) {
            map.put("timestamp", strValueOf);
        }
        return map;
    }

    public static String eszJ2B0a(Context context, String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 4) {
            String strBxY7oY = UpiGTMLoader.pv6OM().bxY7oY();
            if (str.length() > 3) {
                str = str.substring(0, 4);
            }
            String upperCase = str.toUpperCase();
            try {
                return Uri.parse(strBxY7oY).buildUpon().appendPath(upperCase + ".png").build().toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
