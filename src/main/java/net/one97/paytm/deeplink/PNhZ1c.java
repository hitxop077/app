package net.one97.paytm.deeplink;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class PNhZ1c {
    public static final PNhZ1c eszJ2B0a = new PNhZ1c();

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intrinsics.areEqual(deepLinkData.getMFeatureType(), "chat");
        return new JmXmcSi.MY3jR("PaytmUpdates: deeplink ignored");
    }

    public final boolean eLbhX59K(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "paytmupdate", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "notification", false, 2, null);
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return eLbhX59K(deepLinkData);
    }
}
