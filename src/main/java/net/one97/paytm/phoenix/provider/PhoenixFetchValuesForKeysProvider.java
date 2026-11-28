package net.one97.paytm.phoenix.provider;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PhoenixFetchValuesForKeysProvider implements FetchValuesForKeysProvider, Serializable {
    private String verticalName;

    public PhoenixFetchValuesForKeysProvider(String str) {
        this.verticalName = str;
    }

    public static /* synthetic */ void eszJ2B0a(FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback, String str, Object obj) {
        if (fetchValuesForKeysProviderCallback != null) {
            if (obj != null) {
                obj.toString();
            }
            fetchValuesForKeysProviderCallback.onResult(obj);
        }
    }

    @Override // net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider
    public void provideValuesForKeys(String str, final FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback) {
        final String str2 = "PhoenixFetchValuesForKeysPlugin";
        p624ud.RFQ3AA8.eszJ2B0a.eLbhX59K(this.verticalName, str, new p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8() { // from class: net.one97.paytm.phoenix.provider.Bv3FS
            @Override // p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8
            public final void onResult(Object obj) {
                PhoenixFetchValuesForKeysProvider.eszJ2B0a(fetchValuesForKeysProviderCallback, str2, obj);
            }
        });
    }
}
