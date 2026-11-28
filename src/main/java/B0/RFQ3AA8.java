package B0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final f5zilcb.W7Cnq5 eszJ2B0a = new f5zilcb.W7Cnq5("CommonUtils", "");

    public static String aXYSYCVY(Locale locale) {
        if (an89d.U080F.dUI84()) {
            return locale.toLanguageTag();
        }
        StringBuilder sb2 = new StringBuilder(locale.getLanguage());
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            sb2.append(locale.getCountry());
        }
        if (!TextUtils.isEmpty(locale.getVariant())) {
            sb2.append(Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
            sb2.append(locale.getVariant());
        }
        return sb2.toString();
    }

    public static String eszJ2B0a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e10) {
            eszJ2B0a.eLbhX59K("CommonUtils", "Exception thrown when trying to get app version ".concat(e10.toString()));
            return "";
        }
    }
}
