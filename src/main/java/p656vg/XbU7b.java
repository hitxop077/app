package p656vg;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import p261ig.HicDZW;
import p261ig.LNd998w;
import p596tg.Lx1jI;
import p596tg.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final Map aXYSYCVY(W7Cnq5 launchCountry, boolean z10, String languageLabel) {
        Intrinsics.checkNotNullParameter(launchCountry, "launchCountry");
        Intrinsics.checkNotNullParameter(languageLabel, "languageLabel");
        LNd998w lNd998wBsO5Vo = LNd998w.bsO5Vo();
        HicDZW hicDZWQ1ORKN = OauthModule.q1ORKN();
        boolean zEquals = StringsKt.equals(launchCountry.zDWsfFRp(), "IN", true);
        boolean zPjLCAo = lNd998wBsO5Vo.pjLCAo();
        return MapsKt.mapOf(TuplesKt.to("ups_consent_checked", eszJ2B0a(lNd998wBsO5Vo.tF6en9aP())), TuplesKt.to("credit_consent_checked", "true"), TuplesKt.to("upsConsentExpanded", "true"), TuplesKt.to("isProceeding", SDKConstants.FALSE), TuplesKt.to("languageLabel", languageLabel), TuplesKt.to("showTitle", eszJ2B0a(lNd998wBsO5Vo.nCkWf())), TuplesKt.to("showUpsConsent", eszJ2B0a(zEquals && lNd998wBsO5Vo.leZeY())), TuplesKt.to("showCreditConsent", eszJ2B0a(zEquals && lNd998wBsO5Vo.pe41HzYS())), TuplesKt.to("showSkip", eszJ2B0a((hicDZWQ1ORKN.uYRSwDm() || lNd998wBsO5Vo.fDw2PHn()) ? false : true)), TuplesKt.to("showReferralCta", eszJ2B0a(zPjLCAo)), TuplesKt.to("showLoginFooter", "true"), TuplesKt.to("localeCopyEpoch", "0"), TuplesKt.to("referralCode", ""), TuplesKt.to("mobileDisplay", ""), TuplesKt.to("mobileRaw", ""), TuplesKt.to("mobileMaxLength", String.valueOf(launchCountry.ivfTYNl())), TuplesKt.to("mobileDisplayMaxLength", String.valueOf(Lx1jI.eszJ2B0a.eszJ2B0a(launchCountry))), TuplesKt.to("showMobileError", SDKConstants.FALSE), TuplesKt.to("mobileErrorMessage", ""), TuplesKt.to("countryPrefix", ku.XbU7b.ANY_NON_NULL_MARKER + launchCountry.eLbhX59K()), TuplesKt.to("countryIso", launchCountry.zDWsfFRp()), TuplesKt.to("showCountryPicker", eszJ2B0a(z10)));
    }

    public final String eszJ2B0a(boolean z10) {
        return z10 ? "true" : SDKConstants.FALSE;
    }
}
