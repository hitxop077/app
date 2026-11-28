package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.AJROrderSummaryActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class KpPYc30 {
    public static final KpPYc30 eszJ2B0a = new KpPYc30();

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        deepLinkData.getMDeepLinkUri();
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("deeplinkType") : null;
        if (queryParameter2 == null) {
            return new JmXmcSi.MY3jR("Empty DeepLink Type");
        }
        if (queryParameter2.equals("paytmfirst")) {
            Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
            queryParameter = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("orderId") : null;
            if (queryParameter == null) {
                return new JmXmcSi.MY3jR("Empty Order Id in DeepLink");
            }
            Intent intent = new Intent(context, (Class<?>) AJROrderSummaryActivity.class);
            intent.putExtra("order_id", queryParameter);
            intent.putExtra("is_my_order_screen", true);
            intent.putExtra("show_home", false);
            intent.putExtra("From", "Order_history");
            context.startActivity(intent);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
        queryParameter = mDeepLinkUri3 != null ? mDeepLinkUri3.getQueryParameter("orderId") : null;
        if (queryParameter == null) {
            return new JmXmcSi.MY3jR("Empty Order Id in DeepLink");
        }
        if (queryParameter2.equals("pointgv")) {
            p745yi.MY3jR.aXYSYCVY(context, "paytmmp://wallet-addmoney?featuretype=gvTxnDetail&orderId=" + ((Object) queryParameter));
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        Intent intent2 = new Intent(context, (Class<?>) AJROrderSummaryActivity.class);
        intent2.putExtra("order_id", queryParameter);
        intent2.putExtra("is_my_order_screen", true);
        intent2.putExtra("show_home", false);
        intent2.putExtra("From", "Order_history");
        context.startActivity(intent2);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eLbhX59K(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            return urlType.equals("first_point_summary");
        }
        return false;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "first_point_summary", false, 2, null);
    }
}
