package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class EY5bX {
    public static final EY5bX eszJ2B0a = new EY5bX();

    public final int aXYSYCVY(String str) {
        if (str != null) {
            return Integer.parseInt(str);
        }
        return 0;
    }

    public final JmXmcSi eLbhX59K(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        deepLinkData.getMDeepLinkUri();
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("orderId") : null;
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter(p497q7.SFMiYa.INSURANCE_TYPE) : null;
        Uri mDeepLinkUri3 = deepLinkData.getMDeepLinkUri();
        String queryParameter3 = mDeepLinkUri3 != null ? mDeepLinkUri3.getQueryParameter(p497q7.SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL) : null;
        Intent intent = new Intent();
        intent.putExtra("insurance_paytmfirst_h5_flow", true);
        intent.putExtra("order_id", queryParameter);
        intent.putExtra(p497q7.SFMiYa.INSURANCE_TYPE, eszJ2B0a.aXYSYCVY(queryParameter2));
        intent.putExtra("is_my_order_screen", true);
        intent.putExtra("show_home", false);
        intent.putExtra(p497q7.SFMiYa.DEEPLINK_CONTACTUS_ISSUE_VERTICAL_LABEL, queryParameter3);
        intent.putExtra("From", "Order_history");
        return ZKBAd.eszJ2B0a.qLLw0g(context, intent);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "ins_order_summary", false, 2, null);
    }

    public final boolean zDWsfFRp(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        String urlType = deepLinkData.getUrlType();
        if (urlType != null) {
            return urlType.equals("ins_order_summary");
        }
        return false;
    }
}
