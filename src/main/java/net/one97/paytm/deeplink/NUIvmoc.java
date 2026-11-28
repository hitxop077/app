package net.one97.paytm.deeplink;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.IJRDataModel;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;
import p184g0.JD.AKXHYEfN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class NUIvmoc {
    public static final String aXYSYCVY;
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();

    static {
        String name = NUIvmoc.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        aXYSYCVY = name;
    }

    public static final DeepLinkData eszJ2B0a(Context context, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        DeepLinkData deepLinkData = new DeepLinkData();
        deepLinkData.setMBundle(bundle);
        deepLinkData.setMOriginalUrl(bundle != null ? bundle.getString("ORIGINAL_URL") : null);
        if (str != null && str.length() != 0) {
            return eszJ2B0a.eLbhX59K(context, str, deepLinkData);
        }
        if (bundle != null) {
            return eszJ2B0a.aXYSYCVY(context, bundle, deepLinkData);
        }
        return null;
    }

    public static final boolean oZ7qYn(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return !p497q7.LNd998w.iQPti(context) && (ZTkvew3.eszJ2B0a.dUI84(deepLinkData) || StringsKt.equals("cash_wallet", deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_PAYTM_WIFI, deepLinkData.getUrlType(), true) || ECK8f.eszJ2B0a.oZ7qYn(deepLinkData) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_CHANNELS_HOME, deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_CHANNELS_DETAIL, deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_CHANNELS_FOLLOWED_STORES, deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_FASTAG, deepLinkData.getUrlType(), true) || StringsKt.equals("edu-forms", deepLinkData.getUrlType(), true) || StringsKt.equals("edu-coaching", deepLinkData.getUrlType(), true) || StringsKt.equals("edu-explore", deepLinkData.getUrlType(), true) || StringsKt.equals("edu-deals", deepLinkData.getUrlType(), true) || StringsKt.equals("education-forms", deepLinkData.getUrlType(), true) || StringsKt.equals("edu-predictor", deepLinkData.getUrlType(), true) || StringsKt.equals("order_summary", deepLinkData.getUrlType(), true) || StringsKt.equals(RechargeAndUtilityDeepLinkHandler.eszJ2B0a.osx7Pl0E(), deepLinkData.getUrlType(), true) || StringsKt.equals("saved_card", deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_ADD_CARD, deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_ACTIVE_SUBSCRIPTION, deepLinkData.getUrlType(), true) || StringsKt.equals("passcode", deepLinkData.getUrlType(), true) || StringsKt.equals("profile", deepLinkData.getUrlType(), true) || StringsKt.equals(p497q7.SFMiYa.URL_TYPE_PAYMENT_PREFERENCE, deepLinkData.getUrlType(), true) || QChIE25g.eszJ2B0a.dUI84(deepLinkData) || RFQ3AA8.eszJ2B0a.osx7Pl0E(deepLinkData) || Ctz0A.eszJ2B0a.jdF33N(deepLinkData) || PDDeeplinkHandler.eszJ2B0a.yxejkub(deepLinkData) || ChatDeepLinkHandler.eszJ2B0a.gA0EO(deepLinkData) || AL02fFI.eszJ2B0a.ivfTYNl(deepLinkData) || KpPYc30.eszJ2B0a.eLbhX59K(deepLinkData) || EY5bX.eszJ2B0a.zDWsfFRp(deepLinkData) || net.one97.paytm.upi.XR9Xco.eszJ2B0a.uTIfLNK0(deepLinkData) || UjGBKKw.qLLw0g().aXYSYCVY(deepLinkData) || UjGBKKw.qLLw0g().zDWsfFRp(deepLinkData) || AliKj1I.eszJ2B0a.yxejkub(context, deepLinkData));
    }

    public final DeepLinkData aXYSYCVY(Context context, Bundle bundle, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        deepLinkData.setMBundle(bundle);
        deepLinkData.setMDeepLinkUrl("");
        deepLinkData.setMOriginalUrl(bundle.getString("ORIGINAL_URL"));
        String string = bundle.getString("url", null);
        if (string != null && string.length() != 0) {
            Uri uri = Uri.parse(StringsKt.replace$default(string, Typography.dollar, Typography.amp, false, 4, (Object) null));
            if (uri == null) {
                return null;
            }
            deepLinkData.setMDeepLinkUri(uri);
            deepLinkData.setMDeepLinkUrl(string);
        }
        NUIvmoc nUIvmoc = eszJ2B0a;
        deepLinkData.setMUrlType(bundle.getString("url_type", nUIvmoc.ivfTYNl(deepLinkData.getMDeepLinkUri())));
        deepLinkData.setMFeatureType(bundle.getString("featuretype", nUIvmoc.zDWsfFRp(deepLinkData.getMDeepLinkUri())));
        return deepLinkData;
    }

    public final Bundle dUI84(IJRDataModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bundle bundle = new Bundle();
        if (!(item instanceof CJRHomePageItem)) {
            return null;
        }
        CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) item;
        if (TextUtils.isEmpty(cJRHomePageItem.originalUrl)) {
            return null;
        }
        bundle.putString("ORIGINAL_URL", cJRHomePageItem.originalUrl);
        return bundle;
    }

    public final String ivfTYNl(Uri uri) {
        String str = "";
        if (uri == null) {
            return "";
        }
        String host = uri.getHost();
        if (host != null && host.length() != 0) {
            str = "homepage_secondary";
            if (!StringsKt.equals(host, "homepage_secondary", true) && !StringsKt.equals(host, "homepage", true)) {
                if (StringsKt.equals(host, "deals", true)) {
                    return "deals";
                }
                return StringsKt.equals(host, "paytmmall.com", true) ? "mall" : host;
            }
        }
        return str;
    }

    public final Bundle osx7Pl0E(String originalUrl) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        Bundle bundle = new Bundle();
        if (TextUtils.isEmpty(originalUrl)) {
            return null;
        }
        bundle.putString("ORIGINAL_URL", originalUrl);
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    public final void q1ORKN(Context context, DeepLinkData deepLinkData, Bundle bundle) {
        boolean z10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intent intent = new Intent(context, (Class<?>) AJRAuthActivity.class);
        if (deepLinkData.getMBundle() != null) {
            intent.addFlags(67108864);
            intent.addFlags(268435456);
        }
        String strOZ7qYn = PaytmPhoenixCommonUtil.eszJ2B0a.oZ7qYn(deepLinkData.getMDeepLinkUri());
        if (!(strOZ7qYn != null ? strOZ7qYn.equals("86b957da98ca491aa8ca8a49fcfdfdcf") : false)) {
            z10 = bundle != null ? bundle.getBoolean(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN) : false;
        }
        intent.putExtra(p497q7.SFMiYa.OAUTH_EXTRA_SHOW_FULL_SCREEN, z10);
        intent.putExtra("deeplink", deepLinkData.getMDeepLinkUrl());
        intent.putExtra(p497q7.SFMiYa.DEEPLINK_BUNDLE, deepLinkData.getMBundle());
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public final void qLLw0g(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (deepLinkData != null) {
            eszJ2B0a.rjljd6i(context, deepLinkData);
            Intent intent = new Intent();
            intent.setData(Uri.parse(deepLinkData.getMFormattedUrl()));
            intent.putExtra(p497q7.SFMiYa.NOTIFICATION_BUNDLE, deepLinkData.getPushBundle());
            net.one97.paytm.gtm.LNd998w.ax4dV(context, intent);
        }
    }

    public final void rjljd6i(Context context, DeepLinkData deepLinkData) throws UnsupportedEncodingException {
        Character orNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (deepLinkData.getMDeepLinkUrl() == null) {
            return;
        }
        deepLinkData.setMFormattedDeeplink(net.one97.paytm.utils.XbU7b.zDWsfFRp(context, deepLinkData.getMDeepLinkUrl()));
        if (deepLinkData.getMFormattedDeeplink() == null) {
            return;
        }
        String mFormattedDeeplink = deepLinkData.getMFormattedDeeplink();
        Uri uri = Uri.parse(mFormattedDeeplink != null ? StringsKt.replace$default(mFormattedDeeplink, Typography.dollar, Typography.amp, false, 4, (Object) null) : null);
        if (uri == null) {
            return;
        }
        String queryParameter = uri.getQueryParameter("url");
        String host = uri.getHost();
        deepLinkData.setMFormattedUrlType(host);
        if (TextUtils.isEmpty(queryParameter)) {
            deepLinkData.setMFormattedUrl(deepLinkData.getMDeepLinkUrl());
            deepLinkData.setMFormattedUrlType(deepLinkData.getMUrlType());
            return;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null) {
            for (String str : queryParameterNames) {
                if (!StringsKt.equals(str, "url", true)) {
                    String queryParameter2 = uri.getQueryParameter(str);
                    if (StringsKt.equals(str, "related_category", true)) {
                        queryParameter2 = URLEncoder.encode(queryParameter2, Constants.PROTOCOL_CHARSET);
                    }
                    queryParameter = (queryParameter == null || StringsKt.isBlank(queryParameter) || StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "?", false, 2, (Object) null)) ? queryParameter + "&" + str + p497q7.SFMiYa.EQUAL_TO + queryParameter2 : queryParameter + "?" + str + p497q7.SFMiYa.EQUAL_TO + queryParameter2;
                }
            }
            if (queryParameter != null && !StringsKt.isBlank(queryParameter) && StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "&", false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "?", false, 2, (Object) null)) {
                queryParameter = new Regex("&").replaceFirst(queryParameter, "?");
            }
            if (queryParameter != null && (orNull = StringsKt.getOrNull(queryParameter, queryParameter.length() - 1)) != null && orNull.charValue() == '/') {
                queryParameter = queryParameter.substring(0, queryParameter.length() - 1);
                Intrinsics.checkNotNullExpressionValue(queryParameter, "substring(...)");
            }
            if (queryParameter != null && !StringsKt.isBlank(queryParameter) && !StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "versionidentifier", false, 2, (Object) null) && !TextUtils.isEmpty(host) && !StringsKt.equals(host, p497q7.SFMiYa.URL_TYPE_TRAIN_ORDER_SUMMARY, true) && !StringsKt.equals(host, p497q7.SFMiYa.URL_TYPE_TRAIN_NEW_ORDER_SUMMARY, true)) {
                queryParameter = StringsKt.contains$default((CharSequence) queryParameter, (CharSequence) "?", false, 2, (Object) null) ? queryParameter + "&versionidentifier=1" : queryParameter + "?versionidentifier=1";
            }
            deepLinkData.setMFormattedUrl(queryParameter);
        }
    }

    public final boolean uTIfLNK0(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (uri.isOpaque()) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter != null && queryParameter.length() != 0) {
            List listMnnFu = GTMLoader.pGHyP().mnnFu();
            if (queryParameter.length() == 0 && !p497q7.Lx1jI.e6rmnLZn(listMnnFu, queryParameter, context)) {
                return false;
            }
        }
        return true;
    }

    public final String zDWsfFRp(Uri uri) {
        if (uri == null) {
            return null;
        }
        return uri.getQueryParameter("featuretype");
    }

    public final void zPJpxWz(Context context, Uri uri) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null || (queryParameter = uri.getQueryParameter("from")) == null || queryParameter.length() == 0 || !StringsKt.equals(queryParameter, Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT, true)) {
            return;
        }
        String host = uri.getHost();
        HashMap map = new HashMap();
        map.put("user_id", p497q7.LNd998w.gOqrBax(context) != null ? p497q7.LNd998w.gOqrBax(context) : "");
        map.put("event_category", Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT);
        map.put("event_action", Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_CLICKED_ACTION);
        if (host != null) {
            map.put("event_label", host);
        }
        String queryParameter2 = uri.getQueryParameter("utm_source");
        String queryParameter3 = uri.getQueryParameter("utm_campaign");
        String queryParameter4 = uri.getQueryParameter("utm_medium");
        if (queryParameter2 != null && queryParameter2.length() != 0) {
            Intrinsics.checkNotNull(queryParameter2, "null cannot be cast to non-null type kotlin.String");
            map.put("utm_source", queryParameter2);
        }
        if (queryParameter3 != null && queryParameter3.length() != 0) {
            Intrinsics.checkNotNull(queryParameter3, "null cannot be cast to non-null type kotlin.String");
            map.put("utm_campaign", queryParameter3);
        }
        if (queryParameter4 != null && queryParameter4.length() != 0) {
            Intrinsics.checkNotNull(queryParameter4, "null cannot be cast to non-null type kotlin.String");
            map.put("utm_medium", queryParameter4);
        }
        net.one97.paytm.gtm.LNd998w.jwHWK(Ac.RFQ3AA8.GTM_SMART_NOTIFICATION_EVENT, map, context);
    }

    public final DeepLinkData eLbhX59K(Context context, String str, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, AKXHYEfN.IwghvWzHklAGKzL);
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Uri uri = Uri.parse(StringsKt.replace$default(str, Typography.dollar, Typography.amp, false, 4, (Object) null));
        if (uri == null || !uTIfLNK0(context, uri)) {
            return null;
        }
        deepLinkData.setMDeepLinkUri(uri);
        deepLinkData.setMDeepLinkUrl(str);
        NUIvmoc nUIvmoc = eszJ2B0a;
        String strIvfTYNl = nUIvmoc.ivfTYNl(uri);
        if (strIvfTYNl == null) {
            return null;
        }
        String strZDWsfFRp = nUIvmoc.zDWsfFRp(uri);
        deepLinkData.setMUrlType(strIvfTYNl);
        deepLinkData.setMFeatureType(strZDWsfFRp);
        return deepLinkData;
    }
}
