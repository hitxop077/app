package p542rn;

import Ac.RFQ3AA8;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();
    public static final String aXYSYCVY = "global_combined_consent";
    public static final String eLbhX59K = "global_whatsapp_consent";
    public static final String zDWsfFRp = "global_sms_consent";
    public static final String ivfTYNl = "pre_consent_screen_shown";
    public static final String osx7Pl0E = "post_consent_screen_shown";
    public static final String dUI84 = "allow_button_clicked";
    public static final String oZ7qYn = "cross_button_clicked_dismiss";
    public static final String rjljd6i = "outside_tapped_dismiss";
    public static final String zPJpxWz = RFQ3AA8.GTM_EVENT_ACTION_IOCL_KNOW_MORE_CLICKED;
    public static AAnYcst qLLw0g = AAnYcst.DIRECT;

    public final String aXYSYCVY() {
        return oZ7qYn;
    }

    public final String dUI84() {
        return osx7Pl0E;
    }

    public final String eLbhX59K() {
        return zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return dUI84;
    }

    public final String ivfTYNl() {
        return zPJpxWz;
    }

    public final String oZ7qYn() {
        return ivfTYNl;
    }

    public final String osx7Pl0E() {
        return rjljd6i;
    }

    public final void qLLw0g(AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<set-?>");
        qLLw0g = aAnYcst;
    }

    public final void rjljd6i(String eventAction, String screenName) {
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        p056bn.MY3jR mY3jROyaOvpOs = JQAVH.eszJ2B0a.oyaOvpOs();
        String str = aXYSYCVY;
        String lowerCase = qLLw0g.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        mY3jROyaOvpOs.sendPulseEvent(new p572sn.MY3jR(str, eventAction, screenName, lowerCase, null, null, 48, null));
    }

    public final String zDWsfFRp() {
        return eLbhX59K;
    }

    public final void zPJpxWz(String eventCategory, String eventAction, String screenName, RFQ3AA8 invocationType, boolean z10) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(invocationType, "invocationType");
        p056bn.MY3jR mY3jROyaOvpOs = JQAVH.eszJ2B0a.oyaOvpOs();
        String strName = qLLw0g.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = invocationType.name().toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        mY3jROyaOvpOs.sendPulseEvent(new p572sn.MY3jR(eventCategory, eventAction, screenName, lowerCase, lowerCase2, Boolean.valueOf(z10)));
    }
}
