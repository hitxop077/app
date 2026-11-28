package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.view.Display;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import java.net.URLEncoder;
import java.util.Locale;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.storefront.utils.LogUtils;
import p497q7.BgOcqi;
import p497q7.SFMiYa;
import p497q7.XR9Xco;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRAppCommonUtility {
    private static String TAG = "paytm";

    public static String getAppLanguage(Context context) {
        return BgOcqi.eLbhX59K(context);
    }

    public static String getAppLanguageISOFormat(Context context) {
        String appLanguage = getAppLanguage(context);
        if (appLanguage.contains("-IN")) {
            return appLanguage;
        }
        return appLanguage + "-IN";
    }

    public static Point getAppUsableScreenSize(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point;
    }

    public static String getDeviceIdentifier(Context context, TelephonyManager telephonyManager) {
        String strReplace = (Build.MANUFACTURER + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Build.MODEL + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + getUniqueDeviceId(context, telephonyManager)).replace(" ", "");
        String str = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Device identifier is : ");
        sb2.append(strReplace);
        log(str, sb2.toString());
        return strReplace;
    }

    public static String getDeviceModelName() {
        String str = Build.MODEL;
        try {
            return URLEncoder.encode(str, Constants.PROTOCOL_CHARSET);
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public static String getDeviceName() {
        String str = Build.MANUFACTURER;
        try {
            return URLEncoder.encode(str, Constants.PROTOCOL_CHARSET);
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public static String getDisplayName(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("display_name", "", true);
    }

    public static String getEmail(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("email", "", true);
    }

    public static String getImeiNumber(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return p497q7.LNd998w.yxejkub(context);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String getLocale() {
        if (BgOcqi.aXYSYCVY() == 1) {
            return SDKConstants.GA_LABEL_ENG_LANG;
        }
        return Locale.getDefault().getLanguage() + "-IN";
    }

    public static String getMobile(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("mobile", "", true);
    }

    public static Point getNavigationBarSize(Context context) {
        Point appUsableScreenSize = getAppUsableScreenSize(context);
        return (ViewConfiguration.get(context).hasPermanentMenuKey() || appUsableScreenSize.y != getRealScreenSize(context).y) ? new Point() : new Point(appUsableScreenSize.x, getNavigationBatHeight(context));
    }

    public static int getNavigationBatHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static String getNetworkType(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    switch (activeNetworkInfo.getSubtype()) {
                        case 1:
                        case 2:
                        case 4:
                        case 7:
                        case 11:
                            return "2G";
                        case 3:
                        case 5:
                        case 6:
                        case 8:
                        case 9:
                        case 10:
                        case 12:
                        case 14:
                        case 15:
                            return "3G";
                        case 13:
                            return "4G";
                        default:
                            return null;
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static Point getRealScreenSize(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point;
    }

    public static int getScreenGridUnit(Context context) {
        return CJRAppUtility.getScreenWidth((Activity) context) / 16;
    }

    public static String getSimSerialNumber(Context context) {
        if (context == null) {
            return null;
        }
        try {
            C6.AAnYcst pref = MallSecuredPrefUtil.getPref(context.getApplicationContext());
            String strBsO5Vo = pref.bsO5Vo("simSerial", "", true);
            if (!TextUtils.isEmpty(strBsO5Vo)) {
                return strBsO5Vo;
            }
            String strYxejkub = p497q7.LNd998w.yxejkub(context);
            pref.wtGiK9b("simSerial", strYxejkub, true);
            return strYxejkub;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String getUniqueDeviceId(Context context, TelephonyManager telephonyManager) {
        return XR9Xco.eszJ2B0a.oZ7qYn(context);
    }

    public static String getUserId(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("userId", "", true);
    }

    public static boolean isNetworkAvailable(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public static boolean isPaytmDeeplink(String str) {
        return str.startsWith("paytmmp://") || str.startsWith(SFMiYa.DEEPLINK_SCHEMA_PAYTM_MALL);
    }

    public static void log(String str, String str2) {
        LogUtils.d(str, str2);
    }
}
