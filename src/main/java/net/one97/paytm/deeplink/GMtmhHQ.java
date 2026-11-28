package net.one97.paytm.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.paytm.sprint.sdk.sdui.engine.DataProviderConfig;
import com.paytm.utility.inappupdate.InAppUpdateQueryParameters;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.paytm.utils.PI2oT3rO;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GMtmhHQ {
    public static Uri aXYSYCVY;
    public static final GMtmhHQ eszJ2B0a = new GMtmhHQ();
    public static final int eLbhX59K = 8;

    public static final void eLbhX59K(String status) throws JSONException {
        Intrinsics.checkNotNullParameter(status, "status");
        Ti.MY3jR.eszJ2B0a.eszJ2B0a(status);
    }

    public final C7.XbU7b aXYSYCVY(InAppUpdateQueryParameters inAppUpdateQueryParameters) {
        if (inAppUpdateQueryParameters.getSkipDefaultUi()) {
            return new C7.XbU7b() { // from class: net.one97.paytm.deeplink.ItX6BnZf
                @Override // C7.XbU7b
                public final void eszJ2B0a(String str) throws JSONException {
                    GMtmhHQ.eLbhX59K(str);
                }
            };
        }
        return null;
    }

    public final JmXmcSi dUI84(Context context, InAppUpdateQueryParameters inAppUpdateQueryParameters) {
        Objects.toString(inAppUpdateQueryParameters);
        if (inAppUpdateQueryParameters.getFeatureType().length() != 0 && !Intrinsics.areEqual(inAppUpdateQueryParameters.getFeatureType(), "flexible")) {
            if (!Intrinsics.areEqual(inAppUpdateQueryParameters.getFeatureType(), DataProviderConfig.RENDER_MODE_IMMEDIATE)) {
                return new JmXmcSi.MY3jR("InAppUpdate: feature type not supported");
            }
            p497q7.Lx1jI.sjlceay(context.getApplicationContext());
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        C7.N1vNRFSd n1vNRFSd = C7.N1vNRFSd.eszJ2B0a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type net.one97.paytm.activity.PaytmActivity");
        n1vNRFSd.oZ7qYn((PaytmActivity) context, inAppUpdateQueryParameters, aXYSYCVY(inAppUpdateQueryParameters));
        zPJpxWz("deeplink_invoked", inAppUpdateQueryParameters, context);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final InAppUpdateQueryParameters ivfTYNl(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String queryParameter7;
        String queryParameter8;
        return new InAppUpdateQueryParameters((uri == null || (queryParameter8 = uri.getQueryParameter("featuretype")) == null) ? "" : queryParameter8, (uri == null || (queryParameter7 = uri.getQueryParameter("position")) == null) ? "" : queryParameter7, (uri == null || (queryParameter6 = uri.getQueryParameter("utm_source")) == null) ? "" : queryParameter6, (uri == null || (queryParameter5 = uri.getQueryParameter("utm_source")) == null) ? "" : queryParameter5, (uri == null || (queryParameter4 = uri.getQueryParameter("utm_campaign")) == null) ? "" : queryParameter4, (uri == null || (queryParameter3 = uri.getQueryParameter("utm_medium")) == null) ? "" : queryParameter3, (uri == null || (queryParameter2 = uri.getQueryParameter("screenName")) == null) ? "" : queryParameter2, (uri == null || (queryParameter = uri.getQueryParameter("skipDefaultUi")) == null || !StringsKt.equals(queryParameter, "true", true)) ? false : true);
    }

    public final boolean oZ7qYn(String str) {
        return Intrinsics.areEqual(str, "flexible") || Intrinsics.areEqual(str, DataProviderConfig.RENDER_MODE_IMMEDIATE) || Intrinsics.areEqual(str, "");
    }

    public final JmXmcSi osx7Pl0E(Context context, DeepLinkData deepLinkData, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        if (mDeepLinkUri == null) {
            return new JmXmcSi.MY3jR("InAppUpdate: deeplinkUri is null");
        }
        aXYSYCVY = mDeepLinkUri;
        InAppUpdateQueryParameters inAppUpdateQueryParametersIvfTYNl = ivfTYNl(mDeepLinkUri);
        if (oZ7qYn(inAppUpdateQueryParametersIvfTYNl.getFeatureType())) {
            return dUI84(context, inAppUpdateQueryParametersIvfTYNl);
        }
        rjljd6i(context, String.valueOf(aXYSYCVY), "Invalid clear cache function");
        return new JmXmcSi.MY3jR("InAppUpdate: Deeplink function is not valid");
    }

    public final void rjljd6i(Context context, String str, String str2) {
        PI2oT3rO.AAnYcst aAnYcst = new PI2oT3rO.AAnYcst();
        aAnYcst.aXYSYCVY(str);
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("PaytmDebugDeeplinkHandler");
        n1vNRFSd.rE2D9ww(aAnYcst);
        if (str2 != null) {
            n1vNRFSd.u4hrVG5i(str2);
        }
        PI2oT3rO.RFQ3AA8 rfq3aa8 = PI2oT3rO.RFQ3AA8.DeepLinkLog;
        n1vNRFSd.xAepMXB(rfq3aa8.stringValue);
        PI2oT3rO.qLLw0g(n1vNRFSd, rfq3aa8.stringValue, context);
    }

    public final boolean zDWsfFRp(DeepLinkData deepLinkData) {
        Uri mDeepLinkUri;
        if (deepLinkData == null || (mDeepLinkUri = deepLinkData.getMDeepLinkUri()) == null) {
            return false;
        }
        return Intrinsics.areEqual(mDeepLinkUri.getHost(), "inappupdate");
    }

    public final void zPJpxWz(String str, InAppUpdateQueryParameters inAppUpdateQueryParameters, Context context) {
        HashMap map = new HashMap();
        map.put("event_category", "in_app_update");
        map.put("event_action", str);
        map.put("event_label", inAppUpdateQueryParameters.getUtmSource());
        map.put("event_label3", inAppUpdateQueryParameters.getPosition());
        map.put("screenName", inAppUpdateQueryParameters.getScreenName());
        map.put("VERTICAL_NAME", "common");
        map.toString();
        p497q7.KpPYc30 kpPYc30ELbhX59K = p497q7.FtRxP0tp.eLbhX59K();
        if (kpPYc30ELbhX59K != null) {
            kpPYc30ELbhX59K.sendCustomEventWithMap("custom_event", map, context);
        }
    }
}
