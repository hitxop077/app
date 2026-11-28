package net.one97.paytm.pluginupi.common.utils;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.telephony.TelephonyManager;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.paytm.network.utils.CJRNetworkConstants;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class Gyx10a {
    public static final Gyx10a eszJ2B0a = new Gyx10a();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.common.utils.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Gyx10a.kOOHmYh();
        }
    });
    public static final Lazy eLbhX59K = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.pluginupi.common.utils.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Gyx10a.qLLw0g();
        }
    });
    public static final int zDWsfFRp = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class MY3jR implements Serializable {
        public static final int $stable = 8;
        private String accountTypeValue;

        /* JADX INFO: renamed from: net.one97.paytm.pluginupi.common.utils.Gyx10a$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1876MY3jR extends MY3jR {
            public static final int $stable = 0;

            public C1876MY3jR() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C1876MY3jR(String accountTypeValue) {
                super(accountTypeValue, null);
                Intrinsics.checkNotNullParameter(accountTypeValue, "accountTypeValue");
            }

            public /* synthetic */ C1876MY3jR(String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? "ica" : str);
            }
        }

        public /* synthetic */ MY3jR(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        public final String getAccountTypeValue() {
            return this.accountTypeValue;
        }

        public final void setAccountTypeValue(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.accountTypeValue = str;
        }

        private MY3jR(String str) {
            this.accountTypeValue = str;
        }
    }

    public static final boolean aNB31q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.Lx1jI.rJZoEBN(context) | UpiGTMLoader.pv6OM().jwHWK();
    }

    public static final String egsKh() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb2 = new StringBuilder(32);
        for (int i10 = 0; i10 < 32; i10++) {
            sb2.append(secureRandom.nextInt(10));
        }
        return "PTM" + sb2.toString();
    }

    public static final void htsFy(Context context, String bankName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankName, "bankName");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("upi_onboarding_selected_bank", bankName, false);
    }

    public static final void jNLC3lHE(FragmentManager fragmentManager, Fragment fragment, int i10) {
        if (fragmentManager == null || fragment == null) {
            return;
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.n84TFkA9(i10, fragment, fragment.getClass().getSimpleName());
        uvR31TdRtsRj.qLLw0g();
    }

    public static final ArrayList kOOHmYh() {
        return CollectionsKt.arrayListOf(A5.RFQ3AA8.CHECK_MAGISK_BINARY, A5.RFQ3AA8.CHECK_ROOT_NATIVE, A5.RFQ3AA8.CHECK_SU_EXISTS, A5.RFQ3AA8.DANGEROUS_PROPS, A5.RFQ3AA8.DETECT_TEST_KEYS, A5.RFQ3AA8.KNOWN_ROOT_CLOAKING_PACKAGES, A5.RFQ3AA8.KNOWN_DANGEROUS_APPS, A5.RFQ3AA8.KNOWN_ROOT_PACKAGES, A5.RFQ3AA8.CHECK_WRITABLE_PATHS, A5.RFQ3AA8.CHECK_SU_PATHS);
    }

    public static final void oZ7qYn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).oZ7qYn("upi_plugin_landing_refferer_deeplink", false);
    }

    public static final ArrayList qLLw0g() {
        return CollectionsKt.arrayListOf(A5.MY3jR.CHECK_EMU_PATHS, A5.MY3jR.CHECK_EMU_KEYWORDS, A5.MY3jR.CHECK_EMU_KNOWN_NUMBERS);
    }

    public static final String rtsRj(Context context) {
        Object systemService = context != null ? context.getSystemService(p524r4.HicDZW.KEY_PHONE) : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        String strQ621agW = p497q7.Lx1jI.q621agW(context, (TelephonyManager) systemService);
        return strQ621agW == null ? "" : strQ621agW;
    }

    public static final boolean sVizei(Context context) {
        if (context == null) {
            return false;
        }
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return false;
        }
        return activeNetworkInfo.isConnected();
    }

    public static final String uYRSwDm(Context context, String ifsc) {
        Intrinsics.checkNotNullParameter(ifsc, "ifsc");
        if (!TextUtils.isEmpty(ifsc) && ifsc.length() > 4) {
            String strBxY7oY = UpiGTMLoader.pv6OM().bxY7oY();
            if (ifsc.length() > 3) {
                ifsc = ifsc.substring(0, 4);
                Intrinsics.checkNotNullExpressionValue(ifsc, "substring(...)");
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = ifsc.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            try {
                String string = Uri.parse(strBxY7oY).buildUpon().appendPath(upperCase + ".png").build().toString();
                Intrinsics.checkNotNull(string);
                return string;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final boolean ydGaB1bU(String str) {
        return StringsKt.equals(str, "401", true) || StringsKt.equals(str, "403", true) || StringsKt.equals(str, "410", true) || StringsKt.equals(str, "INT-1031", true) || StringsKt.equals(str, "I-1144", true);
    }

    public static final String yxejkub() {
        try {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            if (mY3jR.zDWsfFRp() == null) {
                return "paytm";
            }
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp = mY3jR.zDWsfFRp();
            if (jmXmcSiZDWsfFRp != null) {
                return jmXmcSiZDWsfFRp.getChannel();
            }
            return null;
        } catch (IllegalStateException unused) {
            return "paytm";
        }
    }

    public static final void zDWsfFRp(FragmentManager fragmentManager, Fragment fragment, int i10) {
        if (fragmentManager == null || fragment == null) {
            return;
        }
        androidx.fragment.app.UvR31Td uvR31TdRtsRj = fragmentManager.rtsRj();
        Intrinsics.checkNotNullExpressionValue(uvR31TdRtsRj, "beginTransaction(...)");
        uvR31TdRtsRj.eLbhX59K(i10, fragment, fragment.getClass().getSimpleName());
        uvR31TdRtsRj.qLLw0g();
    }

    public final void akPTh9t(String str) {
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E;
        Context applicationContext;
        if (str == null || str.length() <= 0 || (rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E()) == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
            return;
        }
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).wtGiK9b("upi_plugin_pref_key_deb_break_reason", str, true);
    }

    public final void baBvqf(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        mY3jR.aXYSYCVY(applicationContext).eImdmIyv("upi_plugin_initial_bank_linking", z10, true);
    }

    public final String bsO5Vo(String responseCode) {
        Intrinsics.checkNotNullParameter(responseCode, "responseCode");
        if (StringsKt.equals(responseCode, p449ok.MY3jR.H5_TYPE1.getResponseCode(), true)) {
            return "h5_1";
        }
        if (StringsKt.equals(responseCode, p449ok.MY3jR.H5_TYPE2.getResponseCode(), true)) {
            return "h5_2";
        }
        return StringsKt.equals(responseCode, p449ok.MY3jR.H5_TYPE3.getResponseCode(), true) ? "h5_3" : "";
    }

    public final String bzHsCEa(String mobileAppData) {
        Intrinsics.checkNotNullParameter(mobileAppData, "mobileAppData");
        return !TextUtils.isEmpty(mobileAppData) ? StringsKt.replace$default(StringsKt.replace$default(mobileAppData, "\n", "", false, 4, (Object) null), "\r", "", false, 4, (Object) null) : "";
    }

    public final String c1pvtY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strBsO5Vo = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).bsO5Vo("upi_plugin_onboarding_selected_bank", "", false);
        return strBsO5Vo == null ? "" : strBsO5Vo;
    }

    public final String ceTXybVl(String[] strArr, String str, String str2, int i10, int i11) {
        int length = strArr.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (Character.isLetter(strArr[i12].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i11 != i12 && str.length() == 0)) {
                str = String.valueOf(strArr[i12].charAt(0));
                i10 = i12;
            }
            int i13 = (length - i12) - 1;
            if (Character.isLetter(strArr[i13].charAt(0)) && (((i10 == -1 && i11 == -1) || i10 != i11) && i10 != i13 && str2.length() == 0)) {
                str2 = String.valueOf(strArr[i13].charAt(0));
                i11 = i13;
            }
            if (str.length() > 0 && str2.length() > 0) {
                return str + str2;
            }
        }
        if (str.length() > 0) {
            return str;
        }
        return str2.length() > 0 ? str2 : "";
    }

    public final void d3penA() {
        dhljW(false);
    }

    public final boolean dUI84(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        return mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).qLLw0g("upi_bank_link_initialization", false, true);
    }

    public final void dhljW(boolean z10) {
        Context applicationContext;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.osx7Pl0E();
        if (rfq3aa8Osx7Pl0E == null || (applicationContext = rfq3aa8Osx7Pl0E.getApplicationContext()) == null) {
            return;
        }
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH).eImdmIyv("upi_plugin_is_same_device", z10, false);
    }

    public final String eImdmIyv(Context context) {
        Context context2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (fIz14cTt(context)) {
            String str = p497q7.Lx1jI.wsnPLH(context) + p497q7.LNd998w.fk0tr(context);
            return str == null ? "" : str;
        }
        String strFk0tr = p497q7.LNd998w.fk0tr(context);
        String str2 = strFk0tr != null ? strFk0tr : "";
        if (TextUtils.isEmpty(str2)) {
            return str2;
        }
        try {
            if (TextUtils.isEmpty(p497q7.Lx1jI.wsnPLH(context))) {
                String str3 = p497q7.Lx1jI.wsnPLH(context) == null ? p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL : "blank";
                context2 = context;
                try {
                    p688wj.O5Z56VT6.zDWsfFRp(p688wj.O5Z56VT6.eszJ2B0a, context2, p688wj.HicDZW.LOCAL, p688wj.GU39Hcg.ImplicitEvent, "UpiPluginCommonUtils", p688wj.N1vNRFSd.SUCCESS, new p688wj.Lx1jI("UpiPluginCommonUtils", "CountryCode:" + str3 + " from CJRAppCommonUtility.getUserCountryCode"), null, 64, null);
                } catch (Exception e10) {
                    e = e10;
                    Reflection.getOrCreateKotlinClass(Gyx10a.class).getSimpleName();
                    e.getMessage();
                }
            } else {
                context2 = context;
            }
        } catch (Exception e11) {
            e = e11;
            context2 = context;
        }
        return UpiUtilsKT.eszJ2B0a.baBvqf(context2) + str2;
    }

    public final String eLbhX59K(Context context, String mainUrl) {
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        String strUTIfLNK0 = uTIfLNK0(context);
        if (!TextUtils.isEmpty(mainUrl) && StringsKt.contains$default((CharSequence) mainUrl, (CharSequence) "?", false, 2, (Object) null)) {
            String strSubstring = strUTIfLNK0.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            strUTIfLNK0 = "&" + strSubstring;
        }
        return mainUrl + strUTIfLNK0;
    }

    public final Spannable eTQUrp(Context context, String message, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        String string = context.getString(p363lp.GU39Hcg.upi_note);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string + " " + message);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor(str)), 0, string.length(), 33);
        return spannableString;
    }

    public final void f4bPf(Activity activity) {
        if (activity != null) {
            Object systemService = activity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (activity.getCurrentFocus() != null) {
                View currentFocus = activity.getCurrentFocus();
                Intrinsics.checkNotNull(currentFocus);
                if (currentFocus.getWindowToken() != null) {
                    View currentFocus2 = activity.getCurrentFocus();
                    Intrinsics.checkNotNull(currentFocus2);
                    inputMethodManager.hideSoftInputFromWindow(currentFocus2.getWindowToken(), 2);
                }
            }
        }
    }

    public final boolean fIz14cTt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p497q7.Lx1jI.rJZoEBN(context);
    }

    public final String fk0tr(long j10) {
        if (j10 > 10000) {
            return "10000+";
        }
        if (j10 <= 0) {
            return "1-10";
        }
        long j11 = 10;
        long j12 = (((j10 - 1) / j11) * j11) + 1;
        return j12 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + (((long) 9) + j12);
    }

    public final String gA0EO(int i10) {
        if (i10 >= 0 && i10 < 3) {
            return "0-2";
        }
        if (2 <= i10 && i10 < 5) {
            return "2-4";
        }
        if (4 <= i10 && i10 < 7) {
            return "4-6";
        }
        if (6 <= i10 && i10 < 9) {
            return "6-8";
        }
        if (8 <= i10 && i10 < 11) {
            return "8-10";
        }
        if (i10 > 180) {
            return "180+";
        }
        int i11 = 10;
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(10, 180, 5);
        if (10 > progressionLastElement) {
            return "10+";
        }
        while (true) {
            int i12 = i11 + 5;
            if (i10 < i12) {
                return i11 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + (i11 + 4);
            }
            if (i11 == progressionLastElement) {
                return "10+";
            }
            i11 = i12;
        }
    }

    public final String gOqrBax(double d10) {
        return new DecimalFormat("##,##,##,##,###.##", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(d10);
    }

    public final String hOK23P5(double d10) {
        String strGOqrBax = gOqrBax(d10);
        if (strGOqrBax == null) {
            strGOqrBax = "";
        }
        if (StringsKt.indexOf$default((CharSequence) strGOqrBax, ".", 0, false, 6, (Object) null) > 0) {
            if (d10 >= 1.0d || d10 <= 0.0d) {
                return yiLiUsMh(d10);
            }
            return "0" + yiLiUsMh(d10);
        }
        if (d10 >= 1.0d || d10 <= 0.0d) {
            return gOqrBax(d10);
        }
        return "0" + gOqrBax(d10);
    }

    public final void ivfTYNl(Map map) {
        String pgMid;
        Intrinsics.checkNotNullParameter(map, "map");
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.zDWsfFRp() != null) {
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp = mY3jR.zDWsfFRp();
            String clientId = jmXmcSiZDWsfFRp != null ? jmXmcSiZDWsfFRp.getClientId() : null;
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp2 = mY3jR.zDWsfFRp();
            if (jmXmcSiZDWsfFRp2 == null || (pgMid = jmXmcSiZDWsfFRp2.getPgMid()) == null) {
                pgMid = "";
            }
            if (clientId != null) {
                map.put("client-id", clientId);
            }
            if (pgMid.length() > 0) {
                map.put("pg-mid", pgMid);
            }
        }
    }

    public final String jAM6dcNA(Context context) {
        Object systemService = context != null ? context.getSystemService(p524r4.HicDZW.KEY_PHONE) : null;
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return p497q7.Lx1jI.q621agW(context, (TelephonyManager) systemService);
    }

    public final List jdF33N() {
        return (List) aXYSYCVY.getValue();
    }

    public final boolean m7KrVcu(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x017c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0177 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x017e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8 A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00c4 A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x00e9 A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:56:0x010b A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0111  */
    /* JADX WARN: Code duplicated, block: B:61:0x011c A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0148 A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014e A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0163  */
    /* JADX WARN: Code duplicated, block: B:74:0x0165  */
    /* JADX WARN: Code duplicated, block: B:77:0x0170  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:85:0x017f A[Catch: Exception -> 0x01dc, TryCatch #0 {Exception -> 0x01dc, blocks: (B:35:0x0091, B:37:0x0099, B:88:0x019a, B:93:0x01a8, B:100:0x01bb, B:103:0x01c1, B:104:0x01c4, B:40:0x00a8, B:42:0x00b3, B:44:0x00b9, B:46:0x00c4, B:49:0x00df, B:51:0x00e9, B:53:0x0102, B:59:0x0112, B:61:0x011c, B:63:0x0126, B:65:0x0130, B:70:0x0158, B:75:0x0166, B:82:0x0179, B:85:0x017f, B:86:0x0182, B:66:0x0148, B:68:0x014e, B:56:0x010b), top: B:125:0x0091 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x00c4, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00e9, please report this as an issue */
    public final String mK94T(String str) {
        List listEmptyList;
        String str2;
        int i10;
        String str3;
        String str4;
        int i11;
        int i12;
        String str5;
        int i13;
        String str6;
        String strCeTXybVl;
        int length;
        int i14;
        boolean z10;
        int i15;
        boolean z11;
        String strValueOf = "";
        if (str == null || str.length() <= 0) {
            return "";
        }
        int length2 = str.length() - 1;
        int i16 = 0;
        boolean z12 = false;
        while (i16 <= length2) {
            boolean z13 = Intrinsics.compare((int) str.charAt(!z12 ? i16 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i16++;
            } else {
                z12 = true;
            }
        }
        String string = str.subSequence(i16, length2 + 1).toString();
        List<String> listSplit = new Regex("\\s+").split(string, 0);
        if (!listSplit.isEmpty()) {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listEmptyList = CollectionsKt.emptyList();
                    break;
                }
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                    break;
                }
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
            break;
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        int length3 = strArr.length;
        if (length3 == 1) {
            try {
                if (strArr[0].length() > 0) {
                    strValueOf = String.valueOf(strArr[0].charAt(0));
                } else if (length3 >= 2) {
                    str2 = strArr[0];
                    i10 = length3 - 1;
                    str3 = strArr[i10];
                    if (str2.length() > 0 && str3.length() > 0) {
                        if (Character.isLetter(str2.charAt(0))) {
                            str4 = "" + str2.charAt(0);
                            i12 = 0;
                            i11 = -1;
                        } else {
                            str4 = "";
                            i11 = -1;
                            i12 = -1;
                        }
                        str5 = str4;
                        if (Character.isLetter(str3.charAt(0))) {
                            strValueOf = str4 + str3.charAt(0);
                            str6 = strValueOf;
                            i13 = i10;
                        } else {
                            i13 = i11;
                            str6 = "";
                            strValueOf = str4;
                        }
                        if (str5.length() != 0) {
                            if (str6.length() == 0) {
                            }
                        }
                        strCeTXybVl = ceTXybVl(strArr, str5, str6, i12, i13);
                        if (strCeTXybVl.length() == 0) {
                            strValueOf = strCeTXybVl;
                        } else if (!Character.isDigit(str2.charAt(0)) && Character.isDigit(str3.charAt(0))) {
                            char cCharAt = str2.charAt(0);
                            char cCharAt2 = str3.charAt(0);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(cCharAt);
                            sb2.append(cCharAt2);
                            strValueOf = sb2.toString();
                        } else if (strValueOf.length() == 0) {
                            strValueOf = String.valueOf(str2.charAt(0));
                        }
                        length = strValueOf.length() - 1;
                        i14 = 0;
                        z10 = false;
                        while (i14 <= length) {
                            if (z10) {
                                i15 = length;
                            } else {
                                i15 = i14;
                            }
                            if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z10) {
                                if (!z11) {
                                    break;
                                }
                                length--;
                            } else if (z11) {
                                i14++;
                            } else {
                                z10 = true;
                            }
                        }
                        String string2 = strValueOf.subSequence(i14, length + 1).toString();
                        Locale locale = Locale.getDefault();
                        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                        String upperCase = string2.toUpperCase(locale);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        return upperCase;
                    }
                }
            } catch (Exception unused) {
                String strValueOf2 = String.valueOf(string.charAt(0));
                int length4 = strValueOf2.length() - 1;
                int i17 = 0;
                boolean z14 = false;
                while (i17 <= length4) {
                    boolean z15 = Intrinsics.compare((int) strValueOf2.charAt(!z14 ? i17 : length4), 32) <= 0;
                    if (z14) {
                        if (!z15) {
                            break;
                        }
                        length4--;
                    } else if (z15) {
                        i17++;
                    } else {
                        z14 = true;
                    }
                }
                String string3 = strValueOf2.subSequence(i17, length4 + 1).toString();
                Locale locale2 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                String upperCase2 = string3.toUpperCase(locale2);
                Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                return upperCase2;
            }
        } else if (length3 >= 2) {
            str2 = strArr[0];
            i10 = length3 - 1;
            str3 = strArr[i10];
            if (str2.length() > 0) {
                if (Character.isLetter(str2.charAt(0))) {
                    str4 = "" + str2.charAt(0);
                    i12 = 0;
                    i11 = -1;
                } else {
                    str4 = "";
                    i11 = -1;
                    i12 = -1;
                }
                str5 = str4;
                if (Character.isLetter(str3.charAt(0))) {
                    strValueOf = str4 + str3.charAt(0);
                    str6 = strValueOf;
                    i13 = i10;
                } else {
                    i13 = i11;
                    str6 = "";
                    strValueOf = str4;
                }
                if (str5.length() != 0) {
                    if (str6.length() == 0) {
                    }
                }
                strCeTXybVl = ceTXybVl(strArr, str5, str6, i12, i13);
                if (strCeTXybVl.length() == 0) {
                    strValueOf = strCeTXybVl;
                } else if (!Character.isDigit(str2.charAt(0))) {
                    if (strValueOf.length() == 0) {
                        strValueOf = String.valueOf(str2.charAt(0));
                    }
                } else if (strValueOf.length() == 0) {
                    strValueOf = String.valueOf(str2.charAt(0));
                }
                length = strValueOf.length() - 1;
                i14 = 0;
                z10 = false;
                while (i14 <= length) {
                    if (z10) {
                        i15 = i14;
                    } else {
                        i15 = length;
                    }
                    if (Intrinsics.compare((int) strValueOf.charAt(i15), 32) <= 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10) {
                        if (z11) {
                            z10 = true;
                        } else {
                            i14++;
                        }
                    } else {
                        if (!z11) {
                            break;
                            break;
                        }
                        length--;
                    }
                }
                String string4 = strValueOf.subSequence(i14, length + 1).toString();
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String upperCase3 = string4.toUpperCase(locale3);
                Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
                return upperCase3;
            }
        }
        int length5 = strValueOf.length() - 1;
        int i18 = 0;
        boolean z16 = false;
        while (i18 <= length5) {
            boolean z17 = Intrinsics.compare((int) strValueOf.charAt(!z16 ? i18 : length5), 32) <= 0;
            if (z16) {
                if (!z17) {
                    break;
                }
                length5--;
            } else if (z17) {
                i18++;
            } else {
                z16 = true;
            }
        }
        String string5 = strValueOf.subSequence(i18, length5 + 1).toString();
        Locale locale4 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
        String upperCase4 = string5.toUpperCase(locale4);
        Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
        return upperCase4;
    }

    public final String mTWLV() {
        try {
            net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
            if (mY3jR.zDWsfFRp() == null) {
                return "paytm";
            }
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp = mY3jR.zDWsfFRp();
            if (jmXmcSiZDWsfFRp != null) {
                return jmXmcSiZDWsfFRp.getClientId();
            }
            return null;
        } catch (IllegalStateException unused) {
            return "paytm";
        }
    }

    public final void myMyVU(Context context, View view) {
        if (context != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (view == null || view.getWindowToken() == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    public final String n84TFkA9() {
        return String.valueOf(System.currentTimeMillis());
    }

    public final String nyeBEo(Map request) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(request, "request");
        String str = "";
        for (Map.Entry entry : request.entrySet()) {
            if (entry.getValue() != null) {
                str = ((Object) str) + entry.getKey() + p497q7.SFMiYa.EQUAL_TO + URLEncoder.encode((String) entry.getValue(), Constants.PROTOCOL_CHARSET) + "&";
            }
        }
        return str;
    }

    public final void oFBLnx7(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, context, null, 2, null);
        int iJNLC3lHE = n1vNRFSdELbhX59K.jNLC3lHE();
        long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        long jKOOHmYh = n1vNRFSdELbhX59K.kOOHmYh() == 0 ? seconds : n1vNRFSdELbhX59K.kOOHmYh();
        long days = TimeUnit.SECONDS.toDays(seconds - jKOOHmYh);
        if (days < 0 || days >= UpiGTMLoader.pv6OM().wZvYQ()) {
            n1vNRFSdELbhX59K.pIeOLUO0(0, seconds);
        } else if (iJNLC3lHE < UpiGTMLoader.pv6OM().m7KrVcu()) {
            n1vNRFSdELbhX59K.pIeOLUO0(iJNLC3lHE + 1, jKOOHmYh);
        }
    }

    public final void oqgjooY(Context context, Boolean bool) {
        Intrinsics.checkNotNullParameter(context, "context");
        QLaNltKD.MY3jR mY3jR = QLaNltKD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C6.AAnYcst aAnYcstELbhX59K = mY3jR.eLbhX59K(applicationContext, mY3jR.eszJ2B0a(), p497q7.U080F.LAUNCH);
        Intrinsics.checkNotNull(bool);
        aAnYcstELbhX59K.eImdmIyv("enable_profile_avail_retry", bool.booleanValue(), true);
    }

    public final void osx7Pl0E(Map map) {
        String pgMid;
        Intrinsics.checkNotNullParameter(map, "map");
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.zDWsfFRp() != null) {
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp = mY3jR.zDWsfFRp();
            String clientId = jmXmcSiZDWsfFRp != null ? jmXmcSiZDWsfFRp.getClientId() : null;
            net.one97.paytm.pluginupi.common.model.JmXmcSi jmXmcSiZDWsfFRp2 = mY3jR.zDWsfFRp();
            if (jmXmcSiZDWsfFRp2 == null || (pgMid = jmXmcSiZDWsfFRp2.getPgMid()) == null) {
                pgMid = "";
            }
            if (clientId != null) {
                map.put("client-id", clientId);
            }
            if (pgMid.length() > 0) {
                map.put("pg-mid", pgMid);
            }
        }
    }

    public final ArrayList oyaOvpOs() {
        return (ArrayList) eLbhX59K.getValue();
    }

    public final void pXVfQS(int i10, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        if (window != null) {
            window.setSoftInputMode(16);
            View decorView = window.getDecorView();
            Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
            window.addFlags(Integer.MIN_VALUE);
            decorView.setSystemUiVisibility(8192);
            window.setStatusBarColor(i10);
        }
    }

    public final String q1ORKN(Context context) {
        return "net.one97.paytm";
    }

    public final String rJCQt16(Context context) {
        String strUeK9oLv = p497q7.Lx1jI.ueK9oLv(context);
        if (!TextUtils.isEmpty(strUeK9oLv)) {
            return strUeK9oLv;
        }
        String strAx4dV = p497q7.Lx1jI.ax4dV(context);
        if (!TextUtils.isEmpty(strAx4dV)) {
            return strAx4dV;
        }
        String strPwNLHN6 = p497q7.Lx1jI.pwNLHN6(context);
        return !TextUtils.isEmpty(strPwNLHN6) ? strPwNLHN6 : "PaytmUser";
    }

    public final int rjljd6i(float f10, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) (f10 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final String rrOpSI(String number) {
        Intrinsics.checkNotNullParameter(number, "number");
        if (TextUtils.isEmpty(number) || number.length() <= 4) {
            return number;
        }
        StringBuilder sb2 = new StringBuilder();
        int length = number.length() - 4;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append("X");
        }
        String strSubstring = number.substring(number.length() - 4);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final List sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        ECK8f eCK8f = ECK8f.eszJ2B0a;
        if (eCK8f.zDWsfFRp(context, "ACTIVE_SCREEN_RECORDING")) {
            arrayList.add(M5.MY3jR.ACTIVE_SCREEN_RECORDING);
        }
        if (eCK8f.zDWsfFRp(context, "ACTIVE_CALL")) {
            arrayList.add(M5.MY3jR.ACTIVE_CALL);
        }
        if (eCK8f.zDWsfFRp(context, "DEVELOPER_OPTIONS")) {
            arrayList.add(M5.MY3jR.DEVELOPER_OPTIONS);
        }
        if (eCK8f.zDWsfFRp(context, "USB_DEBUGGING")) {
            arrayList.add(M5.MY3jR.USB_DEBUGGING);
        }
        if (eCK8f.zDWsfFRp(context, "MALICIOUS_CERTIFICATE")) {
            arrayList.add(M5.MY3jR.MALICIOUS_CERTIFICATE);
        }
        if (eCK8f.zDWsfFRp(context, "NETWORK_VPN")) {
            arrayList.add(M5.MY3jR.NETWORK_VPN);
        }
        if (eCK8f.zDWsfFRp(context, "NETWORK_PROXY")) {
            arrayList.add(M5.MY3jR.NETWORK_PROXY);
        }
        if (eCK8f.zDWsfFRp(context, "NETWORK_UNSECURE_WIFI")) {
            arrayList.add(M5.MY3jR.NETWORK_SECURE_WIFI);
        }
        if (eCK8f.zDWsfFRp(context, "ACCESSIBILITY_APP")) {
            arrayList.add(M5.MY3jR.ACCESSIBILITY_APP);
        }
        return arrayList;
    }

    public final boolean sgXstV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.pluginupi.common.repository.N1vNRFSd n1vNRFSdELbhX59K = net.one97.paytm.pluginupi.common.repository.N1vNRFSd.MY3jR.eLbhX59K(net.one97.paytm.pluginupi.common.repository.N1vNRFSd.q1ORKN, context, null, 2, null);
        boolean zKbvYIwF = UpiGTMLoader.pv6OM().kbvYIwF();
        int iWZvYQ = UpiGTMLoader.pv6OM().wZvYQ();
        int iM7KrVcu = UpiGTMLoader.pv6OM().m7KrVcu();
        if (!zKbvYIwF || iWZvYQ <= 0 || iM7KrVcu <= 0) {
            return false;
        }
        int iJNLC3lHE = n1vNRFSdELbhX59K.jNLC3lHE();
        long jKOOHmYh = n1vNRFSdELbhX59K.kOOHmYh();
        long days = TimeUnit.SECONDS.toDays(TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis()) - jKOOHmYh);
        if (iJNLC3lHE == 0 && jKOOHmYh == 0) {
            return true;
        }
        if (days >= 0 && days < iWZvYQ) {
            return iJNLC3lHE < iM7KrVcu;
        }
        oFBLnx7(context);
        return true;
    }

    public final String uTIfLNK0(Context context) {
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
                sb2.append("&latitude=" + strMK94T + "&longitude=" + strGA0EO);
            } else {
                sb2.append("latitude=" + strMK94T + "&longitude=" + strGA0EO);
            }
        }
        String strN84TFkA9 = n84TFkA9();
        if (!TextUtils.isEmpty(strN84TFkA9)) {
            if (sb2.length() > 1) {
                sb2.append("&timestamp=" + strN84TFkA9);
            } else {
                sb2.append("timestamp=" + strN84TFkA9);
            }
        }
        String strJAM6dcNA = jAM6dcNA(context);
        if (!TextUtils.isEmpty(strJAM6dcNA)) {
            if (sb2.length() > 1) {
                sb2.append("&deviceId=" + strJAM6dcNA);
            } else {
                sb2.append("deviceId=" + strJAM6dcNA);
            }
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void wZvYQ(ImageView imageView, String ifscCode, Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(ifscCode, "ifscCode");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(ifscCode) && StringsKt.contains$default((CharSequence) ifscCode, (CharSequence) "ICIC", false, 2, (Object) null)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, p363lp.LNd998w.icici_bank_logo));
            return;
        }
        if (!TextUtils.isEmpty(ifscCode) && StringsKt.equals(ifscCode, "UPI", true)) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, p363lp.LNd998w.ic_bhim));
            return;
        }
        if (URLUtil.isValidUrl(ifscCode)) {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR.eszJ2B0a(context2).bJd1xA(str, str2), ifscCode, null, 2, null);
            int i10 = p363lp.LNd998w.ic_mt_default_bank;
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i.aB0u11(Integer.valueOf(i10)).zPJpxWz(Integer.valueOf(i10)), imageView, null, 2, null);
            return;
        }
        if (TextUtils.isEmpty(ifscCode)) {
            return;
        }
        com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR2 = com.paytm.utility.imagelib.VVpVRy.dhljW;
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jRU4hrVG5i2 = com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(mY3jR2.eszJ2B0a(context3).bJd1xA(str, str2), uYRSwDm(context.getApplicationContext(), ifscCode), null, 2, null);
        int i11 = p363lp.LNd998w.ic_mt_default_bank;
        com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.supclA(c1237MY3jRU4hrVG5i2.aB0u11(Integer.valueOf(i11)).zPJpxWz(Integer.valueOf(i11)), imageView, null, 2, null);
    }

    public final Dialog wtGiK9b(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            Dialog dialog = new Dialog(activity);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(p363lp.XbU7b.layout_upi_plugin_lite_progress_bar);
            Window window = dialog.getWindow();
            if (window == null) {
                return dialog;
            }
            window.setBackgroundDrawableResource(R.color.transparent);
            return dialog;
        } catch (Exception e10) {
            ZKBAd.zDWsfFRp(e10);
            return null;
        }
    }

    public final String yiLiUsMh(double d10) {
        return new DecimalFormat("##,##,##,##,###.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(d10);
    }

    public final String z3luKc() {
        int i10 = 1;
        if (UpiGTMLoader.pv6OM().osx7Pl0E()) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            String strReplace$default = StringsKt.replace$default(string, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
            int length = strReplace$default.length();
            if (length < 29) {
                int i11 = 29 - length;
                if (1 <= i11) {
                    while (true) {
                        strReplace$default = strReplace$default + (i10 + 97);
                        if (i10 == i11) {
                            break;
                        }
                        i10++;
                    }
                }
            } else {
                strReplace$default = strReplace$default.substring(0, 29);
                Intrinsics.checkNotNullExpressionValue(strReplace$default, "substring(...)");
            }
            return "PTMLIT" + strReplace$default;
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        String strReplace$default2 = StringsKt.replace$default(string2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null);
        int length2 = strReplace$default2.length();
        if (length2 < 32) {
            int i12 = 32 - length2;
            if (1 <= i12) {
                while (true) {
                    strReplace$default2 = strReplace$default2 + (i10 + 97);
                    if (i10 == i12) {
                        break;
                    }
                    i10++;
                }
            }
        } else {
            strReplace$default2 = strReplace$default2.substring(0, 32);
            Intrinsics.checkNotNullExpressionValue(strReplace$default2, "substring(...)");
        }
        return "PTM" + strReplace$default2;
    }

    public final int zPJpxWz(Date from, Date to2) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to2, "to");
        if (to2.before(from)) {
            return -1;
        }
        return ((int) TimeUnit.DAYS.convert(to2.getTime() - from.getTime(), TimeUnit.MILLISECONDS)) + 1;
    }

    public final void zlPyDfl(Activity activity) {
        if (activity == null || activity.isFinishing()) {
            return;
        }
        Lc.N1vNRFSd.dUI84(activity, "No Internet Connection", "We can not detect any internet connectivity. Please check your internet connection and try again.");
    }
}
