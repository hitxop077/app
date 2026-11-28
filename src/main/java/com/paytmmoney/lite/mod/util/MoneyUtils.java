package com.paytmmoney.lite.mod.util;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.paytmmoney.lite.mod.PaytmMoneyManager;
import java.security.SecureRandom;
import java.util.Date;
import java.util.TimeZone;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MoneyUtils {
    private static String TAG = "MoneyUtils";

    public static String getDeepLinkUriForNative(Uri uri) {
        if (uri == null) {
            return "";
        }
        return PMConstants.PAYTM_MONEY_APP_URI + uri.getPath();
    }

    public static String getPaytmLiteUserAgent(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PayUtility.PLATFORM, "android-lite");
            PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
            jSONObject.put(SFMiYa.COUNTLY_KEY_APP_VERSION, paytmMoneyManager.getAppVersion());
            jSONObject.put("device_id", Lx1jI.dhljW(context));
            jSONObject.put("model", Build.MANUFACTURER + "  " + Build.MODEL);
            jSONObject.put("os_version", Lx1jI.wzitIAJ8());
            jSONObject.put("user_id", paytmMoneyManager.getUserId(context));
            jSONObject.put("lite_version", str);
        } catch (Exception e10) {
            e10.getMessage();
        }
        return String.valueOf(jSONObject);
    }

    public static Integer getRandomNumber() {
        try {
            return Integer.valueOf(new SecureRandom().nextInt(1000) + 100);
        } catch (RuntimeException e10) {
            e10.getMessage();
            return 0;
        }
    }

    public static String getRequestId() {
        return getRandomNumber().toString() + getTimeStamp();
    }

    public static Long getTimeStamp() {
        try {
            return Long.valueOf(System.currentTimeMillis() / 1000);
        } catch (RuntimeException e10) {
            e10.getMessage();
            return 0L;
        }
    }

    public static long getUtcOffset() {
        return TimeZone.getDefault().getOffset(new Date().getTime()) / 60000;
    }
}
