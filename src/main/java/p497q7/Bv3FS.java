package p497q7;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.concurrent.internal.IXFl.pdEt;
import net.one97.paytm.locale.storage.LocaleDBContract;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p524r4.HicDZW;
import p648v7.AAnYcst;
import p648v7.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Bv3FS {
    public static String aXYSYCVY;
    public static String dUI84;
    public static String eLbhX59K;
    public static String eszJ2B0a;
    public static String ivfTYNl;
    public static String osx7Pl0E;
    public static String zDWsfFRp = FtRxP0tp.eszJ2B0a;
    public static MY3jR oZ7qYn = new AAnYcst();

    public static String aXYSYCVY(Context context) {
        if (context == null) {
            return "";
        }
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE);
        aXYSYCVY = LNd998w.wtGiK9b(context, SFMiYa.SESSION_ID, "");
        eszJ2B0a = LNd998w.d3penA(context);
        try {
            eLbhX59K = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
        }
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        String strMTWLV = LNd998w.mTWLV(context, telephonyManager);
        ivfTYNl = strMTWLV;
        try {
            ivfTYNl = URLEncoder.encode(strMTWLV, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.getMessage();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        if (ivfTYNl != null) {
            if (sb2.length() > 1) {
                sb2.append("&deviceIdentifier=" + ivfTYNl);
            } else {
                sb2.append("deviceIdentifier=" + ivfTYNl);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str.replaceAll(" ", "_"), "UTF-8");
            osx7Pl0E = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + osx7Pl0E);
                } else {
                    sb2.append("deviceManufacturer=" + osx7Pl0E);
                }
            }
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str2.replaceAll(" ", "_"), "UTF-8");
            dUI84 = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + dUI84);
                } else {
                    sb2.append("deviceName=" + dUI84);
                }
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        if (zDWsfFRp != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + zDWsfFRp);
            } else {
                sb2.append("client=" + zDWsfFRp);
            }
        }
        if (eLbhX59K != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + eLbhX59K);
            } else {
                sb2.append("version=" + eLbhX59K);
            }
        }
        if (q1ORKN(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String strMK94T = LNd998w.mK94T(context);
        String strGA0EO = LNd998w.gA0EO(context);
        long jEImdmIyv = LNd998w.eImdmIyv(context);
        boolean zJdF33N = LNd998w.jdF33N(context);
        if (TextUtils.isEmpty(strMK94T)) {
            strMK94T = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (TextUtils.isEmpty(strGA0EO)) {
            strGA0EO = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            } else {
                sb2.append("lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            }
            if (!zJdF33N) {
                sb2.append("&locIntegrity=false");
            }
        }
        String strRjljd6i = LNd998w.rjljd6i(context);
        if (strRjljd6i != null && strRjljd6i.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + strRjljd6i);
            } else {
                sb2.append("language=" + strRjljd6i);
            }
        }
        String strZ3luKc = LNd998w.z3luKc(context);
        if (strZ3luKc != null && strZ3luKc.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + strZ3luKc);
            } else {
                sb2.append("networkType=" + strZ3luKc);
            }
        }
        String strRjljd6i2 = rjljd6i();
        if (!TextUtils.isEmpty(rjljd6i())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + strRjljd6i2);
            } else {
                sb2.append("osVersion=" + strRjljd6i2);
            }
        }
        if (uTIfLNK0()) {
            String strZPJpxWz = LNd998w.zPJpxWz(context);
            if (TextUtils.isEmpty(strZPJpxWz)) {
                strZPJpxWz = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (strZPJpxWz != null && strZPJpxWz.trim().length() > 0) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + strZPJpxWz);
                } else {
                    sb2.append("locale=" + strZPJpxWz);
                }
            }
        }
        if (!TextUtils.isEmpty(FtRxP0tp.mTWLV)) {
            if (sb2.length() > 1) {
                sb2.append("&sdkVersion=" + FtRxP0tp.mTWLV);
            } else {
                sb2.append("sdkVersion=" + FtRxP0tp.mTWLV);
            }
        }
        if (!TextUtils.isEmpty(FtRxP0tp.yxejkub)) {
            if (sb2.length() > 1) {
                sb2.append("&sdkName=" + FtRxP0tp.yxejkub);
            } else {
                sb2.append("sdkName=" + FtRxP0tp.yxejkub);
            }
        }
        return sb2.toString();
    }

    public static Map dUI84(Context context, boolean z10) {
        String strD3penA;
        HashMap map = new HashMap();
        String strMTWLV = LNd998w.mTWLV(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
        if (strMTWLV != null) {
            map.put("deviceIdentifier", strMTWLV);
        }
        try {
            map.put("deviceManufacturer", oZ7qYn.eszJ2B0a().replaceAll(" ", "_"));
        } catch (Exception e10) {
            e10.getMessage();
        }
        try {
            map.put(PayUtility.DEVICE_NAME, oZ7qYn.aXYSYCVY().replaceAll(" ", "_"));
        } catch (Exception e11) {
            e11.getMessage();
        }
        if (z10 && (strD3penA = LNd998w.d3penA(context)) != null && strD3penA.length() > 0) {
            map.put("sso_token", strD3penA);
        }
        String str = zDWsfFRp;
        if (str != null) {
            map.put("client", str);
        }
        try {
            String strZPJpxWz = zPJpxWz(context);
            if (strZPJpxWz != null) {
                map.put("version", strZPJpxWz);
            }
        } catch (Exception e12) {
            Ac.HicDZW.zDWsfFRp(e12);
        }
        if (q1ORKN(context)) {
            map.put("playStore", "true");
        } else {
            map.put("playStore", SDKConstants.FALSE);
        }
        String strMK94T = LNd998w.mK94T(context);
        String strGA0EO = LNd998w.gA0EO(context);
        long jEImdmIyv = LNd998w.eImdmIyv(context);
        boolean zJdF33N = LNd998w.jdF33N(context);
        if (!com.paytm.network.MY3jR.eszJ2B0a(strMK94T) && !com.paytm.network.MY3jR.eszJ2B0a(strGA0EO)) {
            map.put(SDKConstants.LATITUDE, strMK94T);
            map.put("long", strGA0EO);
            map.put("locTime", String.valueOf(jEImdmIyv));
            if (!zJdF33N) {
                map.put(SFMiYa.LOCATION_INTEGRITY_KEY, SDKConstants.FALSE);
            }
        }
        String strRjljd6i = LNd998w.rjljd6i(context);
        if (strRjljd6i != null && strRjljd6i.trim().length() > 0) {
            map.put("language", strRjljd6i);
        }
        String strZ3luKc = LNd998w.z3luKc(context);
        if (strZ3luKc != null && strZ3luKc.trim().length() > 0) {
            map.put("networkType", strZ3luKc);
        }
        String strRjljd6i2 = rjljd6i();
        if (rjljd6i() != null && !com.paytm.network.MY3jR.eszJ2B0a(rjljd6i())) {
            map.put("osVersion", strRjljd6i2);
        }
        String strELbhX59K = BgOcqi.eLbhX59K(context);
        if (strELbhX59K != null) {
            Integer num = SFMiYa.LANGUAGE_MAP_ID.get(strELbhX59K);
            if (num == null || num.intValue() == 0) {
                num = 1;
            }
            map.put(LocaleDBContract.TABLE_LOCALE_DB_REFRESH.LANG_ID, String.valueOf(num));
        }
        if (uTIfLNK0()) {
            String strZPJpxWz2 = LNd998w.zPJpxWz(context);
            if (strZPJpxWz2 != null && strZPJpxWz2.isEmpty()) {
                strZPJpxWz2 = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (strZPJpxWz2 != null && strZPJpxWz2.trim().length() > 0) {
                map.put("locale", strZPJpxWz2);
            }
        }
        return map;
    }

    public static String eszJ2B0a(Context context, String str, String str2, String str3) {
        if (str != null && str2 != null && str3 != null) {
            try {
                try {
                    eLbhX59K = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                } catch (Exception e10) {
                    e10.getMessage();
                }
                Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter(str2, str3);
                String str4 = zDWsfFRp;
                if (str4 != null) {
                    builderAppendQueryParameter.appendQueryParameter("client", str4);
                }
                String str5 = eLbhX59K;
                if (str5 != null) {
                    builderAppendQueryParameter.appendQueryParameter("version", str5);
                }
                return builderAppendQueryParameter.build().toString();
            } catch (Exception e11) {
                e11.getMessage();
            }
        }
        return str;
    }

    public static String ivfTYNl(String str, Context context) {
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        if (systemService == null) {
            String strMTWLV = LNd998w.mTWLV(context, (TelephonyManager) systemService);
            ivfTYNl = strMTWLV;
            try {
                ivfTYNl = URLEncoder.encode(strMTWLV, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
            }
        } else {
            String strMTWLV2 = LNd998w.mTWLV(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
            ivfTYNl = strMTWLV2;
            try {
                ivfTYNl = URLEncoder.encode(strMTWLV2, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.getMessage();
            }
        }
        aXYSYCVY = LNd998w.wtGiK9b(context, SFMiYa.SESSION_ID, "");
        eszJ2B0a = LNd998w.d3penA(context);
        try {
            eLbhX59K = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            e12.getMessage();
        }
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder();
        Uri uri = Uri.parse(str);
        sb2.append(str);
        if (uri != null) {
            if (uri.getQuery() != null) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
        }
        String str4 = eszJ2B0a;
        if (str4 != null && !str4.equalsIgnoreCase("")) {
            sb2.append("sso_token=" + eszJ2B0a + "&");
        }
        if (ivfTYNl != null) {
            if (sb2.length() > 1) {
                sb2.append("deviceIdentifier=" + ivfTYNl);
            } else {
                sb2.append("deviceIdentifier=" + ivfTYNl);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str2.replaceAll(" ", "_"), "UTF-8");
            osx7Pl0E = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + osx7Pl0E);
                } else {
                    sb2.append("deviceManufacturer=" + osx7Pl0E);
                }
            }
        } catch (UnsupportedEncodingException e13) {
            e13.getMessage();
        } catch (Exception e14) {
            e14.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str3.replaceAll(" ", "_"), "UTF-8");
            dUI84 = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + dUI84);
                } else {
                    sb2.append("deviceName=" + dUI84);
                }
            }
        } catch (UnsupportedEncodingException e15) {
            e15.getMessage();
        } catch (Exception e16) {
            e16.getMessage();
        }
        if (zDWsfFRp != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + zDWsfFRp);
            } else {
                sb2.append("client=" + zDWsfFRp);
            }
        }
        if (eLbhX59K != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + eLbhX59K);
            } else {
                sb2.append("version=" + eLbhX59K);
            }
        }
        if (q1ORKN(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String strMK94T = LNd998w.mK94T(context);
        String strGA0EO = LNd998w.gA0EO(context);
        long jEImdmIyv = LNd998w.eImdmIyv(context);
        boolean zJdF33N = LNd998w.jdF33N(context);
        if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            } else {
                sb2.append("lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            }
            if (!zJdF33N) {
                sb2.append("&locIntegrity=false");
            }
        }
        String strRjljd6i = LNd998w.rjljd6i(context);
        if (strRjljd6i != null && strRjljd6i.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + strRjljd6i);
            } else {
                sb2.append("language=" + strRjljd6i);
            }
        }
        String strZ3luKc = LNd998w.z3luKc(context);
        if (strZ3luKc != null && strZ3luKc.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + strZ3luKc);
            } else {
                sb2.append("networkType=" + strZ3luKc);
            }
        }
        String strRjljd6i2 = rjljd6i();
        if (!TextUtils.isEmpty(rjljd6i())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + strRjljd6i2);
            } else {
                sb2.append("osVersion=" + strRjljd6i2);
            }
        }
        if (uTIfLNK0()) {
            String strZPJpxWz = LNd998w.zPJpxWz(context);
            if (TextUtils.isEmpty(strZPJpxWz)) {
                strZPJpxWz = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (strZPJpxWz != null && strZPJpxWz.trim().length() > 0) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + strZPJpxWz);
                } else {
                    sb2.append("locale=" + strZPJpxWz);
                }
            }
        }
        return sb2.toString();
    }

    public static JSONObject oZ7qYn(Context context) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            String strMTWLV = LNd998w.mTWLV(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
            jSONObject2.put("cookieId", SFMiYa.ORDER_SUMMARY_STATUS_NULL);
            jSONObject2.put("client", "androidapp");
            if (TextUtils.isEmpty(strMTWLV) || strMTWLV.trim().length() <= 0) {
                jSONObject2.put("deviceIdentifier", "");
            } else {
                jSONObject2.put("deviceIdentifier", URLEncoder.encode(strMTWLV, "UTF-8"));
            }
            String str = Build.MANUFACTURER;
            if (TextUtils.isEmpty(str) || str.trim().length() <= 0) {
                jSONObject2.put("deviceManufacturer", "");
            } else {
                jSONObject2.put("deviceManufacturer", URLEncoder.encode(str.replaceAll(" ", "_"), "UTF-8"));
            }
            String str2 = Build.MODEL;
            if (TextUtils.isEmpty(str2) || str2.trim().length() <= 0) {
                jSONObject2.put(PayUtility.DEVICE_NAME, "");
            } else {
                jSONObject2.put(PayUtility.DEVICE_NAME, URLEncoder.encode(str2.replaceAll(" ", "_"), "UTF-8"));
            }
            jSONObject2.put("ipAddress", CJRWalletConstants.WALLET_IP_ADDRESS_VALUE);
            String strZPJpxWz = LNd998w.zPJpxWz(context);
            if (TextUtils.isEmpty(strZPJpxWz)) {
                jSONObject2.put("language", SDKConstants.GA_LABEL_ENG_LANG);
            } else {
                jSONObject2.put("language", strZPJpxWz);
            }
            String strMK94T = LNd998w.mK94T(context);
            String strGA0EO = LNd998w.gA0EO(context);
            if (TextUtils.isEmpty(strMK94T) || TextUtils.isEmpty(strGA0EO)) {
                jSONObject2.put(SDKConstants.LATITUDE, "");
                jSONObject2.put("long", "");
            } else {
                jSONObject2.put(SDKConstants.LATITUDE, strMK94T);
                jSONObject2.put("long", strGA0EO);
            }
            jSONObject2.put("location", "India");
            jSONObject2.put("mappedDeviceFlag", "1");
            jSONObject2.put("mappedSimFlag", "1");
            String strZ3luKc = LNd998w.z3luKc(context);
            if (TextUtils.isEmpty(strZ3luKc) || TextUtils.isEmpty(strZ3luKc)) {
                jSONObject2.put("networkType", "");
            } else {
                jSONObject2.put("networkType", strZ3luKc);
            }
            String strRjljd6i = rjljd6i();
            if (TextUtils.isEmpty(strRjljd6i) || TextUtils.isEmpty(strRjljd6i)) {
                jSONObject2.put("osVersion", "");
            } else {
                jSONObject2.put("osVersion", strRjljd6i);
            }
            String str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            if (TextUtils.isEmpty(str3) || str3.trim().length() <= 0) {
                jSONObject2.put("version", "");
            } else {
                jSONObject2.put("version", str3);
            }
            if (q1ORKN(context)) {
                jSONObject2.put("playStore", true);
            } else {
                jSONObject2.put("playStore", false);
            }
            jSONObject2.put("User-Agent", SDKConstants.OS_TYPE);
            jSONObject.put("deviceInfo", jSONObject2);
            return jSONObject;
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
            return jSONObject;
        } catch (UnsupportedEncodingException e11) {
            e11.getMessage();
            return jSONObject;
        } catch (JSONException e12) {
            e12.getMessage();
            return jSONObject;
        }
    }

    public static String osx7Pl0E(String str, Context context) {
        if (str == null) {
            return str;
        }
        Object systemService = context.getSystemService(HicDZW.KEY_PHONE);
        if (systemService == null) {
            String strMTWLV = LNd998w.mTWLV(context, (TelephonyManager) systemService);
            ivfTYNl = strMTWLV;
            try {
                ivfTYNl = URLEncoder.encode(strMTWLV, "UTF-8");
            } catch (UnsupportedEncodingException e10) {
                e10.getMessage();
            }
        } else {
            String strMTWLV2 = LNd998w.mTWLV(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
            ivfTYNl = strMTWLV2;
            try {
                ivfTYNl = URLEncoder.encode(strMTWLV2, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.getMessage();
            }
        }
        aXYSYCVY = LNd998w.wtGiK9b(context, SFMiYa.SESSION_ID, "");
        try {
            eLbhX59K = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e12) {
            e12.getMessage();
        }
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        StringBuilder sb2 = new StringBuilder();
        try {
            Uri uri = Uri.parse(str);
            sb2.append(str);
            if (uri != null) {
                if (uri.getQuery() != null) {
                    sb2.append("&");
                } else {
                    sb2.append("?");
                }
            }
        } catch (Exception e13) {
            if (FtRxP0tp.zPJpxWz) {
                e13.getMessage();
            }
        }
        if (ivfTYNl != null) {
            if (sb2.length() > 1) {
                sb2.append("deviceIdentifier=" + ivfTYNl);
            } else {
                sb2.append("deviceIdentifier=" + ivfTYNl);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str2.replaceAll(" ", "_"), "UTF-8");
            osx7Pl0E = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + osx7Pl0E);
                } else {
                    sb2.append("deviceManufacturer=" + osx7Pl0E);
                }
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str3.replaceAll(" ", "_"), "UTF-8");
            dUI84 = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + dUI84);
                } else {
                    sb2.append("deviceName=" + dUI84);
                }
            }
        } catch (UnsupportedEncodingException e16) {
            e16.getMessage();
        } catch (Exception e17) {
            e17.getMessage();
        }
        if (!str.contains("client") && zDWsfFRp != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + zDWsfFRp);
            } else {
                sb2.append("client=" + zDWsfFRp);
            }
        }
        if (!str.contains("?version") && !str.contains("&version") && eLbhX59K != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + eLbhX59K);
            } else {
                sb2.append("version=" + eLbhX59K);
            }
        }
        if (q1ORKN(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String strMK94T = LNd998w.mK94T(context);
        String strGA0EO = LNd998w.gA0EO(context);
        long jEImdmIyv = LNd998w.eImdmIyv(context);
        boolean zJdF33N = LNd998w.jdF33N(context);
        if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
            if (sb2.length() > 1) {
                sb2.append("&lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            } else {
                sb2.append("lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            }
            if (!zJdF33N) {
                sb2.append("&locIntegrity=false");
            }
        }
        String strRjljd6i = LNd998w.rjljd6i(context);
        if (strRjljd6i != null && strRjljd6i.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + strRjljd6i);
            } else {
                sb2.append("language=" + strRjljd6i);
            }
        }
        String strZ3luKc = LNd998w.z3luKc(context);
        if (strZ3luKc != null && strZ3luKc.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + strZ3luKc);
            } else {
                sb2.append("networkType=" + strZ3luKc);
            }
        }
        String strRjljd6i2 = rjljd6i();
        if (!TextUtils.isEmpty(rjljd6i())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + strRjljd6i2);
            } else {
                sb2.append("osVersion=" + strRjljd6i2);
            }
        }
        if (uTIfLNK0()) {
            String strZPJpxWz = LNd998w.zPJpxWz(context);
            if (TextUtils.isEmpty(strZPJpxWz)) {
                strZPJpxWz = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (strZPJpxWz != null && strZPJpxWz.trim().length() > 0) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + strZPJpxWz);
                } else {
                    sb2.append("locale=" + strZPJpxWz);
                }
            }
        }
        return sb2.toString();
    }

    public static boolean q1ORKN(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return false;
            }
            String installerPackageName = packageManager.getInstallerPackageName(context.getPackageName());
            if (TextUtils.isEmpty(installerPackageName)) {
                return false;
            }
            return SFConstants.COM_ANDROID_VENDING.equalsIgnoreCase(installerPackageName);
        } catch (Exception unused) {
            return false;
        }
    }

    public static String qLLw0g(Context context) {
        try {
            if (eLbhX59K == null) {
                eLbhX59K = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e10.getMessage();
        }
        return eLbhX59K;
    }

    public static String rjljd6i() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean uTIfLNK0() {
        return true;
    }

    public static Map zDWsfFRp(Context context, boolean z10) {
        Uri uri = Uri.parse("http://www.paytm.com" + eLbhX59K(context, z10));
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        HashMap map = new HashMap();
        for (String str : queryParameterNames) {
            map.put(str, uri.getQueryParameter(str));
        }
        return map;
    }

    public static String zPJpxWz(Context context) {
        return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
    }

    public static String eLbhX59K(Context context, boolean z10) {
        String str;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE);
        aXYSYCVY = LNd998w.wtGiK9b(context, SFMiYa.SESSION_ID, "");
        eszJ2B0a = LNd998w.d3penA(context);
        try {
            eLbhX59K = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e10) {
            Ac.HicDZW.zDWsfFRp(e10);
        }
        String str2 = Build.MANUFACTURER;
        String str3 = Build.MODEL;
        String strMTWLV = LNd998w.mTWLV(context, telephonyManager);
        ivfTYNl = strMTWLV;
        try {
            ivfTYNl = URLEncoder.encode(strMTWLV, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.getMessage();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        if (z10 && (str = eszJ2B0a) != null && str.length() > 0) {
            sb2.append("sso_token=" + eszJ2B0a);
        }
        if (ivfTYNl != null) {
            if (sb2.length() > 1) {
                sb2.append("&deviceIdentifier=" + ivfTYNl);
            } else {
                sb2.append("deviceIdentifier=" + ivfTYNl);
            }
        }
        try {
            String strEncode = URLEncoder.encode(str2.replaceAll(" ", "_"), "UTF-8");
            osx7Pl0E = strEncode;
            if (strEncode != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceManufacturer=" + osx7Pl0E);
                } else {
                    sb2.append("deviceManufacturer=" + osx7Pl0E);
                }
            }
        } catch (UnsupportedEncodingException e12) {
            e12.getMessage();
        } catch (Exception e13) {
            e13.getMessage();
        }
        try {
            String strEncode2 = URLEncoder.encode(str3.replaceAll(" ", "_"), "UTF-8");
            dUI84 = strEncode2;
            if (strEncode2 != null) {
                if (sb2.length() > 1) {
                    sb2.append("&deviceName=" + dUI84);
                } else {
                    sb2.append("deviceName=" + dUI84);
                }
            }
        } catch (UnsupportedEncodingException e14) {
            e14.getMessage();
        } catch (Exception e15) {
            e15.getMessage();
        }
        if (zDWsfFRp != null) {
            if (sb2.length() > 1) {
                sb2.append("&client=" + zDWsfFRp);
            } else {
                sb2.append("client=" + zDWsfFRp);
            }
        }
        if (eLbhX59K != null) {
            if (sb2.length() > 1) {
                sb2.append("&version=" + eLbhX59K);
            } else {
                sb2.append("version=" + eLbhX59K);
            }
        }
        if (q1ORKN(context)) {
            if (sb2.length() > 1) {
                sb2.append("&playStore=true");
            } else {
                sb2.append("playStore=true");
            }
        } else if (sb2.length() > 1) {
            sb2.append("&playStore=false");
        } else {
            sb2.append("playStore=false");
        }
        String strMK94T = LNd998w.mK94T(context);
        String strGA0EO = LNd998w.gA0EO(context);
        long jEImdmIyv = LNd998w.eImdmIyv(context);
        boolean zJdF33N = LNd998w.jdF33N(context);
        if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
            if (sb2.length() > 1) {
                sb2.append(pdEt.iOOUdxJZI + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            } else {
                sb2.append("lat=" + strMK94T + "&long" + SFMiYa.EQUAL_TO + strGA0EO + "&locTime" + SFMiYa.EQUAL_TO + jEImdmIyv);
            }
            if (!zJdF33N) {
                sb2.append("&locIntegrity=false");
            }
        }
        String strRjljd6i = LNd998w.rjljd6i(context);
        if (strRjljd6i != null && strRjljd6i.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&language=" + strRjljd6i);
            } else {
                sb2.append("language=" + strRjljd6i);
            }
        }
        String strZ3luKc = LNd998w.z3luKc(context);
        if (strZ3luKc != null && strZ3luKc.trim().length() > 0) {
            if (sb2.length() > 1) {
                sb2.append("&networkType=" + strZ3luKc);
            } else {
                sb2.append("networkType=" + strZ3luKc);
            }
        }
        String strRjljd6i2 = rjljd6i();
        if (!TextUtils.isEmpty(rjljd6i())) {
            if (sb2.length() > 1) {
                sb2.append("&osVersion=" + strRjljd6i2);
            } else {
                sb2.append("osVersion=" + strRjljd6i2);
            }
        }
        String strELbhX59K = BgOcqi.eLbhX59K(context);
        if (strELbhX59K != null) {
            Integer num = SFMiYa.LANGUAGE_MAP_ID.get(strELbhX59K);
            if (num == null || num.intValue() == 0) {
                num = 1;
            }
            sb2.append("&lang_id=");
            sb2.append(num);
        }
        if (uTIfLNK0()) {
            String strZPJpxWz = LNd998w.zPJpxWz(context);
            if (TextUtils.isEmpty(strZPJpxWz)) {
                strZPJpxWz = SDKConstants.GA_LABEL_ENG_LANG;
            }
            if (strZPJpxWz != null && strZPJpxWz.trim().length() > 0) {
                if (sb2.length() > 1) {
                    sb2.append("&locale=" + strZPJpxWz);
                } else {
                    sb2.append("locale=" + strZPJpxWz);
                }
            }
        }
        if (!TextUtils.isEmpty(FtRxP0tp.mTWLV)) {
            if (sb2.length() > 1) {
                sb2.append("&sdkVersion=" + FtRxP0tp.mTWLV);
            } else {
                sb2.append("sdkVersion=" + FtRxP0tp.mTWLV);
            }
        }
        if (!TextUtils.isEmpty(FtRxP0tp.yxejkub)) {
            if (sb2.length() > 1) {
                sb2.append("&sdkName=" + FtRxP0tp.yxejkub);
            } else {
                sb2.append("sdkName=" + FtRxP0tp.yxejkub);
            }
        }
        String strDUI84 = BgOcqi.dUI84(context);
        if (!TextUtils.isEmpty(strDUI84)) {
            if (sb2.length() > 1) {
                sb2.append("&s_lang_id=" + SFMiYa.LANGUAGE_MAP_ID.get(strDUI84));
                sb2.append("&s_locale=" + LNd998w.qLLw0g(strDUI84));
            } else {
                sb2.append("s_lang_id=" + SFMiYa.LANGUAGE_MAP_ID.get(strDUI84));
                sb2.append("&s_locale=" + LNd998w.qLLw0g(strDUI84));
            }
        }
        String strWsnPLH = Lx1jI.wsnPLH(context);
        if (!TextUtils.isEmpty(strWsnPLH)) {
            if (sb2.length() > 1) {
                sb2.append("&cCode=" + strWsnPLH);
            } else {
                sb2.append("cCode=" + strWsnPLH);
            }
        }
        return sb2.toString();
    }
}
