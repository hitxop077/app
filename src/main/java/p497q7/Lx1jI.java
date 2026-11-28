package p497q7;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.TelephonyManager;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.gson.Gson;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.utility.CustomTypefaceSpan;
import com.paytm.utility.permission.VVpVRy;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.UByte;
import kotlin.text.Typography;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import p136ed.XbU7b;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Lx1jI {
    public static String aXYSYCVY = "mid";
    public static String dUI84 = "channelId";
    public static String eLbhX59K = "requestId";
    public static String eszJ2B0a = "clientId";
    public static String ivfTYNl = "version";
    public static final boolean jAM6dcNA = FtRxP0tp.zPJpxWz;
    public static String mTWLV = "orderId";
    public static String oZ7qYn = "industryTypeId";
    public static String osx7Pl0E = "deviceId";
    public static String q1ORKN = "extendInfo";
    public static String qLLw0g = "savedInstrumentsTypes";
    public static ProgressDialog rJCQt16 = null;
    public static String rjljd6i = "orderAmount";
    public static String uTIfLNK0 = "signature";
    public static String uYRSwDm = "head";
    public static String yxejkub = "body";
    public static String zDWsfFRp = "token";
    public static String zPJpxWz = "instrumentTypes";

    /* JADX INFO: compiled from: Obfuscated */
    public enum AAnYcst {
        Allowed,
        Restricted,
        Secured
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public class MY3jR implements InputFilter {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ int eszJ2B0a;

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            StringBuilder sb2 = new StringBuilder(spanned);
            sb2.append(charSequence);
            if (sb2.toString().equals(".")) {
                return "";
            }
            StringBuilder sb3 = new StringBuilder(spanned);
            sb3.replace(i12, i13, charSequence.subSequence(i10, i11).toString());
            String string = sb3.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append("(([1-9]{1})([0-9]{0,");
            sb4.append(this.eszJ2B0a - 1);
            sb4.append("})?)?(\\.[0-9]{0,");
            sb4.append(this.aXYSYCVY);
            sb4.append("})?");
            if (string.matches(sb4.toString())) {
                return null;
            }
            return charSequence.length() == 0 ? spanned.subSequence(i12, i13) : "";
        }
    }

    public static String aB0u11(Context context) {
        try {
            return baBvqf(context, (TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE));
        } catch (Exception e10) {
            if (!FtRxP0tp.zPJpxWz) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public static boolean aJzbOa5L(Context context) {
        return LNd998w.oFBLnx7(context);
    }

    public static String aNB31q(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static void aVvcBYIN(Context context, String str, String str2) {
        LNd998w.pv6OM(context, str, str2);
    }

    public static String aXYSYCVY(Context context, String str) {
        String strAXYSYCVY = Bv3FS.aXYSYCVY(context);
        if (!TextUtils.isEmpty(str) && str.contains("?") && !TextUtils.isEmpty(strAXYSYCVY) && strAXYSYCVY.length() > 0) {
            strAXYSYCVY = "&" + strAXYSYCVY.substring(1);
        }
        return str + strAXYSYCVY;
    }

    public static boolean aaT6EaG(String str) {
        if (!yFlnvGrD(str)) {
            return false;
        }
        try {
            URL url = new URL(str);
            return Pattern.compile(SFMiYa.GAMEPIND_URL_REGEX).matcher(url.getProtocol() + "://" + url.getHost()).find();
        } catch (MalformedURLException e10) {
            if (!jAM6dcNA) {
                return false;
            }
            e10.getMessage();
            return false;
        }
    }

    public static void ahGz5t(Context context, TextView textView, int i10) {
        if (textView == null) {
            return;
        }
        if (wzitIAJ8() >= 14) {
            textView.setTypeface(Typeface.create("sans-serif-medium", 0));
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static boolean ahxwvx7(String str) {
        if (!yFlnvGrD(str)) {
            return false;
        }
        try {
            URL url = new URL(str);
            return Pattern.compile(e0iijGfH()).matcher(url.getProtocol() + "://" + url.getHost()).find();
        } catch (MalformedURLException e10) {
            if (!jAM6dcNA) {
                return false;
            }
            e10.getMessage();
            return false;
        }
    }

    public static String ajI4U(Context context) {
        return LNd998w.bsO5Vo(context);
    }

    public static String akPTh9t(String str, String str2, String str3, String str4, Context context) {
        try {
            BgOcqi.qLLw0g(context, BgOcqi.eLbhX59K(context));
            Locale locale = new Locale(BgOcqi.eszJ2B0a());
            Date date = new SimpleDateFormat(str2, locale).parse(str);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str3);
            Calendar calendar = Calendar.getInstance(locale);
            Calendar calendar2 = Calendar.getInstance(locale);
            calendar2.setTimeInMillis(date.getTime());
            int i10 = calendar2.get(6);
            String strReplaceFirst = simpleDateFormat.format(date);
            int i11 = i10 - calendar.get(6);
            if (i11 < 0) {
                i11 = -i11;
            }
            if (i11 < 2 && str4 != null) {
                strReplaceFirst = strReplaceFirst.replaceFirst(new SimpleDateFormat(str4).format(date), pe41HzYS(calendar, calendar2));
            }
            return f65E22u(strReplaceFirst, date);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String asrpyB(String str) {
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return strReplaceAll.contains(".") ? smw6jwGK(Double.valueOf(Double.parseDouble(strReplaceAll))) : mVdmkF(Double.valueOf(Double.parseDouble(strReplaceAll)));
            }
        } catch (NumberFormatException e10) {
            e10.getMessage();
        }
        return "";
    }

    public static String ax4dV(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            return null;
        }
        String strBsO5Vo = C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo("first name", "", false);
        if ("".equals(strBsO5Vo)) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String b1ka9(Double d10) {
        return new DecimalFormat("##,##,##,##,###.00").format(d10);
    }

    public static String bJd1xA(Context context) {
        return LNd998w.wtGiK9b(context, SFMiYa.KEY_KYC_FIRST_NAME, "");
    }

    public static void bJqVw(Context context, String str, String str2, boolean z10, boolean z11) {
        if (context == null || str2 == null) {
            return;
        }
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str3 = "/" + strZDWsfFRp;
            if (str2.contains(str3)) {
                str2 = str2.replace(str3, "");
            }
        }
        String strELbhX59K = VVpVRy.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str4 = "/" + strELbhX59K;
            if (str2.contains(str4)) {
                str2 = str2.replace(str4, "");
            }
        }
        AXWzg4r.q1ORKN(context, str, str2, z10, z11);
    }

    public static String bYzRfh(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        try {
            if (!str.toLowerCase().contains("irctci")) {
                return null;
            }
            Matcher matcher = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)").matcher(str2);
            if (matcher.find()) {
                return matcher.group();
            }
            return null;
        } catch (Exception e10) {
            if (!jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public static String baBvqf(Context context, TelephonyManager telephonyManager) {
        return LNd998w.mTWLV(context, telephonyManager);
    }

    public static boolean bbHLTg0(Context context) {
        return C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(SFMiYa.KEY_USER_TYPE_SIGN_IN_SHOWN, false, false);
    }

    public static int bsO5Vo(int i10) {
        return LNd998w.osx7Pl0E(i10);
    }

    public static String bx8pGa(String str, Context context) {
        String strReplace;
        if (mpAwBV(str, context)) {
            return str;
        }
        if (TextUtils.isEmpty(str) || !str.startsWith("paytmmp")) {
            return (TextUtils.isEmpty(str) || !str.startsWith("paytmmall")) ? str : str.replace("paytmmall", "paytmmp");
        }
        String[] strArr = {"grid", "homepage_secondary", "homepage", "product", "checkout", "nearbuy", "deals", SFMiYa.URL_TYPE_GENERIC, SFMiYa.URL_TYPE_SHARE_EARN};
        Uri uri = Uri.parse(str.replace(Typography.dollar, Typography.amp));
        if (uri == null) {
            return str;
        }
        String host = uri.getHost();
        int i10 = 0;
        while (true) {
            if (i10 >= 9) {
                strReplace = str;
                break;
            }
            if (strArr[i10].equals(host)) {
                strReplace = str.replace("paytmmp", "paytmmall");
                break;
            }
            i10++;
        }
        return (str.startsWith("paytmmp") && AliKj1I.eszJ2B0a()) ? str.replace("paytmmp", FtRxP0tp.oZ7qYn) : strReplace;
    }

    public static void bxY7oY(Context context, String str) {
        if (context != null) {
            LNd998w.ax4dV(context, "mobile_number_entered", str);
        }
    }

    public static String bzHsCEa() {
        return FtRxP0tp.aXYSYCVY;
    }

    public static String c1pvtY(String str) {
        try {
            Matcher matcher = Pattern.compile("https?:\\/\\/(?:[0-9A-Z-]+\\.)?(?:youtu\\.be\\/|youtube\\.com\\S*[^\\w\\-\\s])([\\w\\-]{11})(?=[^\\w\\-]|$)(?![?=&+%\\w]*(?:['\"][^<>]*>|<\\/a>))[?=&+%\\w]*", 2).matcher(str);
            if (matcher.matches()) {
                return matcher.group(1);
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static HashMap c8t6q() {
        return LNd998w.zgyCN88q();
    }

    public static void cC1u7(Context context, TextView textView, int i10) {
        if (textView == null) {
            return;
        }
        if (wzitIAJ8() >= 14) {
            textView.setTypeface(Typeface.create("sans-serif-light", 0));
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static String cNOKsX(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return pIeOLUO0(Double.parseDouble(str));
        } catch (NumberFormatException unused) {
            return str;
        }
    }

    public static boolean cS1hSU(Context context) {
        if (context != null) {
            return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).qLLw0g("isGoldUser", false, true);
        }
        return false;
    }

    public static void cSLNcU(String str, String str2) {
        LNd998w.rCZ0V(str, str2);
    }

    public static int cSo0B(Context context) {
        if (context != null) {
            return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).rJCQt16(SFMiYa.KEY_IS_VERIFIED_MOBILE, 0, true);
        }
        return 0;
    }

    public static String ceTXybVl(Context context) {
        return LNd998w.oZ7qYn(context);
    }

    public static String cn2fu(Context context) {
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo(SFMiYa.KEY_DOB, "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String d3penA(Context context) {
        return Settings.Secure.getString(context.getContentResolver(), "android_id");
    }

    public static String dPwO8aR(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String str2 = "" + Character.toUpperCase(str.charAt(0));
        for (int i10 = 1; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            str2 = str.charAt(i10 - 1) == ' ' ? str2 + Character.toUpperCase(cCharAt) : str2 + Character.toLowerCase(cCharAt);
        }
        return str2;
    }

    public static boolean dQccS3(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "always_finish_activities", 0) == 1;
    }

    public static int dSqtT(Context context) {
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        return wifiManager.isWifiEnabled() ? vZ7b2(context, wifiManager) : pjLCAo(context);
    }

    public static String dUI84(String str) {
        return LNd998w.eLbhX59K(str);
    }

    public static void dalcauvV(Context context, String str, String str2) {
        if (context == null) {
            return;
        }
        String string = context.getResources().getString(Db8eU7XV.message_error_data_display);
        if (!TextUtils.isEmpty(str)) {
            string = string + "(" + str + ")";
        }
        if (!TextUtils.isEmpty(str2) && !str2.equalsIgnoreCase("-1")) {
            string = string + "| Http Code " + str2;
        }
        iu8f9oI(context, context.getResources().getString(Db8eU7XV.error_data_display), string);
    }

    public static String dhljW(Context context) {
        return LNd998w.yxejkub(context);
    }

    public static String e0iijGfH() {
        return SFMiYa.PAYTMMALL_URL_REGEX;
    }

    public static int e13FQ6(int i10, Context context) {
        return Math.round(i10 / (context.getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    public static boolean e6rmnLZn(List list, String str, Context context) {
        return rjEcYLh(list, str);
    }

    public static boolean eGN7m5(Context context) {
        return LNd998w.dhljW(context);
    }

    public static String eImdmIyv(Context context, String str, String str2, String str3) {
        try {
            return new SimpleDateFormat(str3).format(new SimpleDateFormat(str2, new Locale(BgOcqi.eszJ2B0a())).parse(str));
        } catch (ParseException e10) {
            if (jAM6dcNA) {
                e10.getMessage();
            }
            return "";
        } catch (Exception e11) {
            if (jAM6dcNA) {
                e11.getMessage();
            }
            return "";
        }
    }

    public static String eLbhX59K(Context context, String str) {
        return LNd998w.eszJ2B0a(context, str);
    }

    public static String eS7gMnr(Context context) {
        return LNd998w.wtGiK9b(context, SFMiYa.SELECTED_USER_PROFILE, "");
    }

    public static String eTQUrp(Context context, String str, String str2, String str3) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, new Locale(BgOcqi.eszJ2B0a()));
            simpleDateFormat.setLenient(true);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(str3);
            simpleDateFormat2.setLenient(true);
            return simpleDateFormat2.format(simpleDateFormat.parse(str));
        } catch (ParseException e10) {
            if (jAM6dcNA) {
                e10.getMessage();
            }
            return "";
        } catch (Exception e11) {
            if (jAM6dcNA) {
                e11.getMessage();
            }
            return "";
        }
    }

    public static boolean eeGvX4e(Context context) {
        C6.AAnYcst aAnYcstYxejkub;
        return (context == null || (aAnYcstYxejkub = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY)) == null || !aAnYcstYxejkub.qLLw0g("isCreditCard", false, true)) ? false : true;
    }

    public static void eeLOeo0r(Context context, TextView textView, int i10) {
        if (textView == null) {
            return;
        }
        if (wzitIAJ8() >= 14) {
            textView.setTypeface(Typeface.create("sans-serif", 1));
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static void eexffCIX(Context context, String str) {
        if (context == null) {
            return;
        }
        ProgressDialog progressDialog = rJCQt16;
        if (progressDialog == null || !progressDialog.isShowing()) {
            ProgressDialog progressDialog2 = new ProgressDialog(context);
            rJCQt16 = progressDialog2;
            try {
                progressDialog2.setProgressStyle(0);
                rJCQt16.setMessage(str);
                rJCQt16.setCancelable(false);
                rJCQt16.setCanceledOnTouchOutside(false);
                rJCQt16.show();
            } catch (IllegalArgumentException e10) {
                if (jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (Exception unused) {
            }
        }
    }

    public static String egsKh() {
        return UUID.randomUUID().toString() + new SimpleDateFormat(SFMiYa.TIME_FORMAT_MSGID).format(new Date());
    }

    public static long elpzZmY(String str, String str2) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone(SFMiYa.INDIAN_TIME_ZONE));
            return simpleDateFormat.parse(str).getTime();
        } catch (Exception e10) {
            e10.getMessage();
            return -1L;
        }
    }

    public static List eszJ2B0a(String str) {
        try {
            return Arrays.asList((String[]) new Gson().fromJson(str, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public static void ewis9(Context context) {
        C6.AAnYcst aAnYcstMTWLV = C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
        aAnYcstMTWLV.oZ7qYn(SFMiYa.PREF_KEY_LATITUDE, false);
        aAnYcstMTWLV.oZ7qYn(SFMiYa.PREF_KEY_LONGITUDE, false);
        aAnYcstMTWLV.oZ7qYn(SFMiYa.PREF_KEY_LAST_LOCATION_TIME, false);
        aAnYcstMTWLV.oZ7qYn(SFMiYa.LOCATION_INTEGRITY_KEY, false);
    }

    public static String f4bPf(Context context) {
        return LNd998w.rjljd6i(context);
    }

    public static String f65E22u(String str, Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, new Locale(BgOcqi.eszJ2B0a()));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(SFMiYa.EXTRA_INTENT_FROM_VOWEL_A, new Locale("en"));
        String str2 = simpleDateFormat.format(date);
        return str.contains(str2) ? str.replace(str2, simpleDateFormat2.format(date)) : str;
    }

    public static String fDw2PHn(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static int fIz14cTt(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception e10) {
            e10.getMessage();
            return -1;
        }
    }

    public static int fJF5ikJ(int i10, Context context) {
        return (int) TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static String fk0tr(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.ENGLISH);
            decimalFormat.applyPattern(str2);
            return decimalFormat.format(Float.parseFloat(str));
        } catch (Exception unused) {
            return new DecimalFormat(str2).format(Float.parseFloat(str));
        }
    }

    public static byte[] fxjjp3L(String str, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance(str);
        mac.init(new SecretKeySpec(bArr, str));
        return mac.doFinal(bArr2);
    }

    public static String g6RGH0(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        try {
            if (!str.toLowerCase().contains("paytm")) {
                return null;
            }
            Matcher matcher = Pattern.compile("(?<!\\d)\\d{6}(?!\\d)").matcher(str2);
            if (matcher.find()) {
                return matcher.group();
            }
            return null;
        } catch (Exception e10) {
            if (!jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public static String gA0EO(String str) {
        if (TextUtils.isEmpty(str)) {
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

    public static String gGesuy64(Context context, String str, int i10, int i11, int i12) {
        return jAM6dcNA(str, Math.abs(i11) + "x" + Math.abs(i12) + "/");
    }

    public static String gOqrBax(String str) {
        return str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
    }

    public static void gQqCm(Context context, String str, boolean z10, boolean z11) {
        if (context == null || str == null) {
            return;
        }
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str2 = "/" + strZDWsfFRp;
            if (str.contains(str2)) {
                str = str.replace(str2, "");
            }
        }
        String strELbhX59K = VVpVRy.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str3 = "/" + strELbhX59K;
            if (str.contains(str3)) {
                str = str.replace(str3, "");
            }
        }
        AXWzg4r.uTIfLNK0(context, str, z10, z11);
    }

    public static void gSaZIdj(Context context, String str, String str2, boolean z10) {
        bJqVw(context, str, str2, z10, false);
    }

    public static boolean gUh8W(Context context) {
        String strMK94T = LNd998w.mK94T(context);
        String strGA0EO = LNd998w.gA0EO(context);
        if (!strMK94T.isEmpty() && !strGA0EO.isEmpty()) {
            long jEImdmIyv = LNd998w.eImdmIyv(context);
            if (jEImdmIyv == 0) {
                return true;
            }
            String string = XbU7b.zDWsfFRp().getString(SFMiYa.TIME_TO_LEAVE_FOR_LAT_LONG_KEY);
            if (((string == null || string.isEmpty() || com.paytm.network.MY3jR.eszJ2B0a(string)) ? 31536000L : Long.parseLong(string)) < (ZQB7k.eszJ2B0a.ivfTYNl() / 1000) - jEImdmIyv) {
                return true;
            }
        }
        return false;
    }

    public static String gbFHS2(Context context) {
        return LNd998w.n84TFkA9(context);
    }

    public static String h50zL1N(Context context) {
        return LNd998w.mK94T(context);
    }

    public static String hFmLjv(String str, String str2, Context context) {
        String str3;
        String str4 = Build.MANUFACTURER;
        String str5 = Build.MODEL;
        String str6 = Build.VERSION.RELEASE;
        if (context != null) {
            try {
                str3 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.getMessage();
                str3 = null;
            }
        } else {
            str3 = null;
        }
        return context.getString(Db8eU7XV.error_reporting_mail_body, str4, str5, str6, str3, str, str2);
    }

    public static String hLnhOuCL(String str, String str2, String str3) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2);
            Date date = simpleDateFormat.parse(str);
            simpleDateFormat.applyPattern(str3);
            return simpleDateFormat.format(date);
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static int hOK23P5(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        return (int) ((((double) (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("level", -1) : -1)) / ((double) (intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1))) * 100.0d);
    }

    public static boolean hOufK(Context context) {
        return LNd998w.htsFy(context);
    }

    public static String hdY4U1I() {
        return "sso";
    }

    public static String hk3cm(String[] strArr, String str, String str2, int i10, int i11) {
        int length = strArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (Character.isLetter(strArr[i12].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i11 != i12 && str.isEmpty())) {
                str = String.valueOf(strArr[i12].charAt(0));
                i10 = i12;
            }
            int i13 = (length - i12) - 1;
            if (Character.isLetter(strArr[i13].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i10 != i13 && str2.isEmpty())) {
                str2 = String.valueOf(strArr[i13].charAt(0));
                i11 = i13;
            }
            if (!str.isEmpty() && !str2.isEmpty()) {
                return str + str2;
            }
        }
        if (str.isEmpty()) {
            return !str2.isEmpty() ? str2 : "";
        }
        return str;
    }

    public static String htsFy() {
        return W7Cnq5.eszJ2B0a.aXYSYCVY();
    }

    public static String hykDcAq() {
        return LNd998w.fIz14cTt();
    }

    public static CJRCommonNetworkCall.VerticalId i8UtiT(String str) {
        return CJRCommonNetworkCall.VerticalId.fromValue(str);
    }

    public static String iH2Sq1o7(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        String string = null;
        if (str2 != null) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            stringBuffer.append(str3 + "\n" + lValueOf + "\n" + str2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            sb2.append((Object) stringBuffer);
            cSLNcU("K-MSG", sb2.toString());
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(FtRxP0tp.ivfTYNl.getBytes(), "HmacSHA256");
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(secretKeySpec);
                byte[] bArrDoFinal = mac.doFinal(stringBuffer.toString().getBytes());
                String strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
                cSLNcU("K-HMAC", "HEX:" + bArrDoFinal.toString() + "BASE64:" + strEncodeToString + "ENCOADED URL:" + URLEncoder.encode(strEncodeToString, "UTF-8"));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("&timestamp=");
                sb3.append(lValueOf);
                sb3.append("&signature=");
                sb3.append(URLEncoder.encode(strEncodeToString, "UTF-8"));
                string = sb3.toString();
                cSLNcU("FinalUrl", "" + string);
                return string;
            } catch (UnsupportedEncodingException e10) {
                if (jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (IllegalStateException e11) {
                if (jAM6dcNA) {
                    e11.getMessage();
                }
            } catch (InvalidKeyException e12) {
                if (jAM6dcNA) {
                    e12.getMessage();
                }
            } catch (NoSuchAlgorithmException e13) {
                if (jAM6dcNA) {
                    e13.getMessage();
                }
            } catch (Exception e14) {
                if (jAM6dcNA) {
                    e14.getMessage();
                }
            }
        }
        return string;
    }

    public static String iQJlO(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, "referrer", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String iQPti(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, "mobile_number_entered", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static int iqeJCB() {
        return XbU7b.zDWsfFRp().getInteger("sqlite_timeout", ModuleDescriptor.MODULE_VERSION);
    }

    public static void iu8f9oI(Context context, String str, String str2) {
        gSaZIdj(context, str, str2, false);
    }

    public static String ivfTYNl(Context context, String str) {
        return Bv3FS.ivfTYNl(str, context);
    }

    public static String ixFdeR(Date date, int i10) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.getDisplayName(2, i10, Locale.getDefault());
    }

    public static boolean j7Fl83(Context context) {
        return LNd998w.yRhi0ouT(context);
    }

    public static String jAM6dcNA(String str, String str2) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.insert(sb2.lastIndexOf("/") + 1, str2);
        return sb2.toString();
    }

    public static String jAMNa31d(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer();
        String string = null;
        if (str != null) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis() / 1000);
            stringBuffer.append(str2 + "\n" + lValueOf + "\n" + str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("");
            sb2.append((Object) stringBuffer);
            cSLNcU("K-MSG", sb2.toString());
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(FtRxP0tp.ivfTYNl.getBytes(), "HmacSHA256");
                Mac mac = Mac.getInstance("HmacSHA256");
                mac.init(secretKeySpec);
                byte[] bArrDoFinal = mac.doFinal(stringBuffer.toString().getBytes());
                String strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
                cSLNcU("K-HMAC", "HEX:" + bArrDoFinal.toString() + "BASE64:" + strEncodeToString + "ENCOADED URL:" + URLEncoder.encode(strEncodeToString, "UTF-8"));
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                sb3.append("&timestamp=");
                sb3.append(lValueOf);
                sb3.append("&signature=");
                sb3.append(URLEncoder.encode(strEncodeToString, "UTF-8"));
                string = sb3.toString();
                cSLNcU("FinalUrl", "" + string);
                return string;
            } catch (UnsupportedEncodingException e10) {
                if (jAM6dcNA) {
                    e10.getMessage();
                }
            } catch (IllegalStateException e11) {
                if (jAM6dcNA) {
                    e11.getMessage();
                }
            } catch (InvalidKeyException e12) {
                if (jAM6dcNA) {
                    e12.getMessage();
                }
            } catch (NoSuchAlgorithmException e13) {
                if (jAM6dcNA) {
                    e13.getMessage();
                }
            } catch (Exception e14) {
                if (jAM6dcNA) {
                    e14.getMessage();
                }
            }
        }
        return string;
    }

    public static boolean jG8vLKI(String str) {
        List listAsList = Arrays.asList(SFMiYa.RFQ3AA8.values());
        ArrayList arrayList = new ArrayList(listAsList.size());
        Iterator it2 = listAsList.iterator();
        while (it2.hasNext()) {
            arrayList.add(((SFMiYa.RFQ3AA8) it2.next()).name());
        }
        return arrayList.contains(str);
    }

    public static void jHZuq(Context context, String str) {
        if (!jG8vLKI(str)) {
            throw new IllegalArgumentException(SFMiYa.PROFILE_TYPE_ERROR);
        }
        LNd998w.ax4dV(context, SFMiYa.SELECTED_USER_PROFILE, str);
    }

    public static String jNLC3lHE() {
        return FtRxP0tp.eLbhX59K;
    }

    public static String jQ1un5PA(Context context) {
        return LNd998w.fk0tr(context);
    }

    public static boolean jU0WYe(Context context, boolean z10) {
        if (!z10 || SFMiYa.isDontKeepActivitiesWarningShown || !dQccS3(context)) {
            return false;
        }
        SFMiYa.isDontKeepActivitiesWarningShown = true;
        return true;
    }

    public static boolean jcL6PiUV(String str) {
        if (!yFlnvGrD(str)) {
            return false;
        }
        try {
            URL url = new URL(str);
            return Pattern.compile(SFMiYa.PAYTM_URL_REGEX).matcher(url.getProtocol() + "://" + url.getHost()).find();
        } catch (MalformedURLException e10) {
            if (!jAM6dcNA) {
                return false;
            }
            e10.getMessage();
            return false;
        }
    }

    public static String jdF33N(double d10, String str) {
        try {
            try {
                DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.ENGLISH);
                decimalFormat.applyPattern(str);
                return decimalFormat.format(d10);
            } catch (Exception unused) {
                return "";
            }
        } catch (Exception unused2) {
            return new DecimalFormat(str).format(d10);
        }
    }

    public static void jeZdGEk(Context context, String str) {
        Toast.makeText(context, str, 1).show();
    }

    public static String jwHWK() {
        try {
            return XbU7b.zDWsfFRp().getString("internalWhiteListedWebViewDomain");
        } catch (Exception unused) {
            return SFMiYa.INTERNAL_URL;
        }
    }

    public static String k1RnCK1W(long j10, String str) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(j10);
            return simpleDateFormat.format(calendar.getTime());
        } catch (Exception unused) {
            return "";
        }
    }

    public static String k3b39g5(Context context) {
        return LNd998w.egsKh(context);
    }

    public static String k85yoboL(String str) {
        if (str == null) {
            return null;
        }
        try {
            Matcher matcher = Pattern.compile("(?<!\\d)\\d{10}(?!\\d)").matcher(str);
            if (matcher.find()) {
                return matcher.group();
            }
            return null;
        } catch (Exception e10) {
            if (!jAM6dcNA) {
                return null;
            }
            e10.getMessage();
            return null;
        }
    }

    public static int kD6QDVn(Date date, Date date2) {
        if (date2.before(date)) {
            return -1;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        int i10 = 0;
        while (calendar.getTime().before(date2)) {
            calendar.add(2, 1);
            i10++;
        }
        return i10;
    }

    public static void kHUok5hr(Activity activity, int i10) {
        InputMethodManager inputMethodManager;
        if (activity == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || activity.getCurrentFocus() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), i10);
    }

    public static int kOOHmYh(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(5);
    }

    public static boolean kYt7w(Context context) {
        return "true".equalsIgnoreCase((String) LNd998w.yiLiUsMh(context, "isCAeligible").getOrDefault("isCAeligible", SDKConstants.FALSE));
    }

    public static String ksKCnVS(String str) {
        String[] strArrSplit = str.trim().replace(SFMiYa.COLON, ".").split(" ");
        boolean z10 = false;
        float fFloatValue = Float.valueOf(strArrSplit[0]).floatValue();
        String str2 = strArrSplit[1];
        if (str2.equalsIgnoreCase("AM") && ((int) fFloatValue) == 12) {
            z10 = true;
        }
        if ((str2.equalsIgnoreCase("PM") && ((int) fFloatValue) != 12) || z10) {
            fFloatValue += 12.0f;
        }
        if (fFloatValue >= 6.0f && fFloatValue < 12.0f) {
            return "Morning";
        }
        if (fFloatValue >= 12.0f && fFloatValue < 15.0f) {
            return "Afternoon";
        }
        if (fFloatValue < 15.0f || fFloatValue >= 18.0f) {
            return (fFloatValue < 18.0f || fFloatValue >= 21.0f) ? "Night" : "Evening";
        }
        return "Late Afternoon";
    }

    public static Map kuaYnerb(Context context) {
        HashMap map = new HashMap();
        map.put("email", ajI4U(context));
        map.put(HicDZW.KEY_PHONE, jQ1un5PA(context));
        map.put("displayName", supclA(context));
        map.put(SFMiYa.KEY_SIGN_UP_FIRST_NAME, ax4dV(context));
        map.put(SFMiYa.KEY_SIGN_UP_LAST_NAME, pwNLHN6(context));
        map.put("gender", pv6OM(context));
        map.put("profileImage", k3b39g5(context));
        return map;
    }

    public static boolean kwniG() {
        return true;
    }

    public static void l7N8t() {
        try {
            ProgressDialog progressDialog = rJCQt16;
            if (progressDialog == null || !progressDialog.isShowing()) {
                return;
            }
            rJCQt16.dismiss();
            rJCQt16 = null;
        } catch (Exception e10) {
            if (jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public static boolean lAA5v0F(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                context.getPackageManager().getPackageInfo(str, 1);
                return true;
            } catch (PackageManager.NameNotFoundException | Exception unused) {
            }
        }
        return false;
    }

    public static boolean lJEvO(String str, List list, List list2) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("URL cannot be empty or null");
        }
        try {
            String strQCP0O = qCP0O(str);
            String lowerCase = strQCP0O != null ? strQCP0O.toLowerCase() : null;
            boolean zXaBTL6e = list != null ? xaBTL6e(lowerCase, list) : false;
            return (zXaBTL6e || list2 == null) ? zXaBTL6e : sMxPLer(lowerCase, list2);
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean lLajV96G(Context context) {
        if (context != null) {
            return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).qLLw0g(SFMiYa.KEY_IS_BANK_CUSTOMER, false, false);
        }
        return false;
    }

    public static void lOS5q(Context context) {
        if (context != null) {
            C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).eImdmIyv("isCreditCard", true, true);
        }
    }

    public static boolean lRish(Double d10) {
        return d10.doubleValue() % 1.0d == 0.0d;
    }

    public static int leZeY(Activity activity) {
        return LNd998w.sgXstV(activity);
    }

    public static Boolean lfkSI(String str) {
        try {
            return Integer.valueOf(str) != null ? Boolean.TRUE : Boolean.FALSE;
        } catch (NumberFormatException unused) {
            return Boolean.FALSE;
        }
    }

    public static String m7KrVcu() {
        return FtRxP0tp.zDWsfFRp;
    }

    public static boolean m8rcW6() {
        return XbU7b.zDWsfFRp().getBoolean("isHTTP3Enabled", false);
    }

    public static boolean m9CVKvQy(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.toLowerCase().startsWith(SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT) && context != null) {
            Intent intent = new Intent("android.intent.action.SENDTO");
            intent.setData(Uri.parse(str));
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            }
            return true;
        }
        if (str.startsWith(SFMiYa.CALL_URI_CONSTANT_PREFIX)) {
            context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse(str)));
            return true;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("url_open");
        if (TextUtils.isEmpty(queryParameter) || !queryParameter.equalsIgnoreCase("ext_browser")) {
            return false;
        }
        context.startActivity(new Intent("android.intent.action.VIEW", uri));
        return true;
    }

    public static boolean mHsPVeZ1(Context context, long j10, long j11, long j12) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jYdGaB1bU = ydGaB1bU(context, SFMiYa.APP_RATING_5_STAR_TIMESTAMP);
        if (jYdGaB1bU != 0 && jCurrentTimeMillis - jYdGaB1bU < j10) {
            return false;
        }
        long jYdGaB1bU2 = ydGaB1bU(context, SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP);
        if (jYdGaB1bU2 != 0 && jCurrentTimeMillis - jYdGaB1bU2 < j11) {
            return false;
        }
        long jYdGaB1bU3 = ydGaB1bU(context, SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP);
        return jYdGaB1bU3 == 0 || jCurrentTimeMillis - jYdGaB1bU3 >= j12;
    }

    public static String mK94T(String str, String str2, String str3) {
        try {
            return new SimpleDateFormat(str3).format(new SimpleDateFormat(str2, Locale.ENGLISH).parse(str));
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    public static void mO2eijT(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || activity.getCurrentFocus() == null || activity.getCurrentFocus().getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
    }

    public static int mTWLV(float f10, Context context) {
        return (int) (f10 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static String mVdmkF(Double d10) {
        return new DecimalFormat("##,##,##,##,###.##").format(d10);
    }

    public static void mVyDwN(String str, String str2, Context context, String str3) {
        String strHFmLjv = hFmLjv(str, str2, context);
        Intent intent = new Intent("android.intent.action.SEND");
        if (str3 == null) {
            str3 = "error@paytm.com";
        }
        intent.putExtra("android.intent.extra.EMAIL", new String[]{str3});
        intent.putExtra("android.intent.extra.SUBJECT", "Something went wrong");
        intent.putExtra("android.intent.extra.TEXT", strHFmLjv);
        intent.setType(SFMiYa.EMAIL_TYPE_FOR_INTENT);
        context.startActivity(Intent.createChooser(intent, "Select Email Sending App :"));
    }

    public static String mam7B(Double d10) {
        if (mVdmkF(d10).indexOf(".") > 0) {
            if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
                return b1ka9(d10);
            }
            return "0" + b1ka9(d10);
        }
        if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
            return mVdmkF(d10);
        }
        return "0" + mVdmkF(d10);
    }

    public static boolean mbqfW(String str) {
        return str.startsWith("https://play.google.com/store/apps/") || str.startsWith("http://play.google.com/store/apps/");
    }

    public static String mdZSo(Context context) {
        return LNd998w.gOqrBax(context);
    }

    public static boolean mnnFu(String str) {
        return str.startsWith("market://");
    }

    public static boolean mpAwBV(String str, Context context) {
        return str.startsWith(FtRxP0tp.oZ7qYn);
    }

    public static boolean mtvoSHYx(Context context) {
        int simState = ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getSimState();
        return (simState == 0 || simState == 1 || simState == 2 || simState == 3 || simState == 4 || simState != 5) ? false : true;
    }

    public static String myMyVU(Context context) {
        return LNd998w.zPJpxWz(context);
    }

    public static String n40GqHTQ(Context context) {
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo("userType", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static void n84TFkA9() {
        LNd998w.ivfTYNl();
    }

    public static String nCkWf(Context context) {
        return LNd998w.z3luKc(context);
    }

    public static boolean nMgzJAb(String str) {
        try {
            List listEszJ2B0a = eszJ2B0a(rCZ0V());
            List listEszJ2B0a2 = eszJ2B0a(jwHWK());
            String strQCP0O = qCP0O(str);
            return strQCP0O != null && (xaBTL6e(strQCP0O, listEszJ2B0a2) || sMxPLer(strQCP0O, listEszJ2B0a));
        } catch (Exception e10) {
            e10.getMessage();
            return false;
        }
    }

    public static boolean nTsRtF9(String str) {
        Iterator<String> it2 = Uri.parse(str).getQueryParameterNames().iterator();
        while (it2.hasNext()) {
            if (it2.next().equalsIgnoreCase("buyInsuranceEnabled")) {
                return true;
            }
        }
        return false;
    }

    public static HashMap nZaGFW(Context context) {
        HashMap map = new HashMap();
        if (context != null) {
            map.put("sso_token", VVpVRy.zDWsfFRp(context));
        }
        map.put("Content-Type", "application/json");
        return map;
    }

    public static boolean nuVNgEgU(String str) {
        return !TextUtils.isEmpty(str) && Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(str).matches();
    }

    public static String nyeBEo(Context context, String str, String str2, String str3) {
        try {
            Locale locale = Locale.ENGLISH;
            return new SimpleDateFormat(str3, locale).format(new SimpleDateFormat(str2, locale).parse(str));
        } catch (ParseException e10) {
            if (jAM6dcNA) {
                e10.getMessage();
            }
            return "";
        } catch (Exception e11) {
            if (jAM6dcNA) {
                e11.getMessage();
            }
            return "";
        }
    }

    public static int o2Yc6s8(Context context) {
        return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).rJCQt16(SFMiYa.KEY_IS_VERIFIED_EMAIL, 0, true);
    }

    public static boolean o8XBpFs(String str) {
        return str.startsWith("paytmmp://") || str.startsWith(SFMiYa.DEEPLINK_SCHEMA_PAYTM_MALL);
    }

    public static String oFBLnx7() {
        return LNd998w.oyaOvpOs();
    }

    public static List oG3PNj(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            if (str != null) {
                if (!str.startsWith("http")) {
                    str = "https://" + str;
                }
                String strRE2D9ww = rE2D9ww(str);
                if (strRE2D9ww != null) {
                    arrayList.add(strRE2D9ww);
                }
            }
        }
        return arrayList;
    }

    public static String oZ7qYn(Context context, String str) {
        int iOsx7Pl0E = BgOcqi.osx7Pl0E(context, BgOcqi.aXYSYCVY());
        try {
            if (!TextUtils.isEmpty(String.valueOf(iOsx7Pl0E))) {
                return str + "&lang_id=" + String.valueOf(iOsx7Pl0E);
            }
        } catch (NumberFormatException unused) {
        }
        return str;
    }

    public static String oZuW0(Context context) {
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo(SFMiYa.KEY_KYC_GENDER, "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String oqgjooY(int i10) {
        if (i10 >= 11 && i10 <= 13) {
            return "th";
        }
        int i11 = i10 % 10;
        if (i11 == 1) {
            return "st";
        }
        if (i11 != 2) {
            return i11 != 3 ? "th" : "rd";
        }
        return "nd";
    }

    public static HashMap osx7Pl0E(HashMap map, Context context) {
        return LNd998w.aXYSYCVY(map, context);
    }

    public static boolean ouycaSm(String str) {
        if (str != null) {
            return str.equalsIgnoreCase("hi") || str.equalsIgnoreCase("en") || str.equalsIgnoreCase("ta") || str.equalsIgnoreCase("te") || str.equalsIgnoreCase("kn") || str.equalsIgnoreCase("pa") || str.equalsIgnoreCase("mr") || str.equalsIgnoreCase("gu") || str.equalsIgnoreCase("bn") || str.equalsIgnoreCase("or") || str.equalsIgnoreCase("ml");
        }
        return false;
    }

    public static void ovlLw(String str, TextView textView) {
        try {
            Typeface typefaceCreate = (textView.getTypeface() == null || textView.getTypeface() != null) ? Typeface.create("sans-serif-medium", 1) : null;
            Typeface typefaceCreate2 = (textView.getTypeface() == null || textView.getTypeface() != null) ? Typeface.create("sans-serif-light", 0) : null;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit == null) {
                return;
            }
            int length = strArrSplit[0].length();
            int length2 = str.length();
            spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate), 0, length, 34);
            if (strArrSplit.length > 1) {
                spannableStringBuilder.setSpan(new CustomTypefaceSpan("", typefaceCreate2), length, length2, 34);
            }
            textView.setText(spannableStringBuilder);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static int owktvLvb(CellInfo cellInfo) {
        if (wzitIAJ8() >= 29) {
            return cellInfo.getCellSignalStrength().getLevel();
        }
        if (cellInfo instanceof CellInfoGsm) {
            return ((CellInfoGsm) cellInfo).getCellSignalStrength().getLevel();
        }
        if (cellInfo instanceof CellInfoCdma) {
            return ((CellInfoCdma) cellInfo).getCellSignalStrength().getLevel();
        }
        if (cellInfo instanceof CellInfoWcdma) {
            return ((CellInfoWcdma) cellInfo).getCellSignalStrength().getLevel();
        }
        if (cellInfo instanceof CellInfoLte) {
            return ((CellInfoLte) cellInfo).getCellSignalStrength().getLevel();
        }
        return -1;
    }

    public static int oyaOvpOs(Date date, Date date2) {
        if (date2.before(date)) {
            return -1;
        }
        return ((int) TimeUnit.DAYS.convert(date2.getTime() - date.getTime(), TimeUnit.MILLISECONDS)) + 1;
    }

    public static String p5ixf7A(String str) {
        try {
            Matcher matcher = Pattern.compile("(?<=watch\\?v=|/videos/|embed\\/)[^#\\&\\?]*").matcher(str);
            if (matcher.find()) {
                return matcher.group();
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static void p9kPGd(Context context, String str) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        LNd998w.ax4dV(context, "referrer", str);
    }

    public static String pCNha(Context context, String str) {
        return LNd998w.aNB31q(context, str);
    }

    public static String pGHyP(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, SFMiYa.KEY_EXT_USER_ID, "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String pIeOLUO0(double d10) {
        try {
            return new DecimalFormat("##,##,##,##,##,##,###").format(d10);
        } catch (Exception unused) {
            return "" + d10;
        }
    }

    public static String pOWyalWZ(Context context, String str) {
        try {
            StringBuilder sb2 = new StringBuilder();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return sb2.toString();
                }
                sb2.append(line);
            }
        } catch (IOException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String pRC4y(Context context) {
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo(SFMiYa.KEY_USER_IMAGE, "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String pXVfQS(Context context) {
        return dhljW(context);
    }

    public static void pYrsb(Activity activity, AAnYcst aAnYcst) {
        if (FtRxP0tp.oZ7qYn()) {
            return;
        }
        C6.AAnYcst aAnYcstYxejkub = C6.AAnYcst.yxejkub(activity.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY);
        boolean zQLLw0g = aAnYcstYxejkub.qLLw0g(SFMiYa.SCREEN_DISABLE_RECORDING, true, true);
        if (FtRxP0tp.dUI84() ? aAnYcstYxejkub.qLLw0g(SFMiYa.FLAG_SCREEN_MODE_ENABLE, true, true) : true) {
            if (aAnYcst == AAnYcst.Secured || (aAnYcst == AAnYcst.Restricted && zQLLw0g)) {
                activity.getWindow().setFlags(8192, 8192);
            } else {
                activity.getWindow().clearFlags(8192);
            }
        }
    }

    public static String pe41HzYS(Calendar calendar, Calendar calendar2) {
        return DateUtils.getRelativeTimeSpanString(calendar2.getTimeInMillis(), calendar.getTimeInMillis(), BonusExtensionDefaults.MILLIS_PER_DAY, 2).toString();
    }

    public static boolean pfHToxF(Context context) {
        if (context != null) {
            return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).qLLw0g(SFMiYa.KEY_IS_PRIME, false, true);
        }
        return false;
    }

    public static int pjLCAo(Context context) {
        if (!VVpVRy.eLbhX59K(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return -1;
        }
        for (CellInfo cellInfo : ((TelephonyManager) context.getSystemService(HicDZW.KEY_PHONE)).getAllCellInfo()) {
            if (cellInfo.isRegistered()) {
                cellInfo.toString();
                return owktvLvb(cellInfo);
            }
        }
        return -1;
    }

    public static String pv6OM(Context context) {
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo(SFMiYa.KEY_GENDER, "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String pwNLHN6(Context context) {
        if (context == null) {
            return null;
        }
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo("last name", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static String q1ORKN(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            String[] strArrSplit = str.toLowerCase().split(" ");
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                sb2.append(Character.toUpperCase(strArrSplit[i10].charAt(0)));
                sb2.append(strArrSplit[i10].substring(1));
                if (i10 < strArrSplit.length - 1) {
                    sb2.append(' ');
                }
            }
            return sb2.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static String q621agW(Context context, TelephonyManager telephonyManager) {
        return LNd998w.hOK23P5(context, telephonyManager);
    }

    public static String qCP0O(String str) {
        try {
            String host = new URL(str).getHost();
            return (host == null || !host.startsWith("www.")) ? host : host.substring(4);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public static void qIyFhFZs(Context context, String str, long j10) {
        if (context != null) {
            C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).nyeBEo(str, j10, true);
        }
    }

    public static boolean qLLw0g(String str) {
        return Pattern.compile(SFMiYa.GENERAL_URL_REGEX).matcher(str).find();
    }

    public static int qTUhfZ(Activity activity) {
        return LNd998w.ydGaB1bU(activity);
    }

    public static String r1Qlf(Context context) {
        return LNd998w.ceTXybVl(context);
    }

    public static String r5PETn(Context context) {
        return LNd998w.c1pvtY(context);
    }

    public static String rCZ0V() {
        try {
            return XbU7b.zDWsfFRp().getString("externalWhiteListedWebViewDomain");
        } catch (Exception unused) {
            return SFMiYa.EXTERNAL_URL;
        }
    }

    public static String rD35B(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, SFMiYa.KEY_KYC_LAST_NAME, "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String rE2D9ww(String str) {
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException e10) {
            e10.getMessage();
            return null;
        }
    }

    public static boolean rFPiQv6(String str, Context context, boolean z10) {
        return !TextUtils.isEmpty(str) && Pattern.compile(SFMiYa.EMAIL_REG_EX).matcher(str).find();
    }

    public static boolean rGuJugJ(String str) {
        return str.equalsIgnoreCase("mobile_prepaid") || str.equalsIgnoreCase("mobile_postpaid") || str.equalsIgnoreCase(SFMiYa.URL_TYPE_DATACARD_PREPAID_1) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_DATACARD_POSTPAID_1) || str.equalsIgnoreCase("mobile-prepaid") || str.equalsIgnoreCase("mobile-postpaid") || str.equalsIgnoreCase(SFMiYa.URL_TYPE_DATACARD_PREPAID_2) || str.equalsIgnoreCase(SFMiYa.URL_TYPE_DATACARD_POSTPAID_2) || str.equalsIgnoreCase("dth") || str.equalsIgnoreCase("utility") || SFMiYa.URL_TYPE_CREDIT_CARD.equalsIgnoreCase(str) || "automatic".equalsIgnoreCase(str);
    }

    public static Date rJCQt16(String str, String str2, String str3) {
        try {
            return (TextUtils.isEmpty(str3) ? new SimpleDateFormat(str2, Locale.ENGLISH) : new SimpleDateFormat(str2, Locale.getDefault())).parse(str);
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static boolean rJZoEBN(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, SFMiYa.COUNTRY_CODE, "");
        C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).qLLw0g(SFMiYa.OAUTH_MOCK_IS_INTERNATIONAL, false, false);
        return (strWtGiK9b == null || strWtGiK9b.isEmpty() || strWtGiK9b.equalsIgnoreCase("91")) ? false : true;
    }

    public static String rJf1uA1G(String str) {
        try {
            return mam7B(Double.valueOf(Double.parseDouble(str)));
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }

    public static boolean rOicYIrx(Context context, String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                ArrayList arrayList = new ArrayList(Arrays.asList(aNB31q(context).trim().split("\\.")));
                ArrayList arrayList2 = new ArrayList(Arrays.asList(str.trim().split("\\.")));
                if (arrayList.size() < 3) {
                    arrayList.add("0");
                }
                if (arrayList2.size() < 3) {
                    arrayList2.add("0");
                }
                if (Integer.parseInt((String) arrayList.get(0)) > Integer.parseInt((String) arrayList2.get(0))) {
                    return true;
                }
                if (Integer.parseInt((String) arrayList.get(0)) == Integer.parseInt((String) arrayList2.get(0))) {
                    if (Integer.parseInt((String) arrayList.get(1)) > Integer.parseInt((String) arrayList2.get(1))) {
                        return true;
                    }
                    if (Integer.parseInt((String) arrayList.get(1)) == Integer.parseInt((String) arrayList2.get(1))) {
                        String strSubstring = (String) arrayList.get(2);
                        String str2 = (String) arrayList2.get(2);
                        if (strSubstring.length() > 2) {
                            strSubstring = strSubstring.substring(0, 2);
                            str2 = str2 + "0";
                        } else if (strSubstring.length() > 1) {
                            str2 = str2 + "0";
                        }
                        if (Integer.parseInt(strSubstring) >= Integer.parseInt(str2)) {
                            return true;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static boolean rjEcYLh(List list, String str) {
        if (str != null && !str.isEmpty() && list != null && !list.isEmpty()) {
            String strRE2D9ww = rE2D9ww(str);
            if (strRE2D9ww == null) {
                return false;
            }
            if (oG3PNj(list).contains(strRE2D9ww)) {
                return true;
            }
        }
        return jcL6PiUV(str) || ahxwvx7(str) || aaT6EaG(str);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0057 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:? A[RETURN, SYNTHETIC] */
    public static boolean rjljd6i(Context context) {
        int i10;
        try {
            PackageManager packageManager = context.getPackageManager();
            i10 = 0;
            for (ApplicationInfo applicationInfo : packageManager.getInstalledApplications(128)) {
                try {
                    try {
                        String[] strArr = packageManager.getPackageInfo(applicationInfo.packageName, 4096).requestedPermissions;
                        if (strArr != null) {
                            for (String str : strArr) {
                                if (str.equals("android.permission.ACCESS_MOCK_LOCATION") && !applicationInfo.packageName.equals(context.getPackageName())) {
                                    i10++;
                                }
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e10) {
                        e10.getMessage();
                    }
                } catch (Exception e11) {
                    e = e11;
                    e.getMessage();
                    if (i10 > 0) {
                        return true;
                    }
                    return false;
                }
            }
        } catch (Exception e12) {
            e = e12;
            i10 = 0;
        }
        if (i10 > 0) {
            return true;
        }
        return false;
    }

    public static boolean roOlr(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i10 = 0;
        while (i10 < iMax) {
            int i11 = i10 < strArrSplit.length ? Integer.parseInt(strArrSplit[i10]) : 0;
            int i12 = i10 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i10]) : 0;
            if (i11 < i12) {
                return false;
            }
            if (i11 > i12) {
                return true;
            }
            i10++;
        }
        return true;
    }

    public static long rrOpSI() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
    }

    public static String rtsRj(String str, String str2) {
        try {
            return new SimpleDateFormat(str, Locale.ENGLISH).format(new Date(Long.parseLong(str2)));
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static String rxiMtKDl(Context context) {
        if (context != null) {
            return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo("kyc_state", "", true);
        }
        return null;
    }

    public static boolean sMxPLer(String str, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strSubstring = (String) it2.next();
            if (strSubstring.startsWith("www.")) {
                strSubstring = strSubstring.substring(4);
            }
            if (str != null && str.equalsIgnoreCase(strSubstring)) {
                return true;
            }
        }
        return false;
    }

    public static String sVizei(Context context) {
        if (context != null) {
            C6.AAnYcst aAnYcstMTWLV = C6.AAnYcst.mTWLV(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
            String strBsO5Vo = aAnYcstMTWLV.bsO5Vo("oauth_login_method", "", false);
            if (strBsO5Vo != null && !strBsO5Vo.isEmpty()) {
                return strBsO5Vo;
            }
            String strBsO5Vo2 = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo("oauth_login_method", "", true);
            if (strBsO5Vo2 != null && !strBsO5Vo2.isEmpty() && !com.paytm.network.MY3jR.eszJ2B0a(strBsO5Vo2)) {
                aAnYcstMTWLV.wtGiK9b("oauth_login_method", strBsO5Vo2, false);
                return strBsO5Vo2;
            }
        }
        return SFMiYa.SIMPLE_LOGIN;
    }

    public static String sgCXktTD(Context context) {
        String strAx4dV = ax4dV(context);
        String strPwNLHN6 = pwNLHN6(context);
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        if (TextUtils.isEmpty(strAx4dV)) {
            strAx4dV = "";
        }
        sb2.append(strAx4dV);
        if (!TextUtils.isEmpty(strPwNLHN6)) {
            str = " " + strPwNLHN6;
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static String sgXstV(Context context) {
        return LNd998w.q1ORKN(context);
    }

    public static String sgsBv(String str) {
        int iIndexOf;
        return (str == null || str.isEmpty() || (iIndexOf = str.indexOf("?")) == -1) ? str : str.substring(0, iIndexOf);
    }

    public static void sisiEl(Context context, EditText editText, int i10) {
        if (editText == null) {
            return;
        }
        if (wzitIAJ8() >= 14) {
            editText.setTypeface(Typeface.create("sans-serif", 0));
        } else {
            editText.setTypeface(null, 0);
        }
    }

    public static void sjlceay(Context context) {
        if (context != null) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("market://details?id=" + context.getPackageName()));
                intent.addFlags(268435456);
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + context.getPackageName())));
            }
        }
    }

    public static String smw6jwGK(Double d10) {
        return new DecimalFormat("##,##,##,##,##0.00").format(d10);
    }

    public static String supclA(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, "display_name", "");
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String sxIF4R1(Context context) {
        return LNd998w.gA0EO(context);
    }

    public static boolean t6NhO2(Context context) {
        return LNd998w.kOOHmYh(context);
    }

    public static int tF6en9aP(Context context) {
        return LNd998w.myMyVU(context);
    }

    public static String tLvuDX9(String str) {
        try {
            return new SimpleDateFormat("hh:mm a").format(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").parse(str));
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static boolean tV9jQB5(Context context, Location location) {
        boolean zIsMock = Build.VERSION.SDK_INT >= 31 ? location.isMock() : location.isFromMockProvider();
        if (zIsMock) {
            zIsMock = rjljd6i(context);
        }
        return !zIsMock;
    }

    public static void tsmgBj0M(Context context, Location location) {
        if (location.getLatitude() == 0.0d && location.getLatitude() == 0.0d) {
            return;
        }
        long jIvfTYNl = ZQB7k.eszJ2B0a.ivfTYNl() / 1000;
        location.getLatitude();
        location.getLongitude();
        C6.AAnYcst aAnYcstMTWLV = C6.AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
        aAnYcstMTWLV.wtGiK9b(SFMiYa.PREF_KEY_LATITUDE, String.valueOf(location.getLatitude()), false);
        aAnYcstMTWLV.wtGiK9b(SFMiYa.PREF_KEY_LONGITUDE, String.valueOf(location.getLongitude()), false);
        aAnYcstMTWLV.nyeBEo(SFMiYa.PREF_KEY_LAST_LOCATION_TIME, jIvfTYNl, false);
        aAnYcstMTWLV.eImdmIyv(SFMiYa.LOCATION_INTEGRITY_KEY, tV9jQB5(context, location), false);
    }

    public static String u4hrVG5i(long j10) {
        return new SimpleDateFormat("dd MMM yyyy hh:mm:ss a").format(new Date(j10));
    }

    public static boolean uGNMI(String str, Context context) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static int uTIfLNK0(Context context) {
        return LNd998w.zDWsfFRp(context);
    }

    public static void uYRSwDm(Activity activity) {
        if (activity == null || FtRxP0tp.zPJpxWz || ytuWpJ(activity)) {
            return;
        }
        activity.getWindow().setFlags(8192, 8192);
    }

    public static void uahdTd(Activity activity, int i10) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        activity.getWindow().setStatusBarColor(i10);
    }

    public static String ueK9oLv(Context context) {
        if (context == null) {
            return null;
        }
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo("userName", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static void um2Aw(Context context) {
        try {
            ProgressDialog progressDialog = rJCQt16;
            if (progressDialog == null || !progressDialog.isShowing() || context == null) {
                return;
            }
            rJCQt16.dismiss();
            rJCQt16 = null;
        } catch (Exception e10) {
            if (jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public static int vBYu1(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void vOPeUOp(Context context, Boolean bool) {
        C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).eImdmIyv(SFMiYa.SCREEN_DISABLE_RECORDING, bool.booleanValue(), true);
    }

    public static void vX83xAS8(Context context, String str, String str2) {
        if (context == null || str2 == null) {
            return;
        }
        String strZDWsfFRp = VVpVRy.zDWsfFRp(context);
        if (!TextUtils.isEmpty(strZDWsfFRp)) {
            String str3 = "/" + strZDWsfFRp;
            if (str2.contains(str3)) {
                str2 = str2.replace(str3, "");
            }
        }
        String strELbhX59K = VVpVRy.eLbhX59K(context);
        if (!TextUtils.isEmpty(strELbhX59K)) {
            String str4 = "/" + strELbhX59K;
            if (str2.contains(str4)) {
                str2 = str2.replace(str4, "");
            }
        }
        AXWzg4r.rJCQt16(context, str, str2);
    }

    public static String vY04b(Context context) {
        String strBsO5Vo = C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).bsO5Vo(SFMiYa.KEY_USER_TYPE_MERCHANT, "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public static int vZ7b2(Context context, WifiManager wifiManager) {
        Integer numValueOf;
        if (wzitIAJ8() >= 29 && VVpVRy.eLbhX59K(context, "android.permission.ACCESS_NETWORK_STATE")) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            try {
                numValueOf = Integer.valueOf(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).getSignalStrength());
            } catch (Exception e10) {
                e10.getMessage();
                return -1;
            }
        } else {
            if (!VVpVRy.zDWsfFRp(context, new ArrayList(Arrays.asList("android.permission.ACCESS_WIFI_STATE", "android.permission.ACCESS_FINE_LOCATION")))) {
                return -1;
            }
            numValueOf = Integer.valueOf(wifiManager.getConnectionInfo().getRssi());
        }
        return WifiManager.calculateSignalLevel(numValueOf.intValue(), 5);
    }

    public static boolean vtWRdB6(Context context) {
        if (context != null) {
            return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).qLLw0g(SFMiYa.KEY_IS_EMAIL_NOTIFICATION_ENABLED, false, false);
        }
        return false;
    }

    public static void vvJ24K(Context context, long j10) {
        C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).nyeBEo(SFMiYa.SP_LAST_EXPLICITLY_LOGOUT_TIMESTAMP, j10, false);
    }

    public static String wZvYQ(Long l10, String str) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(l10.longValue());
            return new SimpleDateFormat(str).format(calendar.getTime());
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public static boolean wbdsoq(String str, String str2) {
        List listEszJ2B0a = eszJ2B0a(XbU7b.zDWsfFRp().getString(str2));
        String strQCP0O = qCP0O(str);
        return strQCP0O != null && xaBTL6e(strQCP0O, listEszJ2B0a);
    }

    public static String wsnPLH(Context context) {
        String strWtGiK9b = LNd998w.wtGiK9b(context, SFMiYa.COUNTRY_CODE, "");
        LNd998w.wtGiK9b(context, SFMiYa.OAUTH_MOCK_COUNTRY_CODE, "").getClass();
        if (strWtGiK9b.equals("")) {
            return null;
        }
        return strWtGiK9b;
    }

    public static String wtGiK9b(double d10) {
        try {
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getInstance(Locale.ENGLISH);
            decimalFormat.applyPattern("##,##,##,##,###.##");
            return decimalFormat.format(d10);
        } catch (Exception unused) {
            return new DecimalFormat("##,##,##,##,###.##").format(d10);
        }
    }

    public static int wzitIAJ8() {
        return Build.VERSION.SDK_INT;
    }

    public static String xAepMXB() {
        if (BgOcqi.aXYSYCVY() == 1) {
            return SDKConstants.GA_LABEL_ENG_LANG;
        }
        return Locale.getDefault().getLanguage() + "-IN";
    }

    public static boolean xaBTL6e(String str, List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String strSubstring = (String) it2.next();
            if (strSubstring.startsWith("www.")) {
                strSubstring = strSubstring.substring(4);
            }
            if (str != null) {
                if (str.toLowerCase().endsWith("." + strSubstring.toLowerCase()) || str.equalsIgnoreCase(strSubstring)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean xh7Miikf(String str, Context context, boolean z10) {
        return !TextUtils.isEmpty(str) && Pattern.compile("^([6,7,8,9]{1}+[0-9]{9})$").matcher(str).find();
    }

    public static String xtDvlagA(String str) {
        if (str.startsWith("https://play.google.com/store/apps/")) {
            return "https://play.google.com/store/apps/";
        }
        return str.startsWith("http://play.google.com/store/apps/") ? "http://play.google.com/store/apps/" : "";
    }

    public static boolean xtQACAHT(String str) {
        return str.startsWith("upi://");
    }

    public static boolean yFlnvGrD(String str) {
        try {
            try {
                new URL(str);
                return true;
            } catch (MalformedURLException e10) {
                if (!jAM6dcNA) {
                    return false;
                }
                e10.getMessage();
                return false;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public static int yRR2N(Context context) {
        return LNd998w.f4bPf(context);
    }

    public static String yRhi0ouT(Context context) {
        return LNd998w.sMxPLer(context);
    }

    public static long ydGaB1bU(Context context, String str) {
        return C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).rtsRj(str, 0L, true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002d  */
    /* JADX WARN: Code duplicated, block: B:13:0x0030 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x004c A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c0 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00c6 A[Catch: Exception -> 0x00e2, TryCatch #0 {Exception -> 0x00e2, blocks: (B:8:0x0019, B:10:0x0021, B:45:0x00d9, B:13:0x0030, B:15:0x003b, B:17:0x0041, B:19:0x004c, B:22:0x005e, B:24:0x0068, B:26:0x0077, B:28:0x007d, B:32:0x0086, B:34:0x0090, B:36:0x009a, B:38:0x00a4, B:43:0x00d0, B:39:0x00c0, B:41:0x00c6), top: B:50:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    public static String yeAakhkZ(String str) {
        String str2;
        int i10;
        String str3;
        String strValueOf;
        int i11;
        String str4;
        String strHk3cm;
        String strValueOf2 = "";
        if (str == null || str.isEmpty()) {
            return "";
        }
        String strTrim = str.trim();
        String[] strArrSplit = strTrim.split("\\s+");
        int length = strArrSplit.length;
        if (length == 1) {
            try {
                if (!strArrSplit[0].isEmpty()) {
                    strValueOf2 = String.valueOf(strArrSplit[0].charAt(0));
                } else if (length >= 2) {
                    str2 = strArrSplit[0];
                    i10 = length - 1;
                    str3 = strArrSplit[i10];
                    if (!str2.isEmpty() && !str3.isEmpty()) {
                        if (Character.isLetter(str2.charAt(0))) {
                            strValueOf = "".concat(String.valueOf(str2.charAt(0)));
                            i11 = 0;
                        } else {
                            strValueOf = "";
                            i11 = -1;
                        }
                        str4 = strValueOf;
                        if (Character.isLetter(str3.charAt(0))) {
                            strValueOf2 = strValueOf.concat(String.valueOf(str3.charAt(0)));
                            strValueOf = strValueOf2;
                        } else {
                            i10 = -1;
                        }
                        if (!str4.isEmpty() && !strValueOf2.isEmpty()) {
                            strValueOf2 = strValueOf;
                        }
                        strHk3cm = hk3cm(strArrSplit, str4, strValueOf2, i11, i10);
                        if (strHk3cm.isEmpty()) {
                            strValueOf = strHk3cm;
                        } else if (!Character.isDigit(str2.charAt(0)) && Character.isDigit(str3.charAt(0))) {
                            strValueOf = str2.charAt(0) + String.valueOf(str3.charAt(0));
                        } else if (strValueOf.isEmpty()) {
                            strValueOf = String.valueOf(str2.charAt(0));
                        }
                        return strValueOf.trim().toUpperCase();
                    }
                }
            } catch (Exception unused) {
                return String.valueOf(strTrim.charAt(0)).trim().toUpperCase();
            }
        } else if (length >= 2) {
            str2 = strArrSplit[0];
            i10 = length - 1;
            str3 = strArrSplit[i10];
            if (!str2.isEmpty()) {
                if (Character.isLetter(str2.charAt(0))) {
                    strValueOf = "".concat(String.valueOf(str2.charAt(0)));
                    i11 = 0;
                } else {
                    strValueOf = "";
                    i11 = -1;
                }
                str4 = strValueOf;
                if (Character.isLetter(str3.charAt(0))) {
                    strValueOf2 = strValueOf.concat(String.valueOf(str3.charAt(0)));
                    strValueOf = strValueOf2;
                } else {
                    i10 = -1;
                }
                if (!str4.isEmpty()) {
                    strValueOf2 = strValueOf;
                }
                strHk3cm = hk3cm(strArrSplit, str4, strValueOf2, i11, i10);
                if (strHk3cm.isEmpty()) {
                    strValueOf = strHk3cm;
                } else if (!Character.isDigit(str2.charAt(0))) {
                    if (strValueOf.isEmpty()) {
                        strValueOf = String.valueOf(str2.charAt(0));
                    }
                } else if (strValueOf.isEmpty()) {
                    strValueOf = String.valueOf(str2.charAt(0));
                }
                return strValueOf.trim().toUpperCase();
            }
        }
        return strValueOf2.trim().toUpperCase();
    }

    public static boolean ygu2r() {
        return LNd998w.supclA();
    }

    public static String yiLiUsMh() {
        return LNd998w.uYRSwDm();
    }

    public static boolean ytuWpJ(Context context) {
        return !C6.AAnYcst.yxejkub(context.getApplicationContext(), CJRCommonNetworkCall.VerticalId.UTILITY).qLLw0g(SFMiYa.SCREEN_DISABLE_RECORDING, true, true);
    }

    public static boolean ywA25jds(Context context) {
        return LNd998w.iQPti(context);
    }

    public static boolean yxejkub(String str) {
        return !TextUtils.isEmpty(str) && str.contains("@");
    }

    public static String z3luKc(String str, String str2) {
        try {
            return zPJpxWz(fxjjp3L("HmacSHA256", str2.getBytes(), str.getBytes()));
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static String zDWsfFRp(Context context, String str) {
        String strOsx7Pl0E = Bv3FS.osx7Pl0E(str, context);
        if (ywA25jds(context)) {
            String strMdZSo = mdZSo(context);
            if (!TextUtils.isEmpty(strMdZSo)) {
                return strOsx7Pl0E + "&custId=" + strMdZSo;
            }
        }
        return strOsx7Pl0E;
    }

    public static String zPJpxWz(byte[] bArr) {
        char[] charArray = "0123456789abcdef".toCharArray();
        char[] cArr = new char[bArr.length * 2];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            byte b10 = bArr[i10];
            int i11 = i10 * 2;
            cArr[i11] = charArray[(b10 & UByte.MAX_VALUE) >>> 4];
            cArr[i11 + 1] = charArray[b10 & 15];
        }
        return new String(cArr);
    }

    public static void zY0gbzI(Context context, View view) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null || view == null || view.getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
    }

    public static InputFilter zgyCN88q(int i10, int i11) {
        return new MY3jR(i10, i11);
    }

    public static void ziEMq(Context context, TextView textView, int i10) {
        if (textView == null) {
            return;
        }
        if (wzitIAJ8() >= 14) {
            textView.setTypeface(Typeface.create("sans-serif", 0));
        } else {
            textView.setTypeface(null, 0);
        }
    }

    public static String zlPyDfl() {
        return LNd998w.rtsRj();
    }

    public static byte[] znIff(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i10 = 0; i10 < length; i10 += 2) {
            bArr[i10 / 2] = (byte) ((Character.digit(str.charAt(i10), 16) << 4) + Character.digit(str.charAt(i10 + 1), 16));
        }
        return bArr;
    }

    public static boolean zqwV0(String str) {
        return str.startsWith("http://m.p-y.tm") || str.startsWith("https://m.p-y.tm") || str.startsWith("https://p-y.tm") || str.startsWith("http://p-y.tm");
    }
}
