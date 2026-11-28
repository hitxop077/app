package com.paytmbank.walletnew;

import android.content.Context;
import android.text.TextUtils;
import android.util.Patterns;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class NUIvmoc {
    public static String aXYSYCVY(Double d10) {
        if (rjljd6i(d10).indexOf(".") > 0) {
            if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
                return ivfTYNl(d10);
            }
            return "0" + ivfTYNl(d10);
        }
        if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
            return rjljd6i(d10);
        }
        return "0" + rjljd6i(d10);
    }

    public static String dUI84(Double d10) {
        return new DecimalFormat("##,##,##,##,##0.00").format(d10);
    }

    public static String eLbhX59K(String str) {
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

    public static int eszJ2B0a(float f10, Context context) {
        return (int) (f10 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public static String ivfTYNl(Double d10) {
        return new DecimalFormat("##,##,##,##,###.00").format(d10);
    }

    public static String oZ7qYn(String str) {
        try {
            return aXYSYCVY(Double.valueOf(Double.parseDouble(str)));
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }

    public static String osx7Pl0E(String str) {
        String strReplaceAll = str.replaceAll("[₹, ]", "").trim().replaceAll("^\\s+", "");
        try {
            if (!TextUtils.isEmpty(strReplaceAll)) {
                return strReplaceAll.contains(".") ? dUI84(Double.valueOf(Double.parseDouble(strReplaceAll))) : rjljd6i(Double.valueOf(Double.parseDouble(strReplaceAll)));
            }
        } catch (NumberFormatException unused) {
        }
        return "";
    }

    public static String rjljd6i(Double d10) {
        return new DecimalFormat("##,##,##,##,###.##").format(d10);
    }

    public static final boolean zDWsfFRp(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        return Patterns.EMAIL_ADDRESS.matcher(charSequence).matches();
    }
}
