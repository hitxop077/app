package p565sg;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;
import p261ig.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public final String aXYSYCVY(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        String strELbhX59K = eLbhX59K(key);
        if (strELbhX59K != null) {
            return strELbhX59K;
        }
        String strEszJ2B0a = eszJ2B0a(key);
        if (strEszJ2B0a != null) {
            String strEszJ2B0a2 = XbU7b.eszJ2B0a.eszJ2B0a(strEszJ2B0a);
            if (strEszJ2B0a2 != null) {
                return strEszJ2B0a2;
            }
            String strELbhX59K2 = eszJ2B0a.eLbhX59K(strEszJ2B0a);
            if (strELbhX59K2 != null) {
                return strELbhX59K2;
            }
        }
        String strEszJ2B0a3 = XbU7b.eszJ2B0a.eszJ2B0a(key);
        return strEszJ2B0a3 == null ? key : strEszJ2B0a3;
    }

    public final String eLbhX59K(String key) {
        String localizedString;
        Intrinsics.checkNotNullParameter(key, "key");
        N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
        String string = (n1vNRFSdUTIfLNK0 == null || (localizedString = n1vNRFSdUTIfLNK0.getLocalizedString(key)) == null) ? null : StringsKt.trim((CharSequence) localizedString).toString();
        if (string == null || string.length() == 0 || Intrinsics.areEqual(string, key)) {
            return null;
        }
        return string;
    }

    public final String eszJ2B0a(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode == -1025536948) {
            if (str.equals("enter_valid_mobile")) {
                return "lbl_login_mobile_incomplete";
            }
            return null;
        }
        if (iHashCode == -935438373) {
            if (str.equals("enter_valid_mobile_international")) {
                return "enter_valid_mobile_international";
            }
            return null;
        }
        if (iHashCode == 727204379 && str.equals("empty_mob_no_error")) {
            return "lbl_login_mobile_empty";
        }
        return null;
    }
}
