package p497q7;

import C6.AAnYcst;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.Locale;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class BgOcqi {
    public static int aXYSYCVY() {
        String language = Locale.getDefault().getLanguage();
        if (language.equalsIgnoreCase("en")) {
            return 1;
        }
        if (language.equalsIgnoreCase("hi")) {
            return 2;
        }
        if (language.equalsIgnoreCase("ta")) {
            return 8;
        }
        if (language.equalsIgnoreCase("te")) {
            return 9;
        }
        if (language.equalsIgnoreCase("kn")) {
            return 7;
        }
        if (language.equalsIgnoreCase("pa")) {
            return 11;
        }
        if (language.equalsIgnoreCase("mr")) {
            return 5;
        }
        if (language.equalsIgnoreCase("gu")) {
            return 10;
        }
        if (language.equalsIgnoreCase("bn")) {
            return 3;
        }
        if (language.equalsIgnoreCase("ml")) {
            return 6;
        }
        if (language.equalsIgnoreCase("or")) {
            return 4;
        }
        return language.equalsIgnoreCase("hi_Latn") ? 12 : 1;
    }

    public static String dUI84(Context context) {
        String language = LNd998w.jAM6dcNA(context).getLanguage();
        if (SFMiYa.LANGUAGE_MAP_ID.get(language) != null) {
            String strELbhX59K = eLbhX59K(context);
            if (!language.equalsIgnoreCase("en") && strELbhX59K.equalsIgnoreCase("en")) {
                return language;
            }
        }
        return null;
    }

    public static String eLbhX59K(Context context) {
        return ivfTYNl(context, eszJ2B0a());
    }

    public static String eszJ2B0a() {
        String language = Locale.getDefault().getLanguage();
        return (language.equalsIgnoreCase("en") || language.equalsIgnoreCase("hi") || language.equalsIgnoreCase("ta") || language.equalsIgnoreCase("te") || language.equalsIgnoreCase("kn") || language.equalsIgnoreCase("pa") || language.equalsIgnoreCase("mr") || language.equalsIgnoreCase("gu") || language.equalsIgnoreCase("bn") || language.equalsIgnoreCase("ml") || language.equalsIgnoreCase("or") || language.equalsIgnoreCase("hi_Latn")) ? language : "en";
    }

    public static String ivfTYNl(Context context, String str) {
        try {
            AAnYcst aAnYcstMTWLV = AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
            if (aAnYcstMTWLV.dUI84("Locale.Helper.Selected.Language", false)) {
                return aAnYcstMTWLV.bsO5Vo("Locale.Helper.Selected.Language", str, false);
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            String string = defaultSharedPreferences.getString("Locale.Helper.Selected.Language", str);
            rjljd6i(context, string);
            defaultSharedPreferences.edit().remove("Locale.Helper.Selected.Language").apply();
            return string;
        } catch (Exception unused) {
            return str;
        }
    }

    public static boolean oZ7qYn(String str) {
        return SFMiYa.LANGUAGE_MAP_ID.get(str) != null;
    }

    public static int osx7Pl0E(Context context, int i10) {
        try {
            AAnYcst aAnYcstMTWLV = AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH);
            if (aAnYcstMTWLV.dUI84("Locale.Helper.Selected.Language.Id", false)) {
                return aAnYcstMTWLV.rJCQt16("Locale.Helper.Selected.Language.Id", i10, false);
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            int i11 = defaultSharedPreferences.getInt("Locale.Helper.Selected.Language.Id", i10);
            zPJpxWz(context, i10);
            defaultSharedPreferences.edit().remove("Locale.Helper.Selected.Language.Id").apply();
            return i11;
        } catch (Exception unused) {
            return i10;
        }
    }

    public static void q1ORKN(Context context, String str) {
        try {
            Locale locale = (TextUtils.isEmpty(str) || !(str.equals("en") || str.equals("hi_Latn"))) ? new Locale(str) : new Locale("en");
            Locale.setDefault(locale);
            Resources resources = context.getApplicationContext().getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.locale = locale;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static void qLLw0g(Context context, String str) {
        rjljd6i(context, str);
        q1ORKN(context, str);
    }

    public static void rjljd6i(Context context, String str) {
        try {
            LNd998w.ax4dV(context, "Locale.Helper.Selected.Language", str);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static String zDWsfFRp() {
        String language = Locale.getDefault().getLanguage();
        if (!language.equalsIgnoreCase("hi") && !language.equalsIgnoreCase("ta") && !language.equalsIgnoreCase("te") && !language.equalsIgnoreCase("kn") && !language.equalsIgnoreCase("pa") && !language.equalsIgnoreCase("mr") && !language.equalsIgnoreCase("gu") && !language.equalsIgnoreCase("bn") && !language.equalsIgnoreCase("ml") && !language.equalsIgnoreCase("or") && !language.equalsIgnoreCase("hi_Latn")) {
            return "en_US";
        }
        return language + "_IN";
    }

    public static void zPJpxWz(Context context, int i10) {
        try {
            AAnYcst.mTWLV(context, CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).eTQUrp("Locale.Helper.Selected.Language.Id", i10, false);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }
}
