package net.one97.paytm.deeplink;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (!Intrinsics.areEqual("nativesharepopup", deepLinkData.getUrlType())) {
            return new JmXmcSi.MY3jR("CommonUtils: url type is not nativesharepopup");
        }
        new Bc.RFQ3AA8().zDWsfFRp(context, deepLinkData);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return Intrinsics.areEqual("nativesharepopup", deepLinkData.getUrlType());
    }
}
