package net.one97.paytm.phoenix.util;

import android.content.Context;
import android.text.TextUtils;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();
    public static String aXYSYCVY = "";
    public static final int eLbhX59K = 8;

    public final String aXYSYCVY() {
        return !rtsRj() ? "https://miniapps.paytm.com/h5/user/v2/getConsent" : "https://miniapps-staging.paytmdgt.io/h5/user/v2/getConsent";
    }

    public final String dUI84() {
        if (!jAM6dcNA()) {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_mini_app_details_url_v2", osx7Pl0E());
            Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
            return strKHUok5hr;
        }
        return aXYSYCVY + "/h5/v2/user/app";
    }

    public final String eLbhX59K() {
        if (!jAM6dcNA()) {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_mini_app_get_consent_v2", aXYSYCVY());
            Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
            return strKHUok5hr;
        }
        return aXYSYCVY + "/h5/user/v2/getConsent";
    }

    public final String eszJ2B0a() {
        String strBsO5Vo = C6.AAnYcst.aXYSYCVY.osx7Pl0E(CJRJarvisApplication.INSTANCE.aXYSYCVY(), CJRCommonNetworkCall.VerticalId.f809H5).bsO5Vo("miniapps_custom_domain", "", false);
        if (strBsO5Vo != null) {
            aXYSYCVY = strBsO5Vo;
        }
        return aXYSYCVY;
    }

    public final String ivfTYNl() {
        if (!jAM6dcNA()) {
            String strQ1ORKN = q1ORKN("miniappsBatchAidDetailsV3");
            return StringsKt.isBlank(strQ1ORKN) ? GTMLoader.pGHyP().kHUok5hr("miniappsBatchAidDetails", zDWsfFRp()) : strQ1ORKN;
        }
        return aXYSYCVY + "/h5/user/v1/app/batch";
    }

    public final boolean jAM6dcNA() {
        return rJCQt16() && mTWLV();
    }

    public final boolean mTWLV() {
        return !TextUtils.isEmpty(eszJ2B0a());
    }

    public final String oZ7qYn() {
        return !rtsRj() ? "https://miniapps.paytm.com/h5/auth/v1/getOpenId" : "https://miniapps-staging.paytmdgt.io/h5/auth/v1/getOpenId";
    }

    public final String osx7Pl0E() {
        return !rtsRj() ? "https://miniapps.paytm.com/h5/v2/user/app" : "https://miniapps-staging.paytmdgt.io/h5/v2/user/app";
    }

    public final void oyaOvpOs(String domain, Context context) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(context, "context");
        aXYSYCVY = domain;
        C6.AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.f809H5).wtGiK9b("miniapps_custom_domain", domain, false);
    }

    public final String q1ORKN(String str) {
        return p497q7.Lx1jI.m8rcW6() ? GTMLoader.pGHyP().kHUok5hr(str, "") : "";
    }

    public final String qLLw0g() {
        if (!jAM6dcNA()) {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_save_consent", zPJpxWz());
            Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
            return strKHUok5hr;
        }
        return aXYSYCVY + "/h5/user/v1/saveConsent";
    }

    public final boolean rJCQt16() {
        return p480pl.MY3jR.mTWLV() || p480pl.MY3jR.uTIfLNK0();
    }

    public final String rjljd6i() {
        if (!jAM6dcNA()) {
            String strKHUok5hr = GTMLoader.pGHyP().kHUok5hr("h5_openid_url", oZ7qYn());
            Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
            return strKHUok5hr;
        }
        return aXYSYCVY + "/h5/auth/v1/getOpenId";
    }

    public final boolean rtsRj() {
        return p480pl.MY3jR.mTWLV();
    }

    public final String uTIfLNK0() {
        return (rtsRj() ? SDKConstants.KEY_STAGING_API : "release") + "/localBatchData";
    }

    public final String uYRSwDm() {
        return !rtsRj() ? "https://miniapps.paytm.com/h5/user/app/v1/qr-patterns" : "https://miniapps-staging.paytmdgt.io/h5/user/app/v1/qr-patterns";
    }

    public final String yxejkub() {
        if (!jAM6dcNA()) {
            String strQ1ORKN = q1ORKN("miniappsQRMappingV3");
            return StringsKt.isBlank(strQ1ORKN) ? GTMLoader.pGHyP().kHUok5hr("miniappsQRMapping", uYRSwDm()) : strQ1ORKN;
        }
        return aXYSYCVY + "/h5/user/app/v1/qr-patterns";
    }

    public final String zDWsfFRp() {
        return !rtsRj() ? "https://miniapps.paytm.com/h5/user/v1/app/batch" : "https://miniapps-staging.paytmdgt.io/h5/user/v1/app/batch";
    }

    public final String zPJpxWz() {
        return !rtsRj() ? "https://miniapps.paytm.com/h5/user/v1/saveConsent" : "https://miniapps-staging.paytmdgt.io/h5/user/v1/saveConsent";
    }
}
