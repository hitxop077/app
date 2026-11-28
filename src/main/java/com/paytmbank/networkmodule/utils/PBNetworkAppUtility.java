package com.paytmbank.networkmodule.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class PBNetworkAppUtility {
    private static final String HMAC_SHA1_ALGORITHM = "HmacSHA1";
    private static String TAG = "CJRAppUtility";

    public static ActivityManager.MemoryInfo getAvailableMemory(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }

    public static boolean getAvailableMemoryStatusIsLow(Context context) {
        return getAvailableMemory(context).lowMemory;
    }

    public static int getOSVersion() {
        return Build.VERSION.SDK_INT;
    }

    public static boolean isNetworkAvailable(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            return Build.VERSION.SDK_INT >= 29 ? isNetworkAvailableApi29(connectivityManager) : isNetworkAvailable(connectivityManager);
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean isNetworkAvailableApi29(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    public static void log(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextUtils.isEmpty(str2);
    }

    public static String getSignedExpressCheckoutURL(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        String str3 = null;
        if (str != null) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            stringBuffer.append(str2 + "\n" + lValueOf + "\n" + str);
            StringBuilder sb2 = new StringBuilder("");
            sb2.append((Object) stringBuffer);
            log(unxpZGuGQEiNMG.kNoztcxn, sb2.toString());
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(PBNetworkModule.HMAC_CLIENT_SECRET.getBytes(), HMAC_SHA1_ALGORITHM);
                Mac mac = Mac.getInstance(HMAC_SHA1_ALGORITHM);
                mac.init(secretKeySpec);
                byte[] bArrDoFinal = mac.doFinal(stringBuffer.toString().getBytes());
                String strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
                log("K-HMAC", "HEX:" + bArrDoFinal.toString() + "BASE64:" + strEncodeToString + "ENCOADED URL:" + URLEncoder.encode(strEncodeToString, "UTF-8"));
                str3 = str + "&timestamp=" + lValueOf + "&signature=" + URLEncoder.encode(strEncodeToString, "UTF-8");
                log("FinalUrl", "" + str3);
                return str3;
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
            } catch (IllegalStateException e11) {
                e11.getMessage();
            } catch (InvalidKeyException e12) {
                e12.getMessage();
            } catch (NoSuchAlgorithmException e13) {
                e13.getMessage();
            } catch (Exception e14) {
                e14.getMessage();
            }
        }
        return str3;
    }

    public static boolean isNetworkAvailable(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}
