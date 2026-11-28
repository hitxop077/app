package p497q7;

import Ac.Bv3FS;
import Ac.HicDZW;
import C6.AAnYcst;
import android.app.Activity;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.CallLog;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import java.io.File;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import org.json.JSONException;
import org.json.JSONObject;
import p648v7.RFQ3AA8;
import p648v7.W7Cnq5;
import uchv3v.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class LNd998w {
    public static String aXYSYCVY = null;
    public static String dUI84 = null;
    public static String eLbhX59K = null;
    public static String eszJ2B0a = "ApplaunchUtility";
    public static String ivfTYNl = null;
    public static String oZ7qYn = null;
    public static String osx7Pl0E = null;
    public static long qLLw0g = 0;
    public static String rjljd6i = null;
    public static String zDWsfFRp = null;
    public static boolean zPJpxWz = true;

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        FRESH,
        BACKGROUND
    }

    public static void aB0u11(Boolean bool) {
        AL02fFI.eszJ2B0a.aXYSYCVY(bool.booleanValue());
    }

    public static String aNB31q(Context context, String str) {
        return context != null ? AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo(str, "", true) : "";
    }

    public static HashMap aXYSYCVY(HashMap map, Context context) {
        map.put("sso_token", d3penA(context));
        return map;
    }

    public static Boolean ajI4U(Context context) {
        return e13FQ6();
    }

    public static Boolean akPTh9t() {
        return Boolean.valueOf(AL02fFI.eszJ2B0a.eszJ2B0a());
    }

    public static void asrpyB(Context context, MY3jR mY3jR, long j10) {
        if (qLLw0g == 0 || System.currentTimeMillis() - qLLw0g <= j10 * 60000) {
            return;
        }
        k1RnCK1W(context, mY3jR);
    }

    public static void ax4dV(Context context, String str, String str2) {
        if (context != null) {
            AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).wtGiK9b(str, str2, false);
        }
    }

    public static boolean baBvqf(ConnectivityManager connectivityManager) {
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities == null) {
            return false;
        }
        return networkCapabilities.hasCapability(12);
    }

    public static String bsO5Vo(Context context) {
        if (context == null) {
            return null;
        }
        String strWtGiK9b = wtGiK9b(context, "email", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String bzHsCEa(Context context, String str) {
        String strWtGiK9b = wtGiK9b(context, "userId", "");
        pIeOLUO0(context, strWtGiK9b, str);
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String c1pvtY(Context context) {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress()) {
                        return Formatter.formatIpAddress(inetAddressNextElement.hashCode());
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static void cNOKsX(boolean z10) {
        zPJpxWz = z10;
    }

    public static String ceTXybVl(Context context) {
        if (context == null) {
            return null;
        }
        return SFMiYa.USER_PROFILE_PIC_BASE_PATH + context.getPackageName();
    }

    public static boolean cn2fu(Context context) {
        return gbFHS2(context, new RFQ3AA8());
    }

    public static String d3penA(Context context) {
        if (context == null) {
            return null;
        }
        String strWtGiK9b = wtGiK9b(context, "sso_token=", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String dUI84(Context context, String str) {
        return eLbhX59K(rrOpSI(context) + str);
    }

    public static boolean dhljW(Context context) {
        if (context == null) {
            return false;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            return Build.VERSION.SDK_INT >= 29 ? baBvqf(connectivityManager) : pXVfQS(connectivityManager);
        } catch (SecurityException e10) {
            if (FtRxP0tp.eLbhX59K() != null) {
                FtRxP0tp.eLbhX59K().ivfTYNl(context, "", e10.getMessage(), "isNetworkAvailable");
            }
            e10.getMessage();
            return false;
        }
    }

    public static Boolean e13FQ6() {
        return Boolean.FALSE;
    }

    public static long eImdmIyv(Context context) {
        if (context != null) {
            try {
                return nyeBEo(context, SFMiYa.PREF_KEY_LAST_LOCATION_TIME);
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return 0L;
    }

    public static String eLbhX59K(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            int length = bArrDigest.length;
            StringBuilder sb2 = new StringBuilder(length << 1);
            for (int i10 = 0; i10 < length; i10++) {
                sb2.append(Character.forDigit((bArrDigest[i10] & 240) >> 4, 16));
                sb2.append(Character.forDigit(bArrDigest[i10] & 15, 16));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            if (!Lx1jI.jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public static Integer eTQUrp(Context context, String str) {
        if (context != null) {
            return Integer.valueOf(AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).rJCQt16(str, 0, false));
        }
        return 0;
    }

    public static String egsKh(Context context) {
        if (context == null) {
            return null;
        }
        String strWtGiK9b = wtGiK9b(context, SFMiYa.KEY_PROFILE_IMAGE, "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String eszJ2B0a(Context context, String str) {
        return Bv3FS.osx7Pl0E(str, context);
    }

    public static int f4bPf(Context context) {
        return ydGaB1bU((Activity) context) / 16;
    }

    public static String fIz14cTt() {
        String str = eLbhX59K;
        return str == null ? FtRxP0tp.osx7Pl0E : str;
    }

    public static String fk0tr(Context context) {
        if (context == null) {
            return null;
        }
        String strWtGiK9b = wtGiK9b(context, "mobile", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String gA0EO(Context context) {
        if (context != null) {
            try {
                return wtGiK9b(context, SFMiYa.PREF_KEY_LONGITUDE, "");
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return "";
    }

    public static String gOqrBax(Context context) {
        String strWtGiK9b = wtGiK9b(context, "userId", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static boolean gbFHS2(Context context, W7Cnq5 w7Cnq5) {
        ArrayList<String> arrayListPGHyP = pGHyP(osx7Pl0E, oZ7qYn);
        ArrayList<String> arrayListPGHyP2 = pGHyP(dUI84, rjljd6i);
        if (arrayListPGHyP.isEmpty()) {
            HicDZW.zDWsfFRp(new ExceptionInInitializerError("Please set root path via #ApplaunchUtility.setRootPath()"));
        }
        for (String str : arrayListPGHyP) {
            if (w7Cnq5.eszJ2B0a(str)) {
                if (FtRxP0tp.eLbhX59K() == null) {
                    return true;
                }
                ivfTYNl = str;
                FtRxP0tp.eLbhX59K().ivfTYNl(context, "Root Path", "Root detected at :" + str, "RootDetection");
                return true;
            }
        }
        for (String str2 : arrayListPGHyP2) {
            if (w7Cnq5.eszJ2B0a(str2) && FtRxP0tp.eLbhX59K() != null) {
                FtRxP0tp.eLbhX59K().ivfTYNl(context, "Root Path Experiment", "Root detected at :" + str2, "RootDetection");
            }
        }
        return false;
    }

    public static String hOK23P5(Context context, TelephonyManager telephonyManager) {
        if (!TextUtils.isEmpty(aXYSYCVY)) {
            return aXYSYCVY;
        }
        String strOZ7qYn = XR9Xco.eszJ2B0a.oZ7qYn(context);
        aXYSYCVY = strOZ7qYn;
        return strOZ7qYn;
    }

    public static boolean htsFy(Context context) {
        try {
            return N1vNRFSd.jAM6dcNA().rjljd6i(context) == 0;
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
            return false;
        }
    }

    public static boolean iQPti(Context context) {
        if (context != null) {
            AAnYcst aAnYcstMTWLV = AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
            String strBsO5Vo = aAnYcstMTWLV.bsO5Vo("sso_token=", "", false);
            if (strBsO5Vo != null && strBsO5Vo.equals("")) {
                strBsO5Vo = null;
            }
            if (FtRxP0tp.eLbhX59K() != null && FtRxP0tp.eLbhX59K().zDWsfFRp()) {
                return (strBsO5Vo == null || aAnYcstMTWLV.qLLw0g(SFMiYa.IS_USER_SESSION_EXPIRED, false, false)) ? false : true;
            }
            if (strBsO5Vo != null) {
                return true;
            }
        }
        return false;
    }

    public static void ivfTYNl() {
        AXWzg4r.dUI84();
    }

    public static Locale jAM6dcNA(Context context) {
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        locale.getDisplayLanguage();
        locale.toString();
        locale.getLanguage();
        return locale;
    }

    public static ArrayList jNLC3lHE(Context context) {
        return new ArrayList();
    }

    public static boolean jdF33N(Context context) {
        if (context != null) {
            try {
                return AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(SFMiYa.LOCATION_INTEGRITY_KEY, true, false);
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return true;
    }

    public static void k1RnCK1W(Context context, MY3jR mY3jR) {
        mY3jR.toString();
        if (context != null) {
            HashMap map = new HashMap();
            map.put("event_category", "app_open");
            map.put("event_action", "network=" + z3luKc(context) + ";root_status=" + qCP0O(context));
            map.put("event_label", "network_provider=" + n84TFkA9(context) + ";current_language=" + q1ORKN(context) + ";" + SFMiYa.DEVICE_LANGUAGE + rJCQt16(context));
            map.put("network=", z3luKc(context));
            map.put("root_status=", Boolean.valueOf(qCP0O(context)));
            map.put("network_provider=", n84TFkA9(context));
            map.put("current_language=", q1ORKN(context));
            map.put("event_label2", rJCQt16(context));
            Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.eszJ2B0a;
            map.put("event_label3", jg4Z0Io9.eszJ2B0a(context));
            map.put("event_label4", Boolean.valueOf(jg4Z0Io9.eLbhX59K(context)));
            map.put("event_label5", Boolean.valueOf(jg4Z0Io9.aXYSYCVY(context)));
            Objects.toString(map.get("event_label3"));
            Objects.toString(map.get("event_label4"));
            Objects.toString(map.get("event_label5"));
            map.put("vertical_name", "app_open");
            map.put("screenName", Ac.RFQ3AA8.GTM_KEY_SCREEN_APP_OPEN);
            map.put(SFMiYa.APP_LAUNCH_TYPE, mY3jR.toString().toLowerCase());
            FtRxP0tp.eLbhX59K().sendCustomEventWithMap("custom_event", map, context);
            FtRxP0tp.eLbhX59K().sendOpenScreenWithDeviceInfo("/", "/", context);
            qLLw0g = System.currentTimeMillis();
        }
    }

    public static boolean kOOHmYh(Context context) {
        List<String> allProviders;
        try {
            LocationManager locationManager = (LocationManager) context.getSystemService("location");
            if (locationManager == null || (allProviders = locationManager.getAllProviders()) == null) {
                return false;
            }
            return allProviders.contains("gps");
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
            return false;
        }
    }

    public static int m7KrVcu(Context context) throws Settings.SettingNotFoundException {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "boot_count");
        } catch (Exception e10) {
            throw new Settings.SettingNotFoundException(e10.getMessage());
        }
    }

    public static String mK94T(Context context) {
        if (context != null) {
            try {
                return wtGiK9b(context, SFMiYa.PREF_KEY_LATITUDE, "");
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return "";
    }

    public static String mTWLV(Context context, TelephonyManager telephonyManager) {
        String strReplaceAll = (Build.MANUFACTURER + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Build.MODEL + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + hOK23P5(context, telephonyManager)).replaceAll(" ", "");
        String str = eszJ2B0a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Device identifier is : ");
        sb2.append(strReplaceAll);
        rCZ0V(str, sb2.toString());
        return strReplaceAll;
    }

    public static int myMyVU(Context context) {
        return ydGaB1bU((Activity) context) / 32;
    }

    public static String n84TFkA9(Context context) {
        return ((TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE)).getNetworkOperatorName();
    }

    public static void nZaGFW(String str) {
        eLbhX59K = str;
    }

    public static long nyeBEo(Context context, String str) {
        if (context != null) {
            return AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).rtsRj(str, 0L, false);
        }
        return 0L;
    }

    public static boolean oFBLnx7(Context context) {
        if (context != null) {
            return AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(SFMiYa.KEY_PROFILE_PIC_UPDATE, false, false);
        }
        return false;
    }

    public static String oZ7qYn(Context context) {
        if (context == null) {
            return null;
        }
        String strWtGiK9b = wtGiK9b(context, SFMiYa.KEY_ADVERTISING_ID, "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static boolean oqgjooY() {
        return true;
    }

    public static int osx7Pl0E(int i10) {
        try {
            return (int) (i10 * Resources.getSystem().getDisplayMetrics().density);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static String oyaOvpOs() {
        String str = Build.MANUFACTURER;
        try {
            return URLEncoder.encode(str, Constants.PROTOCOL_CHARSET);
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public static ArrayList pGHyP(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            if (TextUtils.isEmpty(str)) {
                return new ArrayList();
            }
            String[] strArr = (String[]) new Gson().fromJson(str, String[].class);
            String[] strArrSplit = str2.split(",");
            for (String str3 : strArr) {
                if (str3.endsWith("/")) {
                    for (String str4 : strArrSplit) {
                        arrayList.add(str3 + str4);
                    }
                } else {
                    arrayList.add(str3);
                }
            }
            arrayList.toString();
            return arrayList;
        } catch (Exception unused) {
            return new ArrayList();
        }
    }

    public static void pIeOLUO0(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str) || FtRxP0tp.eLbhX59K() == null) {
            return;
        }
        FtRxP0tp.eLbhX59K().ivfTYNl(context, "getUserId is " + str + " for " + str2, "getUserId observed null or empty", "event_cust_id_from_getUserId");
    }

    public static boolean pXVfQS(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public static void pv6OM(Context context, String str, String str2) {
        rCZ0V(eszJ2B0a, "setSharedPref : Context : " + context);
        if (context != null) {
            AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).wtGiK9b(str, str2, true);
        }
    }

    public static String q1ORKN(Context context) {
        if (context == null) {
            return "English";
        }
        String strRjljd6i = rjljd6i(context);
        if (TextUtils.isEmpty(strRjljd6i)) {
            return "English";
        }
        strRjljd6i.getClass();
        switch (strRjljd6i) {
            case "bn":
                return "Bangla";
            case "gu":
                return "Gujarati";
            case "hi":
                return "Hindi";
            case "kn":
                return "Kannada";
            case "ml":
                return "Malayalam";
            case "mr":
                return "Marathi";
            case "or":
                return "Odia";
            case "pa":
                return "Punjabi";
            case "ta":
                return "Tamil";
            case "te":
                return "Telugu";
            case "hi_Latn":
                return "Hinglish";
            default:
                return "English";
        }
    }

    public static boolean qCP0O(Context context) {
        return AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(SFMiYa.IS_DEVICE_ROOTED, false, false);
    }

    public static String qLLw0g(String str) {
        if (str.contains("-IN")) {
            return str;
        }
        return str + "-IN";
    }

    public static void rE2D9ww(Context context) {
        if (zPJpxWz) {
            int appStandbyBucket = Build.VERSION.SDK_INT >= 28 ? ((UsageStatsManager) context.getSystemService("usagestats")).getAppStandbyBucket() : 0;
            Bv3FS.eszJ2B0a.osx7Pl0E(context, SFMiYa.STANDBY_BUCKET, String.valueOf(appStandbyBucket));
            AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).eTQUrp(SFMiYa.STANDBY_BUCKET, appStandbyBucket, false);
        }
    }

    public static String rJCQt16(Context context) {
        Locale localeJAM6dcNA = jAM6dcNA(context);
        localeJAM6dcNA.getDisplayLanguage();
        localeJAM6dcNA.toString();
        localeJAM6dcNA.getLanguage();
        return localeJAM6dcNA.toString();
    }

    public static String rjljd6i(Context context) {
        return BgOcqi.eLbhX59K(context);
    }

    public static String rrOpSI(Context context) {
        if (!TextUtils.isEmpty(aXYSYCVY)) {
            return aXYSYCVY;
        }
        String strOZ7qYn = XR9Xco.eszJ2B0a.oZ7qYn(context);
        aXYSYCVY = strOZ7qYn;
        return strOZ7qYn;
    }

    public static String rtsRj() {
        String str = Build.MODEL;
        try {
            return URLEncoder.encode(str, Constants.PROTOCOL_CHARSET);
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public static String sMxPLer(Context context) {
        String strWtGiK9b = wtGiK9b(context, SFMiYa.KEY_ENC_USER_ID, "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static int sVizei(Context context) {
        if (context != null) {
            try {
                return eTQUrp(context, SFMiYa.STANDBY_BUCKET).intValue();
            } catch (Exception e10) {
                if (Lx1jI.jAM6dcNA) {
                    e10.getMessage();
                }
            }
        }
        return 0;
    }

    public static void sgCXktTD(String str, String str2) {
        osx7Pl0E = str;
        oZ7qYn = str2;
    }

    public static int sgXstV(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static boolean supclA() {
        String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
        for (int i10 = 0; i10 < 8; i10++) {
            if (new File(strArr[i10] + SFMiYa.BINARY_SU).exists()) {
                return true;
            }
        }
        return false;
    }

    public static void u4hrVG5i(String str) {
        zDWsfFRp = str;
    }

    public static HashMap uTIfLNK0(Date date, Context context) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map = new HashMap();
        try {
            Cursor cursorQuery = context.getContentResolver().query(CallLog.Calls.CONTENT_URI, null, null, null, "date DESC");
            int columnIndex = cursorQuery.getColumnIndex("number");
            int columnIndex2 = cursorQuery.getColumnIndex("date");
            int columnIndex3 = cursorQuery.getColumnIndex("type");
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(columnIndex);
                String string2 = cursorQuery.getString(columnIndex2);
                String string3 = cursorQuery.getString(columnIndex3);
                if (!wZvYQ(date, new Date(Long.valueOf(string2).longValue()))) {
                    break;
                }
                int i10 = Integer.parseInt(string3);
                if (i10 != 1) {
                    if (i10 == 2 && !arrayList2.contains(string) && arrayList2.size() <= 3) {
                        arrayList2.add(string);
                    }
                } else if (!arrayList.contains(string) && arrayList.size() <= 3) {
                    if (string != null) {
                        if (string.startsWith("0", 0)) {
                            string = string.substring(1);
                        } else if (string.startsWith("91") && string.length() > 10) {
                            string = string.substring(2);
                        } else if (string.startsWith("+91")) {
                            string = string.substring(3);
                        }
                    }
                    arrayList.add(string);
                }
            }
            map.put(1, arrayList);
            map.put(2, arrayList2);
            cursorQuery.close();
            return map;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String uYRSwDm() {
        String str = zDWsfFRp;
        return str == null ? FtRxP0tp.dUI84 : str;
    }

    public static boolean wZvYQ(Date date, Date date2) {
        long time = date.getTime() - date2.getTime();
        PrintStream printStream = System.out;
        date.toString();
        printStream.getClass();
        PrintStream printStream2 = System.out;
        date2.toString();
        printStream2.getClass();
        System.out.getClass();
        long j10 = time % BonusExtensionDefaults.MILLIS_PER_DAY;
        long j11 = j10 / BonusExtensionDefaults.MILLIS_PER_HOUR;
        return (j11 == 1 && (j10 % BonusExtensionDefaults.MILLIS_PER_HOUR) / 60000 == 0) || j11 < 1;
    }

    public static String wtGiK9b(Context context, String str, String str2) {
        return context != null ? AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo(str, str2, false) : "";
    }

    public static boolean yRhi0ouT(Context context) {
        if (context != null) {
            return AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(SFMiYa.IS_USER_SESSION_EXPIRED, false, false);
        }
        return false;
    }

    public static int ydGaB1bU(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (activity == null || activity.isFinishing()) {
            return 0;
        }
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static Map yiLiUsMh(Context context, String str) {
        HashMap map = new HashMap();
        String strWtGiK9b = wtGiK9b(context, SFMiYa.USER_ATTRIBUTE_INFO, "");
        if (str != null && strWtGiK9b != null) {
            String[] strArrSplit = str.split(",");
            Arrays.toString(strArrSplit);
            try {
                JSONObject jSONObject = new JSONObject(strWtGiK9b);
                for (String str2 : strArrSplit) {
                    String lowerCase = str2.toLowerCase();
                    if (jSONObject.has(lowerCase)) {
                        map.put(str2, jSONObject.optString(lowerCase));
                    }
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        return map;
    }

    public static String yxejkub(Context context) {
        String strAXYSYCVY = XR9Xco.eszJ2B0a.aXYSYCVY(context);
        return strAXYSYCVY == null ? "2k3k4k34k3k" : strAXYSYCVY;
    }

    public static String z3luKc(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    int subtype = activeNetworkInfo.getSubtype();
                    if (Build.VERSION.SDK_INT >= 31 && RkdvoZ.oZ7qYn()) {
                        return "5G";
                    }
                    switch (subtype) {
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
                        case 18:
                        case 19:
                            return "4G";
                        case 16:
                        case 17:
                        default:
                            return null;
                        case 20:
                            return "5G";
                    }
                }
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static int zDWsfFRp(Context context) {
        switch (context.getResources().getDisplayMetrics().densityDpi) {
            case 120:
            case easypay.manager.Constants.ACTION_NB_PREVIOUS_BTN_CLICKED /* 160 */:
                return 1;
            case 240:
                return 2;
            case 280:
            case 320:
                return 3;
            case 360:
            case 400:
            case 420:
            case 480:
                return 4;
            case 560:
            case 640:
                return 5;
            default:
                return 4;
        }
    }

    public static String zPJpxWz(Context context) {
        String strRjljd6i = rjljd6i(context);
        if (strRjljd6i.contains("-IN")) {
            return strRjljd6i;
        }
        return strRjljd6i + "-IN";
    }

    public static HashMap zgyCN88q() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        return map;
    }

    public static boolean zlPyDfl() {
        return true;
    }

    public static void rCZ0V(String str, String str2) {
    }
}
