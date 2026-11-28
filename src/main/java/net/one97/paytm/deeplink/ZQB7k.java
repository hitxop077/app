package net.one97.paytm.deeplink;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.impsRefund.view.RefundHomePageActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class ZQB7k {
    public static final ZQB7k eszJ2B0a = new ZQB7k();

    public final void aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "payment_settings", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "bank_refund", true)) {
            eLbhX59K(context);
        }
    }

    public final void eLbhX59K(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) RefundHomePageActivity.class);
        intent.setFlags(536870912);
        context.startActivity(intent);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "payment_settings", false, 2, null) && StringsKt.equals(deepLinkData.getMFeatureType(), "bank_refund", true);
    }
}
