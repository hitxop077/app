package com.paytmbank.walletnew;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class CLofV {
    public static String aXYSYCVY = "##,##,##,##,###";
    public static String eLbhX59K = "##,##,##,##,###.";
    public static int eszJ2B0a = 2;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ Activity njNibPNp;

        public AAnYcst(Activity activity) {
            this.njNibPNp = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            CLofV.qLLw0g(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ Activity njNibPNp;
        public final /* synthetic */ EditText vo5p9AUA;

        public MY3jR(Activity activity, EditText editText) {
            this.njNibPNp = activity;
            this.vo5p9AUA = editText;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                InputMethodManager inputMethodManager = (InputMethodManager) this.njNibPNp.getSystemService("input_method");
                if (inputMethodManager == null || inputMethodManager.isActive()) {
                    return;
                }
                inputMethodManager.showSoftInput(this.vo5p9AUA, 1);
            } catch (Exception unused) {
            }
        }
    }

    public static double aXYSYCVY(double d10, double d11, double d12) {
        try {
            double dELbhX59K = (eLbhX59K(d12, 0) * d10) / 100.0d;
            double dELbhX59K2 = eLbhX59K(dELbhX59K, 2);
            p497q7.Lx1jI.cSLNcU("RoundMode", "Entered Amount : " + d10 + " ,Commission :" + dELbhX59K + " ,After round : " + dELbhX59K2);
            return dELbhX59K2;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static void bsO5Vo(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.cancelAnimation();
            lottieAnimationView.setVisibility(8);
        }
    }

    public static String c1pvtY(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return nyeBEo(str, str2);
    }

    public static String dUI84(String str) {
        return TextUtils.isEmpty(str) ? "0" : HczC1qz.aXYSYCVY(str);
    }

    public static boolean eImdmIyv(String str) {
        try {
            double d10 = Double.parseDouble(str);
            return Math.floor(d10) != d10;
        } catch (Exception unused) {
            return true;
        }
    }

    public static double eLbhX59K(double d10, int i10) {
        return i10 < 0 ? d10 : new BigDecimal(d10).setScale(i10, RoundingMode.HALF_UP).doubleValue();
    }

    public static boolean eTQUrp(String str) {
        return TextUtils.isEmpty(str) || p497q7.SFMiYa.ORDER_SUMMARY_STATUS_NULL.equalsIgnoreCase(str);
    }

    public static double eszJ2B0a(double d10, double d11) {
        double d12 = d11 + d10;
        try {
            double dELbhX59K = eLbhX59K(d12, 2);
            p497q7.Lx1jI.cSLNcU("RoundMode", "Entered Amount : " + d10 + " ,Total amt :" + d12 + " ,After round : " + dELbhX59K);
            return dELbhX59K;
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static String ivfTYNl(double d10) {
        try {
            return osx7Pl0E(Double.valueOf(d10));
        } catch (Exception unused) {
            return "0";
        }
    }

    public static boolean jAM6dcNA(Context context) {
        return p497q7.Lx1jI.eGN7m5(context);
    }

    public static String jdF33N(String str) {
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

    public static String mK94T(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                double d10 = Double.parseDouble(str);
                double d11 = Double.parseDouble(str2);
                if (d10 >= 0.0d) {
                    double d12 = d11 - d10;
                    if (d12 >= 0.0d) {
                        return Double.toString(Math.ceil(d12));
                    }
                }
            }
        } catch (Exception unused) {
            String str3 = p497q7.Lx1jI.eszJ2B0a;
        }
        return str2;
    }

    public static void mTWLV(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(0);
            lottieAnimationView.setAnimation("payments_loader.json");
            lottieAnimationView.loop(true);
            lottieAnimationView.playAnimation();
        }
    }

    public static String n84TFkA9(String str, String str2) {
        return new DecimalFormat(str2 + aXYSYCVY, DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public static String nyeBEo(String str, String str2) {
        String strReplaceAll = str.replaceAll("[" + str2 + ", ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return (strReplaceAll.contains(".") && eImdmIyv(strReplaceAll)) ? rjljd6i(strReplaceAll, str2) : n84TFkA9(strReplaceAll, str2);
            }
        } catch (NumberFormatException unused) {
        }
        return "";
    }

    public static String oZ7qYn(String str, int i10, int i11) {
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 0;
        for (int i13 = 0; i13 < i10; i13++) {
            sb2.append("X");
            i12++;
            if (i11 != 0 && i12 == i11) {
                sb2.append(" ");
                i12 = 0;
            }
        }
        sb2.append(str.substring(str.length() - 4));
        return sb2.toString();
    }

    public static String osx7Pl0E(Double d10) {
        if (sMxPLer(d10).indexOf(".") > 0) {
            if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
                return rtsRj(d10);
            }
            return "0" + rtsRj(d10);
        }
        if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
            return sMxPLer(d10);
        }
        return "0" + sMxPLer(d10);
    }

    public static String oyaOvpOs(String str) {
        int length = (str.length() - 1) - str.indexOf(".");
        String str2 = "";
        if (length == 0) {
            return "00";
        }
        for (int i10 = 0; i10 < length && i10 < eszJ2B0a; i10++) {
            str2 = str2 + "0";
        }
        return str2;
    }

    public static void q1ORKN(Activity activity, Handler handler) {
        if (activity != null) {
            if (handler != null) {
                handler.postDelayed(new AAnYcst(activity), DbVfpSJ.gA0EO);
            } else {
                qLLw0g(activity);
            }
        }
    }

    public static void qLLw0g(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null || activity.getCurrentFocus() == null || activity.getCurrentFocus().getWindowToken() == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 2);
    }

    public static String rjljd6i(String str, String str2) {
        if (str.equals(".")) {
            return str2 + ".";
        }
        return new DecimalFormat(str2 + eLbhX59K + oyaOvpOs(str), DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(new BigDecimal(str));
    }

    public static String rtsRj(Double d10) {
        return new DecimalFormat("##,##,##,##,###.00").format(d10);
    }

    public static String sMxPLer(Double d10) {
        return new DecimalFormat("##,##,##,##,###.##").format(d10);
    }

    public static void uTIfLNK0(Activity activity, String str, String str2) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                if (str == null) {
                    str = "";
                }
                if (str2 == null) {
                    str2 = "";
                }
                final HjFhl hjFhl = new HjFhl(activity);
                hjFhl.setTitle(str);
                hjFhl.setMessage(str2);
                hjFhl.setCancelable(true);
                hjFhl.setButton(-1, "OK", new View.OnClickListener() { // from class: com.paytmbank.walletnew.YMbwWy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        hjFhl.dismiss();
                    }
                });
                if (activity.isFinishing()) {
                    return;
                }
                hjFhl.show();
            } catch (Exception unused) {
                String str3 = p497q7.Lx1jI.eszJ2B0a;
            }
        }
    }

    public static void uYRSwDm(Context context, ImageView imageView, String str) {
        if (!TextUtils.isEmpty(str) && str.contains("ICIC")) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.p2b_icici_bank_logo));
            return;
        }
        if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("UPI")) {
            imageView.setImageDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(context, VxC6IxVA.p2b_ic_bhim));
        } else {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Wgo6ZTRg wgo6ZTRg = Wgo6ZTRg.eszJ2B0a;
            String bankIconUrl = P2bListenerProvider.getP2bInteractionListener().getBankIconUrl(context.getApplicationContext(), str);
            int i10 = VxC6IxVA.p2b_ic_default_bank;
            wgo6ZTRg.ivfTYNl(context, bankIconUrl, Integer.valueOf(i10), Integer.valueOf(i10), imageView);
        }
    }

    public static boolean wtGiK9b(String str) {
        return !TextUtils.isEmpty(str) && str.trim().length() >= 6 && str.trim().length() <= 18;
    }

    public static void yxejkub(EditText editText, Activity activity) {
        editText.postDelayed(new MY3jR(activity, editText), 200L);
    }

    public static int zDWsfFRp(float f10, Context context) {
        return (int) (f10 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static String zPJpxWz(String str, String str2, String str3, int i10, int i11) {
        String strOZ7qYn = !TextUtils.isEmpty(str3) ? oZ7qYn(str3, i10, i11) : "";
        if (eTQUrp(str2)) {
            return strOZ7qYn;
        }
        return str2 + " " + str + strOZ7qYn;
    }
}
