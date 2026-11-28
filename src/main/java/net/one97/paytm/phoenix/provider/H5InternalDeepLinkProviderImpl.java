package net.one97.paytm.phoenix.provider;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.dynamic.module.h5sdk.H5InternalDeeplinkHandler;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.util.PaytmPhoenixCommonUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/phoenix/provider/H5InternalDeepLinkProviderImpl;", "Lnet/one97/paytm/phoenix/provider/PhoenixDeepLinkHandlerProvider;", "<init>", "()V", "handleDeeplink", "", "context", "Landroid/content/Context;", "deeplink", "", "isTransparentActivity", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class H5InternalDeepLinkProviderImpl implements PhoenixDeepLinkHandlerProvider {
    public static final int $stable = 0;

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider
    public boolean handleDeeplink(Context context, String deeplink) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.deeplink.Gyx10a.MY3jR.qLLw0g(net.one97.paytm.deeplink.Gyx10a.eszJ2B0a, context, deeplink, null, null, 8, null);
    }

    @Override // net.one97.paytm.phoenix.provider.PhoenixDeepLinkHandlerProvider
    public boolean handleDeeplink(Context context, String deeplink, boolean isTransparentActivity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        PaytmPhoenixCommonUtil.Companion companion = PaytmPhoenixCommonUtil.eszJ2B0a;
        PhoenixLaunchAnalytics phoenixLaunchAnalytics = new PhoenixLaunchAnalytics(companion.rjljd6i(deeplink), companion.oyaOvpOs(deeplink), deeplink, null, null, false, false, 120, null);
        phoenixLaunchAnalytics.mTWLV();
        return H5InternalDeeplinkHandler.handleDeeplink$default(context, deeplink, isTransparentActivity, null, phoenixLaunchAnalytics, 8, null);
    }
}
