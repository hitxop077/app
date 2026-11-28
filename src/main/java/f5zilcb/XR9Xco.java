package f5zilcb;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XR9Xco {
    public static Locale aXYSYCVY;
    public static final androidx.collection.ZQB7k eszJ2B0a = new androidx.collection.ZQB7k();

    public static String aXYSYCVY(Context context, int i10) {
        Resources resources = context.getResources();
        if (i10 == 1) {
            return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_install_button);
        }
        if (i10 != 2) {
            return i10 != 3 ? resources.getString(R.string.ok) : resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_enable_button);
        }
        return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_update_button);
    }

    public static String dUI84(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strOZ7qYn = oZ7qYn(context, str);
        if (strOZ7qYn == null) {
            strOZ7qYn = resources.getString(uchv3v.VVpVRy.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, strOZ7qYn, str2);
    }

    public static String eLbhX59K(Context context, int i10) {
        Resources resources = context.getResources();
        String strEszJ2B0a = eszJ2B0a(context);
        if (i10 == 1) {
            return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_install_text, strEszJ2B0a);
        }
        if (i10 == 2) {
            return an89d.JQAVH.zDWsfFRp(context) ? resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_wear_update_text) : resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_update_text, strEszJ2B0a);
        }
        if (i10 == 3) {
            return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_enable_text, strEszJ2B0a);
        }
        if (i10 == 5) {
            return dUI84(context, "common_google_play_services_invalid_account_text", strEszJ2B0a);
        }
        if (i10 == 7) {
            return dUI84(context, "common_google_play_services_network_error_text", strEszJ2B0a);
        }
        if (i10 == 9) {
            return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_unsupported_text, strEszJ2B0a);
        }
        if (i10 == 20) {
            return dUI84(context, "common_google_play_services_restricted_profile_text", strEszJ2B0a);
        }
        switch (i10) {
            case 16:
                return dUI84(context, "common_google_play_services_api_unavailable_text", strEszJ2B0a);
            case 17:
                return dUI84(context, "common_google_play_services_sign_in_failed_text", strEszJ2B0a);
            case 18:
                return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_updating_text, strEszJ2B0a);
            default:
                return resources.getString(uchv3v.VVpVRy.common_google_play_services_unknown_issue, strEszJ2B0a);
        }
    }

    public static String eszJ2B0a(Context context) {
        String packageName = context.getPackageName();
        try {
            return d3ujkzn.LNd998w.eszJ2B0a(context).zDWsfFRp(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String ivfTYNl(Context context, int i10) {
        String strOZ7qYn = i10 == 6 ? oZ7qYn(context, "common_google_play_services_resolution_required_title") : osx7Pl0E(context, i10);
        return strOZ7qYn == null ? context.getResources().getString(tsx2poc.RFQ3AA8.common_google_play_services_notification_ticker) : strOZ7qYn;
    }

    public static String oZ7qYn(Context context, String str) {
        androidx.collection.ZQB7k zQB7k = eszJ2B0a;
        synchronized (zQB7k) {
            try {
                Locale localeELbhX59K = p4g65ppv.XbU7b.eszJ2B0a(context.getResources().getConfiguration()).eLbhX59K(0);
                if (!localeELbhX59K.equals(aXYSYCVY)) {
                    zQB7k.clear();
                    aXYSYCVY = localeELbhX59K;
                }
                String str2 = (String) zQB7k.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesOsx7Pl0E = uchv3v.HicDZW.osx7Pl0E(context);
                if (resourcesOsx7Pl0E == null) {
                    return null;
                }
                int identifier = resourcesOsx7Pl0E.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    return null;
                }
                String string = resourcesOsx7Pl0E.getString(identifier);
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                zQB7k.put(str, string);
                return string;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String osx7Pl0E(Context context, int i10) {
        Resources resources = context.getResources();
        switch (i10) {
            case 1:
                return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_install_title);
            case 2:
                return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_update_title);
            case 3:
                return resources.getString(tsx2poc.RFQ3AA8.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                return oZ7qYn(context, "common_google_play_services_invalid_account_title");
            case 7:
                return oZ7qYn(context, "common_google_play_services_network_error_title");
            case 8:
            case 9:
            case 10:
            case 11:
            case 16:
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                return null;
            case 17:
                return oZ7qYn(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                return oZ7qYn(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String zDWsfFRp(Context context, int i10) {
        return (i10 == 6 || i10 == 19) ? dUI84(context, "common_google_play_services_resolution_required_text", eszJ2B0a(context)) : eLbhX59K(context, i10);
    }
}
