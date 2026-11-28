package net.one97.paytm.oauth.h5;

import android.os.Build;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.OauthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class O5Z56VT6 {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    public static /* synthetic */ void oZ7qYn(O5Z56VT6 o5z56vt6, List list, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = "dismiss";
        }
        if ((i10 & 4) != 0) {
            str2 = "";
        }
        o5z56vt6.dUI84(list, str, str2);
    }

    public static /* synthetic */ void osx7Pl0E(O5Z56VT6 o5z56vt6, String str, String str2, List list, String str3, String str4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        if ((i10 & 8) != 0) {
            str3 = "result";
        }
        String str5 = str3;
        if ((i10 & 16) != 0) {
            str4 = "";
        }
        o5z56vt6.ivfTYNl(str, str2, list2, str5, str4);
    }

    public static /* synthetic */ void zDWsfFRp(O5Z56VT6 o5z56vt6, String str, String str2, List list, String str3, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i10 & 8) != 0) {
            str3 = "invoke";
        }
        o5z56vt6.eLbhX59K(str, str2, list, str3);
    }

    public static /* synthetic */ void zPJpxWz(O5Z56VT6 o5z56vt6, String str, String str2, List list, String str3, String str4, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            str4 = "";
        }
        o5z56vt6.rjljd6i(str, str2, list, str3, str4);
    }

    public final String aXYSYCVY() {
        return CJRCommonNetworkCall.VerticalId.AUTH + "_" + CJRCommonNetworkCall.VerticalId.f809H5;
    }

    public final void dUI84(List labels, String customMessage, String errorMsg) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        rjljd6i("deb_connectivity_settings_panel_dismiss", "deb_connectivity_panel_dismissed", labels, customMessage, errorMsg);
    }

    public final void eLbhX59K(String hawkEyeEvent, String gaAction, List labels, String customMessage) {
        Intrinsics.checkNotNullParameter(hawkEyeEvent, "hawkEyeEvent");
        Intrinsics.checkNotNullParameter(gaAction, "gaAction");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        zPJpxWz(this, hawkEyeEvent, gaAction, labels, customMessage, null, 16, null);
    }

    public final String eszJ2B0a() {
        return Build.VERSION.SDK_INT < 29 ? "below_29" : "29_plus";
    }

    public final void ivfTYNl(String hawkEyeEvent, String gaAction, List labels, String customMessage, String errorMsg) {
        Intrinsics.checkNotNullParameter(hawkEyeEvent, "hawkEyeEvent");
        Intrinsics.checkNotNullParameter(gaAction, "gaAction");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Intrinsics.checkNotNullParameter(customMessage, "customMessage");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        rjljd6i(hawkEyeEvent, gaAction, labels, customMessage, errorMsg);
    }

    public final String qLLw0g(String str) {
        if (str == null || StringsKt.isBlank(str)) {
            return p497q7.SFMiYa.URL_TYPE_GENERIC;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "samsung", false, 2, (Object) null)) {
            return "samsung";
        }
        String str2 = "xiaomi";
        if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "xiaomi", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "miui", false, 2, (Object) null)) {
            str2 = "huawei";
            if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "huawei", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "honor", false, 2, (Object) null)) {
                str2 = "oppo";
                if (!StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "oppo", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "coloros", false, 2, (Object) null)) {
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "vivo", false, 2, (Object) null)) {
                        return "vivo";
                    }
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "oneplus", false, 2, (Object) null)) {
                        return "oneplus";
                    }
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) p497q7.SFMiYa.GOOGLE, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "pixel", false, 2, (Object) null)) {
                        return "pixel";
                    }
                    if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "motorola", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) ".moto", false, 2, (Object) null)) {
                        return "motorola";
                    }
                    return StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "realme", false, 2, (Object) null) ? "realme" : p497q7.SFMiYa.URL_TYPE_GENERIC;
                }
            }
        }
        return str2;
    }

    public final void rjljd6i(String str, String str2, List list, String str3, String str4) {
        try {
            p261ig.N1vNRFSd n1vNRFSdUTIfLNK0 = OauthModule.uTIfLNK0();
            n1vNRFSdUTIfLNK0.logHawEyeEvent(new p475pg.Gyx10a(str, "/network_issue", str3, str4, "", 200, aXYSYCVY()));
            p261ig.N1vNRFSd.aXYSYCVY(n1vNRFSdUTIfLNK0, n1vNRFSdUTIfLNK0.getApplicationContext(), "deb_service", str2, new ArrayList(list), null, "/network_issue", "oauth", null, 128, null);
        } catch (Throwable th2) {
            th2.getMessage();
        }
    }
}
