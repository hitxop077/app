package com.appsflyer.internal;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public interface AFd1xSDK {

    /* JADX INFO: compiled from: Obfuscated */
    public interface AFa1ySDK {
        void onConfigurationChanged(boolean z10);
    }

    void getCurrencyIso4217Code();

    void getMediationNetwork(AFa1ySDK aFa1ySDK);

    void getRevenue();

    void getRevenue(Throwable th2, String str);
}
