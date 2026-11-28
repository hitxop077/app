package p454op;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class N1vNRFSd {
    public static String aXYSYCVY(Activity activity, String str) {
        int i10;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strReplaceAll = str.trim().replaceAll("[^\\d+]", "");
        if (strReplaceAll.startsWith(activity.getString(R.string.mobile_number_prefix_91))) {
            i10 = 3;
        } else if (strReplaceAll.startsWith(activity.getString(R.string.mobile_number_prefix_91_without_plus))) {
            i10 = 2;
        } else {
            i10 = strReplaceAll.startsWith(activity.getString(R.string.mobile_number_prefix_0)) ? 1 : 0;
        }
        return strReplaceAll.substring(i10).trim().replaceAll(" ", "");
    }

    public static boolean eLbhX59K(String str) {
        return !TextUtils.isEmpty(str) && str.trim().length() >= 6 && str.trim().length() <= 18 && str.trim().replaceAll("[ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789]", "").length() == 0;
    }

    public static String eszJ2B0a(Context context, String str) {
        int i10;
        if (str == null) {
            return "";
        }
        String strOsx7Pl0E = osx7Pl0E(str);
        if (strOsx7Pl0E == null || strOsx7Pl0E.length() <= 10) {
            return strOsx7Pl0E;
        }
        if (strOsx7Pl0E.startsWith(context.getString(R.string.mobile_number_prefix_91))) {
            i10 = 3;
        } else if (strOsx7Pl0E.startsWith(context.getString(R.string.mobile_number_prefix_91_without_plus))) {
            i10 = 2;
        } else {
            i10 = strOsx7Pl0E.startsWith(context.getString(R.string.mobile_number_prefix_0)) ? 1 : 0;
        }
        return strOsx7Pl0E.substring(i10).trim().replaceAll(" ", "");
    }

    public static String ivfTYNl(String str) {
        if (TextUtils.isEmpty(str) || str.length() <= 4) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 2; i10++) {
            sb2.append("X");
        }
        String strSubstring = str.substring(str.length() - 4);
        sb2.append(" ");
        sb2.append(strSubstring);
        return sb2.toString();
    }

    public static String osx7Pl0E(String str) {
        return !TextUtils.isEmpty(str) ? str.trim().replaceAll("[^\\d+]", "").replaceAll(" ", "") : str;
    }

    public static String zDWsfFRp(String str) {
        return !TextUtils.isEmpty(str) ? ivfTYNl(str) : str;
    }
}
