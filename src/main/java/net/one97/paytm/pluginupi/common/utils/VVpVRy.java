package net.one97.paytm.pluginupi.common.utils;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.JsonObject;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.lang.reflect.Field;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class VVpVRy {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (VVpVRy.mK94T() != null) {
                VVpVRy.mK94T().getWindow().setFlags(8192, 8192);
            }
        }
    }

    public static void aNB31q(ImageView imageView, String str, Context context, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && str.contains("ICIC")) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, p363lp.LNd998w.icici_bank_logo));
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("UPI")) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, p363lp.LNd998w.ic_bhim));
            return;
        }
        if (URLUtil.isValidUrl(str)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(imageView.getContext()).bJd1xA(str2, str3).pIeOLUO0(str);
            int i10 = p363lp.LNd998w.ic_mt_default_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(imageView);
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO1 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(imageView.getContext()).bJd1xA(str2, str3).pIeOLUO0(Gyx10a.uYRSwDm(context.getApplicationContext(), str));
            int i11 = p363lp.LNd998w.ic_mt_default_bank;
            c1237MY3jRPIeOLUO1.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)).oFBLnx7(imageView);
        }
    }

    public static String aXYSYCVY(Context context, String str) {
        String strQ1ORKN = q1ORKN(context);
        if (!TextUtils.isEmpty(str) && str.contains("?")) {
            strQ1ORKN = "&" + strQ1ORKN.substring(1);
        }
        return str + strQ1ORKN;
    }

    public static int bsO5Vo() {
        return Build.VERSION.SDK_INT;
    }

    public static void bzHsCEa(String str, TextView textView) {
        try {
            Typeface typefaceCreate = (textView.getTypeface() == null || textView.getTypeface() != null) ? Typeface.create("sans-serif-medium", 0) : null;
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit != null && strArrSplit.length >= 1) {
                int length = strArrSplit[0].length();
                int length2 = str.length();
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                spannableStringBuilder.setSpan(new UpiPluginCustomTypefaceSpan("", typefaceCreate), 0, length, 34);
                spannableStringBuilder.setSpan(new UpiPluginCustomTypefaceSpan("", typefaceCreate), length, length2, 34);
                textView.setText(spannableStringBuilder);
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
    }

    public static Dialog c1pvtY(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(p363lp.XbU7b.layout_upi_plugin_lite_progress_bar);
            dialog.getWindow().setBackgroundDrawableResource(R.color.transparent);
            return dialog;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public static String ceTXybVl(String str) {
        try {
            return egsKh(Double.valueOf(Double.parseDouble(str)));
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }

    public static String d3penA(String str) {
        try {
            return egsKh(Double.valueOf(Double.parseDouble(uYRSwDm(str))));
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }

    public static boolean dUI84(String str) {
        return !TextUtils.isEmpty(str) && str.contains("@");
    }

    public static HashMap eImdmIyv(Uri uri) {
        String queryParameter;
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            if (str != null && (queryParameter = uri.getQueryParameter(str)) != null) {
                map.put(str, queryParameter);
            }
        }
        return map;
    }

    public static void eLbhX59K(HashMap map, String str, JsonObject jsonObject, String str2) {
        if (jsonObject != null) {
            try {
                if (jsonObject.has(str2)) {
                    map.put(str, jsonObject.get(str2).getAsString());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String eTQUrp(String str, int i10) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder(str);
        int i11 = 0;
        while (i11 < str.length() / i10) {
            int i12 = i11 + 1;
            sb2.insert((i12 * i10) + i11, ' ');
            i11 = i12;
        }
        return sb2.toString();
    }

    public static String egsKh(Double d10) {
        if (myMyVU(d10).indexOf(".") > 0) {
            if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
                return f4bPf(d10);
            }
            return "0" + f4bPf(d10);
        }
        if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
            return myMyVU(d10);
        }
        return "0" + myMyVU(d10);
    }

    public static String f4bPf(Double d10) {
        return new DecimalFormat("##,##,##,##,###.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(d10);
    }

    public static void fIz14cTt(Context context, Boolean bool) {
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.aXYSYCVY(context.getApplicationContext());
        C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).eImdmIyv("forceLiteSyncRequired", bool.booleanValue(), false);
        aAnYcstAXYSYCVY.eImdmIyv("forceLiteSyncRequired", bool.booleanValue(), false);
    }

    public static Boolean fk0tr(Context context) {
        return Boolean.valueOf(QLaNltKD.aXYSYCVY(context.getApplicationContext()).qLLw0g("upiAppRegistered", false, false));
    }

    public static Boolean gA0EO(Context context) {
        return Boolean.valueOf(QLaNltKD.aXYSYCVY(context.getApplicationContext()).qLLw0g(SDKConstants.KEY_LITE_SYNC_REQUIRED, false, false));
    }

    public static String gOqrBax(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str.length());
        for (String str2 : str.split(" ")) {
            if (!str2.isEmpty()) {
                sb2.append(Character.toUpperCase(str2.charAt(0)));
                sb2.append(str2.substring(1).toLowerCase());
            }
            if (sb2.length() != str.length()) {
                sb2.append(" ");
            }
        }
        return sb2.toString();
    }

    public static void hOK23P5(Activity activity) {
        if (Build.VERSION.SDK_INT != 26) {
            activity.setRequestedOrientation(1);
        }
    }

    public static void ivfTYNl(Context context, String str) {
        String strUTIfLNK0 = uTIfLNK0(context);
        if (strUTIfLNK0 != null && !strUTIfLNK0.isEmpty()) {
            str = strUTIfLNK0 + " > " + str;
        }
        sgXstV(context, str);
    }

    public static String jAM6dcNA() {
        return String.valueOf(System.currentTimeMillis());
    }

    public static Boolean jdF33N(Context context) {
        return Boolean.valueOf(C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).qLLw0g("forceLiteSyncRequired", false, false) || QLaNltKD.aXYSYCVY(context.getApplicationContext()).qLLw0g("forceLiteSyncRequired", false, false));
    }

    public static void m7KrVcu(Context context, String str) {
        QLaNltKD.aXYSYCVY(context.getApplicationContext()).wtGiK9b("liteEligibleAccRefId", str, false);
        C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).wtGiK9b("liteAccRefId", str, false);
    }

    public static Activity mK94T() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            Map map = (Map) declaredField.get(objInvoke);
            if (map == null) {
                return null;
            }
            for (Object obj : map.values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
        }
        return null;
    }

    public static String mTWLV(Object... objArr) {
        StringBuilder sb2 = new StringBuilder(UpiGTMLoader.pv6OM().sVizei());
        String strGOqrBax = p497q7.LNd998w.gOqrBax(net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E().getApplicationContext());
        int iIndexOf = sb2.indexOf("{userID}");
        int i10 = iIndexOf + 8;
        if (strGOqrBax == null) {
            strGOqrBax = "";
        }
        sb2.replace(iIndexOf, i10, strGOqrBax);
        return sb2.toString();
    }

    public static String myMyVU(Double d10) {
        return new DecimalFormat("##,##,##,##,###.##", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(d10);
    }

    public static String n84TFkA9(Context context) {
        return C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, p497q7.U080F.LAUNCH).bsO5Vo("liteAccRefId", null, false);
    }

    public static boolean nyeBEo(Context context, String str) {
        try {
            context.getPackageManager().getApplicationInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void oZ7qYn(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.wtGiK9b("autopay-sync-journey", "", false);
        aAnYcstAXYSYCVY.eImdmIyv("is-autopay-requested", false, false);
    }

    public static void osx7Pl0E(Context context, String str, String str2) {
        ivfTYNl(context, str + p497q7.SFMiYa.COLON + str2);
    }

    public static String oyaOvpOs(Context context) {
        return QLaNltKD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("liteEligibleAccRefId", null, false);
    }

    public static String q1ORKN(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?");
        String strMK94T = p497q7.LNd998w.mK94T(context);
        String strGA0EO = p497q7.LNd998w.gA0EO(context);
        if (TextUtils.isEmpty(strMK94T)) {
            strMK94T = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (TextUtils.isEmpty(strGA0EO)) {
            strGA0EO = CJRNetworkConstants.LOCATION_DEFAULT_VALUE;
        }
        if (!TextUtils.isEmpty(strMK94T) && !TextUtils.isEmpty(strGA0EO)) {
            if (sb2.length() > 1) {
                sb2.append("&latitude=" + strMK94T + "&longitude" + p497q7.SFMiYa.EQUAL_TO + strGA0EO);
            } else {
                sb2.append("latitude=" + strMK94T + "&longitude" + p497q7.SFMiYa.EQUAL_TO + strGA0EO);
            }
        }
        String strJAM6dcNA = jAM6dcNA();
        if (!TextUtils.isEmpty(strJAM6dcNA)) {
            if (sb2.length() > 1) {
                sb2.append("&timestamp=" + strJAM6dcNA);
            } else {
                sb2.append("timestamp=" + strJAM6dcNA);
            }
        }
        String strRJCQt16 = rJCQt16(context);
        if (!TextUtils.isEmpty(strRJCQt16)) {
            if (sb2.length() > 1) {
                sb2.append("&deviceId=" + strRJCQt16);
            } else {
                sb2.append("deviceId=" + strRJCQt16);
            }
        }
        return sb2.toString();
    }

    public static String qLLw0g(Context context) {
        return p497q7.Lx1jI.aNB31q(context);
    }

    public static String rJCQt16(Context context) {
        return p497q7.Lx1jI.q621agW(context, (TelephonyManager) context.getSystemService(p524r4.HicDZW.KEY_PHONE));
    }

    public static void rjljd6i() {
        new Handler(Looper.getMainLooper()).postDelayed(new MY3jR(), 500L);
    }

    public static void rrOpSI(Context context, Boolean bool) {
        QLaNltKD.aXYSYCVY(context.getApplicationContext()).eImdmIyv(SDKConstants.KEY_LITE_SYNC_REQUIRED, bool.booleanValue(), false);
    }

    public static Boolean rtsRj(Context context) {
        return Boolean.valueOf(QLaNltKD.eLbhX59K(context.getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("enable_profile_avail_retry", true, true));
    }

    public static HashMap sMxPLer(Context context) {
        HashMap map = new HashMap();
        map.put(AddMoneyConstants.USER_TOKEN, p497q7.LNd998w.d3penA(context));
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put(p497q7.SFMiYa.REQUEST_TOKEN, ZTkvew3.fIz14cTt());
        return map;
    }

    public static void sVizei(Context context, Boolean bool) {
        QLaNltKD.eLbhX59K(context.getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("enable_profile_avail_retry", bool.booleanValue(), true);
    }

    public static void sgXstV(Context context, String str) {
        QLaNltKD.aXYSYCVY(context.getApplicationContext()).wtGiK9b("autopay-sync-journey", str, false);
    }

    public static String uTIfLNK0(Context context) {
        return QLaNltKD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("autopay-sync-journey", "", false);
    }

    public static String uYRSwDm(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
    }

    public static Boolean wtGiK9b(Context context) {
        return Boolean.valueOf(QLaNltKD.aXYSYCVY(context.getApplicationContext()).qLLw0g("is-autopay-requested", false, false));
    }

    public static void ydGaB1bU(Context context, Boolean bool, String str) {
        QLaNltKD.aXYSYCVY(context.getApplicationContext()).eImdmIyv("is-autopay-requested", bool.booleanValue(), false);
        if (!bool.booleanValue() || str == null || str.isEmpty()) {
            return;
        }
        sgXstV(context, "INIT:Flag_Set(" + str + ")");
    }

    public static void yiLiUsMh(Context context, Boolean bool) {
        QLaNltKD.aXYSYCVY(context.getApplicationContext()).eImdmIyv("upiAppRegistered", bool.booleanValue(), false);
    }

    public static Map yxejkub(Context context, Object... objArr) {
        HashMap map = new HashMap();
        map.put(AddMoneyConstants.DESTINATION_PHONE, (String) objArr[0]);
        map.put(AddMoneyConstants.USER_TOKEN, p497q7.LNd998w.d3penA(context));
        map.put(AddMoneyConstants.CACHE_CONTROL, "no-cache");
        map.put(p497q7.SFMiYa.REQUEST_TOKEN, ZTkvew3.fIz14cTt());
        return map;
    }

    public static boolean z3luKc(String str) {
        try {
            return !TextUtils.isEmpty(str) && Double.parseDouble(str) > 0.0d;
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
            return false;
        }
    }

    public static String zDWsfFRp(Context context, String str, Map map) {
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb2.append("&");
            sb2.append((String) entry.getKey());
            sb2.append(p497q7.SFMiYa.EQUAL_TO);
            sb2.append((String) entry.getValue());
        }
        return str + ((Object) sb2);
    }

    public static String zPJpxWz(String str) {
        if (str == null || str.trim().equalsIgnoreCase("")) {
            return "";
        }
        try {
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.ENGLISH);
            decimalFormat.applyPattern("##,##,##,##,###.##");
            return decimalFormat.format(Float.parseFloat(str));
        } catch (Exception unused) {
            return new DecimalFormat("##,##,##,##,###.##").format(Float.parseFloat(str));
        }
    }
}
