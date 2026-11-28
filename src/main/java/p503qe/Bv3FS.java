package p503qe;

import C6.AAnYcst;
import android.content.Context;
import net.one97.paytm.R;
import net.one97.paytm.utils.CPitRVD;
import p497q7.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Bv3FS {
    public static String aXYSYCVY(Context context) {
        String language = context.getResources().getConfiguration().locale.getLanguage();
        return (language.equalsIgnoreCase("en") || language.equalsIgnoreCase("hi") || language.equalsIgnoreCase("ta") || language.equalsIgnoreCase("te") || language.equalsIgnoreCase("kn") || language.equalsIgnoreCase("pa") || language.equalsIgnoreCase("mr") || language.equalsIgnoreCase("gu") || language.equalsIgnoreCase("bn") || language.equalsIgnoreCase("ml") || language.equalsIgnoreCase("or")) ? language : "en";
    }

    public static int eLbhX59K(String str) {
        str.getClass();
        switch (str) {
            case "bn":
                return R.string.change_app_lang_msg_line2_bn;
            case "gu":
                return R.string.change_app_lang_msg_line2_gu;
            case "hi":
                return R.string.change_app_lang_msg_line2_hi;
            case "kn":
                return R.string.change_app_lang_msg_line2_kn;
            case "ml":
                return R.string.change_app_lang_msg_line2_ml;
            case "mr":
                return R.string.change_app_lang_msg_line2_mr;
            case "or":
                return R.string.change_app_lang_msg_line2_or;
            case "pa":
                return R.string.change_app_lang_msg_line2_pa;
            case "ta":
                return R.string.change_app_lang_msg_line2_ta;
            case "te":
                return R.string.change_app_lang_msg_line2_te;
            case "hi_Latn":
                return R.string.change_app_lang_msg_line2_hi_Latn;
            default:
                return R.string.change_app_lang_msg_line2_en;
        }
    }

    public static String eszJ2B0a(Context context) {
        return BgOcqi.eLbhX59K(context);
    }

    public static void ivfTYNl(Context context, String str) {
        CPitRVD.aXYSYCVY(context.getApplicationContext()).wtGiK9b("cjrpaytmlocalization_device_lang", str, true);
    }

    public static void osx7Pl0E(Context context, String str) {
        AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        if (str == null) {
            aAnYcstAXYSYCVY.oZ7qYn("cjrpaytmlocalization_is_skipped", true);
        } else {
            aAnYcstAXYSYCVY.wtGiK9b("cjrpaytmlocalization_is_skipped", str, true);
        }
    }

    public static String zDWsfFRp(Context context) {
        return CPitRVD.aXYSYCVY(context.getApplicationContext()).bsO5Vo("cjrpaytmlocalization_device_lang", aXYSYCVY(context), true);
    }
}
