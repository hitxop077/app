package net.one97.paytm.dynamic.module.h5sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.phoenix.Lx1jI;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.containerBuilder.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class H5CommunicatorImpl implements UjGBKKw.MY3jR {
    private static final String TAG = "PaytmH5";

    public H5CommunicatorImpl() {
        UjGBKKw.qLLw0g().c1pvtY(this);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public boolean canHandleUrl(String str) {
        return Lx1jI.zDWsfFRp(str);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void clearCache(Activity activity) {
        PhoenixManagerImpl.INSTANCE.clearCache(activity);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void clearCacheWebViewSpecific(Activity activity) {
        PhoenixManagerImpl.INSTANCE.clearCacheWebViewSpecific(activity);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public RFQ3AA8 getPhoenixContainerFactory() {
        return RFQ3AA8.eszJ2B0a;
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void getQRPattersData(Context context) {
        Lx1jI.osx7Pl0E(context);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void handleDeeplink(Context context, String str, String str2, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        H5InternalDeeplinkHandler.handleDeeplink(context, str, false, str2, phoenixLaunchAnalytics);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void handleUniversalQr(Context context, String str) {
        Lx1jI.rjljd6i(context, str);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void init(Application application, String str) {
        PhoenixManagerImpl.INSTANCE.init(application, str);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void launchPhoenixContainerActivity(Context context, String str, PhoenixLaunchAnalytics phoenixLaunchAnalytics) {
        PhoenixManagerImpl.INSTANCE.launchPhoenixContainerActivity(context, str, phoenixLaunchAnalytics);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void loadPage(String str, String str2, String str3, Bundle bundle, String str4, boolean z10, Context context) {
        H5InternalDeeplinkHandler.loadPageFromH5Manager(context, str, str2, str3, bundle, str4, z10);
    }

    public void performAIDListBatchRequest(Context context, String[] strArr) {
        net.one97.paytm.h5.provider.RFQ3AA8.fk0tr(context, strArr);
    }

    @Override // net.one97.paytm.deeplink.UjGBKKw.MY3jR
    public void performBatchRequest(Context context) {
        net.one97.paytm.h5.provider.RFQ3AA8.oyaOvpOs();
        net.one97.paytm.h5.provider.RFQ3AA8.z3luKc(context);
        net.one97.paytm.h5.provider.RFQ3AA8.d3penA("First Trigger", "Batch API", "Mini App - Batch API", net.one97.paytm.h5.provider.RFQ3AA8.oyaOvpOs());
    }
}
