package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.scanner.models.QrScanSessionLogger;
import net.one97.paytm.scanner.utils.ScanPayDeeplinkConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    public final boolean eszJ2B0a(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!CJRJarvisApplication.INSTANCE.osx7Pl0E() || !net.one97.paytm.landingpage.activity.darkmode.MY3jR.eszJ2B0a.aXYSYCVY() || !Intrinsics.areEqual(ScanPayDeeplinkConstants.URL_TYPE_PAY_SCANQR, deepLinkData.getUrlType())) {
            return false;
        }
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (!((mDeepLinkUri == null || (queryParameter = mDeepLinkUri.getQueryParameter("optInDarkHome")) == null || (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(queryParameter)) == null) ? false : booleanStrictOrNull.booleanValue())) {
            return false;
        }
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("utm_medium") : null;
        if (queryParameter2 != null) {
            QrScanSessionLogger.setLaunchSource(queryParameter2);
        } else {
            QrScanSessionLogger.setLaunchSource("");
        }
        if (context instanceof AJRMainActivity) {
            AJRMainActivity aJRMainActivity = (AJRMainActivity) context;
            aJRMainActivity.yxYvjLW();
            aJRMainActivity.zYX19F2d();
            return true;
        }
        Intent intentELbhX59K = net.one97.paytm.utils.YcaGN.eszJ2B0a.eLbhX59K(context);
        intentELbhX59K.setAction("expand_dark_mode_shutter");
        context.startActivity(intentELbhX59K);
        return true;
    }
}
