package net.one97.paytm.pluginupi.common.utils;

import Mj.UpiSinglePspBankAccount;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.net.Uri;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Toast;
import androidx.fragment.app.FragmentManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import net.one97.paytm.common.utility.UPICheckBalanceWrapper;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.pluginupi.lite.UPILiteSDKInteractor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ZTkvew3 {
    public static final int[] eszJ2B0a = {Color.parseColor("#62ccb3"), Color.parseColor("#6c7cff"), Color.parseColor("#ffa400"), Color.parseColor("#b069ec"), Color.parseColor("#40cdd8"), Color.parseColor("#c46277"), Color.parseColor("#f2c110"), Color.parseColor("#f36bb4"), Color.parseColor("#3ab6f4"), Color.parseColor("#a6b7be")};

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        PAY_FROM_OTHER_ACCOUNT,
        REPEAT_PAYMENT,
        RETRY,
        ERROR_ON_EAS
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum MY3jR {
        BANK___ACC_NO,
        BANK_ACC_NO,
        AC_ACC_NO,
        ACC_NO,
        BANK_ACC_NO_UNFORMATTED,
        TYPE_CC
    }

    public static double aNB31q(Context context) {
        try {
            return Double.parseDouble(UpiGTMLoader.pv6OM().sjlceay());
        } catch (NumberFormatException unused) {
            return 500.0d;
        }
    }

    public static String aXYSYCVY(Context context, String str) {
        StringBuilder sb2 = new StringBuilder(str);
        String strF4bPf = f4bPf(context);
        if (str.contains("?")) {
            sb2.append("&simSubscriptionId=");
            sb2.append(URLEncoder.encode(strF4bPf));
        } else {
            sb2.append("?");
            sb2.append("simSubscriptionId=");
            sb2.append(URLEncoder.encode(strF4bPf));
        }
        return sb2.toString();
    }

    public static boolean ajI4U(String str) {
        return !TextUtils.isEmpty(str) && str.length() == 2;
    }

    public static String akPTh9t(String str, String str2) {
        if (str.length() > 7) {
            return str + str2;
        }
        return ("0000000".substring(str.length()) + str) + str2;
    }

    public static void baBvqf(String str) {
        if (str.isEmpty()) {
            return;
        }
        QLaNltKD.eLbhX59K(net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E().getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("pref_key_deb_break_reason", str, true);
    }

    public static String bsO5Vo(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX");
        if (str != null) {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str));
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        return simpleDateFormat.format(new Date(jCurrentTimeMillis));
    }

    public static Hj.AXWzg4r.LNd998w bzHsCEa(String str) {
        if (TextUtils.isEmpty(str)) {
            return Hj.AXWzg4r.LNd998w.EMPTY_VPA;
        }
        if (str.length() > 249) {
            return Hj.AXWzg4r.LNd998w.MAX_LENGTH_BREACH;
        }
        if (str.matches("[0-9]+") && str.length() >= 10 && str.length() <= 12) {
            return Hj.AXWzg4r.LNd998w.ALPHANUMERIC_ERROR;
        }
        if (str.matches("[a-zA-Z0-9.-]+")) {
            return null;
        }
        return Hj.AXWzg4r.LNd998w.INVALID_CHARS;
    }

    public static String c1pvtY(Context context) {
        return VVpVRy.rJCQt16(context);
    }

    public static String ceTXybVl(Context context) {
        return Zj.JQAVH.aXYSYCVY(context);
    }

    public static boolean cn2fu(String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM/yyyy");
            simpleDateFormat.setLenient(false);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(simpleDateFormat.parse(str));
            Calendar calendar2 = Calendar.getInstance();
            return calendar.after(calendar2) || (calendar.get(2) == calendar2.get(2) && calendar.get(1) == calendar2.get(1));
        } catch (ParseException unused) {
            return false;
        }
    }

    public static String d3penA(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (i10 < str.length() - 1) {
                char cCharAt = str.charAt(i10);
                char cCharAt2 = str.charAt(i10 + 1);
                if (cCharAt != '%' || ((cCharAt2 < 'A' || cCharAt2 > 'Z') && (cCharAt2 < 'a' || cCharAt2 > 'z'))) {
                    sb2.append(cCharAt);
                } else {
                    sb2.append(" ");
                }
            } else {
                sb2.append(str.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public static void dUI84(Activity activity, String str, String str2) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
    }

    public static Bitmap dhljW(ScrollView scrollView) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(scrollView.getChildAt(0).getWidth(), scrollView.getChildAt(0).getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        scrollView.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static boolean e13FQ6(String str) {
        return !TextUtils.isEmpty(str) && str.length() == 6;
    }

    public static String eImdmIyv(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return " A/c - " + str.substring(str.length() - 4);
    }

    public static String eLbhX59K(String str) {
        return (str + SDKConstants.AT_PAYTM).toLowerCase();
    }

    public static String eTQUrp(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return " XX " + str.substring(str.length() - 4);
    }

    public static String egsKh(String str) {
        return p497q7.Lx1jI.yeAakhkZ(str);
    }

    public static void eszJ2B0a(String str, String str2, FragmentManager fragmentManager) {
        net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.ivfTYNl().osx7Pl0E(str, str2, fragmentManager);
    }

    public static String f4bPf(Context context) {
        String strNyeBEo = nyeBEo(context);
        return TextUtils.isEmpty(strNyeBEo) ? sgXstV(context) : strNyeBEo;
    }

    public static String fIz14cTt() {
        int i10 = 1;
        if (UpiGTMLoader.pv6OM().osx7Pl0E()) {
            String strReplace = UUID.randomUUID().toString().replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "");
            int length = strReplace.length();
            if (length >= 29) {
                strReplace = strReplace.substring(0, 29);
            } else {
                while (i10 <= 29 - length) {
                    strReplace = strReplace + (i10 + 97);
                    i10++;
                }
            }
            return "PTMLIT" + strReplace;
        }
        String strReplace2 = UUID.randomUUID().toString().replace(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "");
        int length2 = strReplace2.length();
        if (length2 >= 32) {
            strReplace2 = strReplace2.substring(0, 32);
        } else {
            while (i10 <= 32 - length2) {
                strReplace2 = strReplace2 + (i10 + 97);
                i10++;
            }
        }
        return "PTM" + strReplace2;
    }

    public static String fk0tr(Context context, Boolean bool) {
        String strFk0tr = p497q7.LNd998w.fk0tr(context);
        String strWsnPLH = p497q7.Lx1jI.wsnPLH(context);
        if (TextUtils.isEmpty(strFk0tr) || TextUtils.isEmpty(strWsnPLH)) {
            return strFk0tr;
        }
        if (!Boolean.TRUE.equals(bool)) {
            return strWsnPLH + strFk0tr;
        }
        if (Gyx10a.eszJ2B0a.fIz14cTt(context)) {
            return akPTh9t(strWsnPLH, strFk0tr);
        }
        return strWsnPLH + strFk0tr;
    }

    public static double gA0EO() {
        try {
            return Double.parseDouble(UpiGTMLoader.pv6OM().eexffCIX());
        } catch (NumberFormatException unused) {
            return 1.0d;
        }
    }

    public static boolean gOqrBax(Context context) {
        return false;
    }

    public static void gbFHS2(int i10, Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            window.addFlags(Integer.MIN_VALUE);
            if (decorView != null) {
                decorView.setSystemUiVisibility(8192);
            }
            window.setStatusBarColor(i10);
        }
    }

    public static boolean hOK23P5(String str) {
        try {
            return Double.compare(Double.parseDouble(str), 0.0d) > 0;
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
            return false;
        }
    }

    public static void htsFy(Context context, UpiSinglePspBankAccount aXWzg4r) {
        if (TextUtils.isEmpty(aXWzg4r.getPspLinkedAccount().getVpa())) {
            return;
        }
        QLaNltKD.aXYSYCVY(context.getApplicationContext()).wtGiK9b("user_primary_vpa", aXWzg4r.getPspLinkedAccount().getVpa(), true);
    }

    public static String ivfTYNl(String str, String str2, String str3) {
        try {
            Locale locale = Locale.ENGLISH;
            return new SimpleDateFormat(str2, locale).format(new SimpleDateFormat(str, locale).parse(str3));
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return "";
        }
    }

    public static String jAM6dcNA() {
        try {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            return mY3jR.zDWsfFRp() != null ? mY3jR.zDWsfFRp().getClientId() : "paytm";
        } catch (IllegalStateException unused) {
            return "paytm";
        }
    }

    public static void jNLC3lHE(Context context) {
        Vj.MY3jR.zDWsfFRp(null, null).dUI84();
        ZnYtB8l.eszJ2B0a.qLLw0g(context);
    }

    public static double jdF33N(Context context) {
        try {
            return Double.parseDouble(UpiGTMLoader.pv6OM().jeZdGEk());
        } catch (NumberFormatException unused) {
            return 100000.0d;
        }
    }

    public static String kOOHmYh(String str) {
        return !TextUtils.isEmpty(str) ? VVpVRy.eTQUrp(wZvYQ(str), 4) : str;
    }

    public static void m7KrVcu(Activity activity, UPICheckBalanceWrapper.UPICheckBalanceErrorEnum uPICheckBalanceErrorEnum) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (uPICheckBalanceErrorEnum == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.NO_NETWORK) {
            Lc.N1vNRFSd.dUI84(activity, activity.getString(p363lp.GU39Hcg.no_connection), activity.getString(p363lp.GU39Hcg.no_internet));
            return;
        }
        if (uPICheckBalanceErrorEnum == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.INCORRECT_MPIN) {
            Toast.makeText(activity, p363lp.GU39Hcg.upi_incorrect_mpin, 1).show();
            return;
        }
        if (uPICheckBalanceErrorEnum == UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.UNABLE_TO_CHECK_BALANCE) {
            return;
        }
        if (uPICheckBalanceErrorEnum != UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.SESSION_TIMEOUT) {
            if (uPICheckBalanceErrorEnum != UPICheckBalanceWrapper.UPICheckBalanceErrorEnum.ERROR_BACK_PRESSED) {
                Toast.makeText(activity, p363lp.GU39Hcg.upi_some_went_wrong, 1).show();
            }
        } else {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            if (mY3jR.osx7Pl0E() != null) {
                mY3jR.osx7Pl0E().mK94T(activity, new net.one97.paytm.pluginupi.common.network.N1vNRFSd(), "", null, "");
            }
        }
    }

    public static String mK94T(Context context, String str, String str2, MY3jR mY3jR) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2)) {
                    if (str == null) {
                        str = "";
                    }
                    int iOrdinal = mY3jR.ordinal();
                    if (iOrdinal == 0) {
                        return context.getString(p363lp.GU39Hcg.upi_bank_acc_no_format_with_space_without_ac, str, str2.substring(str2.length() - 4));
                    }
                    if (iOrdinal == 1) {
                        return context.getString(p363lp.GU39Hcg.upi_bank_acc_no_format_without_ac, str, str2.substring(str2.length() - 4));
                    }
                    if (iOrdinal == 2) {
                        return context.getString(p363lp.GU39Hcg.upi_ac_no_format, str2.substring(str2.length() - 4));
                    }
                    if (iOrdinal == 3) {
                        return context.getString(p363lp.GU39Hcg.upi_only_acc_no_format, str2.substring(str2.length() - 4));
                    }
                    if (iOrdinal == 4) {
                        return context.getString(p363lp.GU39Hcg.upi_bank_acc_no_unformatted, str, str2);
                    }
                    if (iOrdinal == 5) {
                        return context.getString(p363lp.GU39Hcg.upi_bank_acc_no_format_with_space_without_ac, str, str2.substring(str2.length() - 2));
                    }
                }
            } catch (Exception e10) {
                ZKBAd.zDWsfFRp(e10);
            }
        }
        return str != null ? str : "";
    }

    public static Bitmap mTWLV(View view) {
        if (view.getMeasuredHeight() > 0) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            canvas.drawColor(-1);
            view.draw(canvas);
            return bitmapCreateBitmap;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        canvas2.drawColor(-1);
        view.draw(canvas2);
        return bitmapCreateBitmap2;
    }

    public static String myMyVU(String str, String str2) {
        JsonObject jsonObjectKuaYnerb;
        if (str2 == null || str2.isEmpty() || (jsonObjectKuaYnerb = UPILiteSDKInteractor.eszJ2B0a.kuaYnerb(str)) == null) {
            return null;
        }
        try {
            JsonElement jsonElement = jsonObjectKuaYnerb.get(str2);
            if (jsonElement == null) {
                return null;
            }
            return jsonElement.getAsString();
        } catch (Exception e10) {
            O0DWnU.eszJ2B0a("UpiUtils -> getStringFromJson -exception -> ", e10.getMessage());
            return null;
        }
    }

    public static String n84TFkA9() {
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZZ").format(new Date(System.currentTimeMillis())).replace("GMT", "").replace("IST", "");
    }

    public static String nyeBEo(Context context) {
        List listUYRSwDm = uYRSwDm(context);
        StringBuilder sb2 = new StringBuilder();
        if (listUYRSwDm == null) {
            return sb2.toString();
        }
        for (int i10 = 0; i10 < listUYRSwDm.size(); i10++) {
            String iccId = ((SubscriptionInfo) listUYRSwDm.get(i10)).getIccId();
            if (!TextUtils.isEmpty(iccId)) {
                sb2.append(iccId);
                if (i10 < listUYRSwDm.size() - 1) {
                    sb2.append("|");
                }
            }
        }
        return sb2.toString();
    }

    public static void oFBLnx7(boolean z10) {
        QLaNltKD.eLbhX59K(net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E().getApplicationContext(), QLaNltKD.eszJ2B0a.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv(AddMoneyConstants.PREF_KEY_IS_SAME_DEVICE, z10, false);
    }

    public static boolean oZ7qYn(Context context) {
        return QLaNltKD.aXYSYCVY(context.getApplicationContext()).qLLw0g("upi_security_popup", true, false);
    }

    public static void oqgjooY(Context context, UpiSinglePspBankAccount aXWzg4r) {
        String name = !TextUtils.isEmpty(aXWzg4r.getName()) ? aXWzg4r.getName() : null;
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.wtGiK9b("user_primary_name", name, true);
        aAnYcstAXYSYCVY.wtGiK9b("home_user_primary_name", name, false);
    }

    public static String osx7Pl0E(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(Double.parseDouble(str));
        } catch (Exception unused) {
            return str;
        }
    }

    public static String oyaOvpOs() {
        return new SimpleDateFormat("hh:mm a, dd MMM yyyy").format(new Date(System.currentTimeMillis())).replace("AM", "am").replace("PM", "pm");
    }

    public static void pXVfQS(ImageView imageView, UpiSinglePspBankAccount aXWzg4r, Context context, String str, String str2) {
        if (aXWzg4r != null) {
            String logoUrl = aXWzg4r.getLogoUrl();
            if (logoUrl == null || !URLUtil.isValidUrl(logoUrl)) {
                pXVfQS(imageView, aXWzg4r, imageView.getContext(), str, str2);
                return;
            }
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRPIeOLUO0 = com.paytm.utility.imagelib.VVpVRy.zPJpxWz(context).pIeOLUO0(logoUrl);
            int i10 = p363lp.LNd998w.ic_mt_default_bank;
            c1237MY3jRPIeOLUO0.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)).oFBLnx7(imageView);
        }
    }

    public static String q1ORKN(String str) {
        try {
            return new SimpleDateFormat("hh:mm a").format(new SimpleDateFormat(p497q7.SFMiYa.POSTCARD_CREATE_DATE_FORMAT_SRC).parse(str));
        } catch (ParseException e10) {
            ZKBAd.zDWsfFRp(e10);
            return str;
        }
    }

    public static boolean qCP0O(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                int i10 = Integer.parseInt(str);
                if (str.length() == 2 && i10 <= 12 && i10 >= 1) {
                    return true;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    public static String qLLw0g(String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(p497q7.SFMiYa.POSTCARD_CREATE_DATE_FORMAT_SRC);
        try {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Calcutta"));
            simpleDateFormat.parse(str);
            return new SimpleDateFormat("dd MMM, hh:mm a").format(simpleDateFormat.getCalendar().getTime());
        } catch (ParseException e10) {
            ZKBAd.zDWsfFRp(e10);
            return str;
        }
    }

    public static String rJCQt16() {
        try {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            return mY3jR.zDWsfFRp() != null ? mY3jR.zDWsfFRp().getChannel() : "paytm";
        } catch (IllegalStateException unused) {
            return "paytm";
        }
    }

    public static boolean rjljd6i(Context context) {
        return QLaNltKD.aXYSYCVY(context.getApplicationContext()).qLLw0g("upi_scan_pay_popup", true, false);
    }

    public static void rrOpSI() {
        oFBLnx7(false);
    }

    public static int[] rtsRj() {
        return eszJ2B0a;
    }

    public static String sMxPLer(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.ENGLISH);
        if (str != null) {
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str));
        }
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kolkata"));
        return simpleDateFormat.format(new Date(jCurrentTimeMillis));
    }

    public static String sVizei(Context context) {
        return Zj.JQAVH.eLbhX59K(context);
    }

    public static String sgXstV(Context context) {
        List listUYRSwDm = uYRSwDm(context);
        StringBuilder sb2 = new StringBuilder();
        if (listUYRSwDm == null) {
            return sb2.toString();
        }
        if (!listUYRSwDm.isEmpty()) {
            for (int i10 = 0; i10 < listUYRSwDm.size(); i10++) {
                sb2.append(((SubscriptionInfo) listUYRSwDm.get(i10)).getSubscriptionId());
                if (i10 < listUYRSwDm.size() - 1) {
                    sb2.append("|");
                }
            }
        }
        return sb2.toString();
    }

    public static void supclA(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        p497q7.Lx1jI.iu8f9oI(activity, "No Internet Connection", "We can not detect any internet connectivity. Please check your internet connection and try again.");
    }

    public static String uTIfLNK0(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        return str + "   XX " + str2.substring(str2.length() - 4);
    }

    public static List uYRSwDm(Context context) {
        if (context != null) {
            try {
                return ((SubscriptionManager) context.getSystemService("telephony_subscription_service")).getActiveSubscriptionInfoList();
            } catch (Exception e10) {
                ZKBAd.ivfTYNl(e10);
            }
        }
        return null;
    }

    public static String wZvYQ(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < str.length() - 4; i10++) {
            sb2.append("X");
        }
        sb2.append(str.substring(str.length() - 4));
        return sb2.toString();
    }

    public static String wtGiK9b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(new Date(Long.parseLong(str)));
        } catch (NumberFormatException e10) {
            ZKBAd.zDWsfFRp(e10);
            return "";
        }
    }

    public static Bitmap yRhi0ouT(View view) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-1);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static double ydGaB1bU(Context context) {
        try {
            return Double.parseDouble(UpiGTMLoader.pv6OM().ytuWpJ());
        } catch (NumberFormatException unused) {
            return 500.0d;
        }
    }

    public static boolean yiLiUsMh(Uri uri) {
        if (uri != null) {
            String string = uri.toString();
            if (!TextUtils.isEmpty(string) && string.contains("orderAlreadyCreated") && string.contains("mid")) {
                return true;
            }
        }
        return false;
    }

    public static String yxejkub(Context context) {
        return "net.one97.paytm";
    }

    public static String z3luKc(String str) {
        try {
            return new SimpleDateFormat("MMMM yyyy").format(new SimpleDateFormat(SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR).parse(str));
        } catch (ParseException e10) {
            ZKBAd.zDWsfFRp(e10);
            return str;
        }
    }

    public static void zDWsfFRp(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = QLaNltKD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_common_token", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_token_creation_time", true);
    }

    public static String zPJpxWz(String str) {
        try {
            return new SimpleDateFormat("dd MMM, hh:mm a").format(new SimpleDateFormat(SDKConstants.PAYMENT_SUCCESS_TIME_FORMAT_WITH_YEAR).parse(str));
        } catch (ParseException e10) {
            ZKBAd.zDWsfFRp(e10);
            return str;
        }
    }

    public static void zlPyDfl(Context context) {
        Vj.MY3jR.zDWsfFRp(null, null).dUI84();
    }
}
