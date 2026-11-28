package h2jhy0;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static boolean aXYSYCVY(Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i10)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean dUI84(Context context, String str, String str2) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return zDWsfFRp(context, str, GU39Hcg.crypto_fingerprint_fallback_vendors) || eLbhX59K(context, str2, GU39Hcg.crypto_fingerprint_fallback_prefixes);
    }

    public static boolean eLbhX59K(Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i10)) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean eszJ2B0a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return aXYSYCVY(context, str, GU39Hcg.assume_strong_biometrics_models);
    }

    public static boolean ivfTYNl(Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return aXYSYCVY(context, str, GU39Hcg.delay_showing_prompt_models);
    }

    public static boolean osx7Pl0E(Context context, String str) {
        if (Build.VERSION.SDK_INT != 28) {
            return false;
        }
        return eLbhX59K(context, str, GU39Hcg.hide_fingerprint_instantly_prefixes);
    }

    public static boolean zDWsfFRp(Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i10)) {
            if (str.equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }
}
