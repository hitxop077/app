package com.paytmbank.paymentsBank;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider;
import net.one97.paytm.phoenix.provider.FetchValuesForKeysProviderCallback;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LNd998w implements FetchValuesForKeysProvider, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1938a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements SFMiYa.AAnYcst {
        public final /* synthetic */ FetchValuesForKeysProviderCallback eszJ2B0a;

        public MY3jR(FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback) {
            this.eszJ2B0a = fetchValuesForKeysProviderCallback;
        }

        @Override // com.paytmbank.paymentsBank.SFMiYa.AAnYcst
        public void onResult(Object obj) {
            FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback = this.eszJ2B0a;
            if (fetchValuesForKeysProviderCallback != null) {
                fetchValuesForKeysProviderCallback.onResult(obj);
            }
        }
    }

    public LNd998w(String verticalName) {
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        this.f1938a = verticalName;
    }

    @Override // net.one97.paytm.phoenix.provider.FetchValuesForKeysProvider
    public void provideValuesForKeys(String key, FetchValuesForKeysProviderCallback fetchValuesForKeysProviderCallback) {
        Intrinsics.checkNotNullParameter(key, "key");
        SFMiYa.eszJ2B0a.eszJ2B0a(this.f1938a, key, new MY3jR(fetchValuesForKeysProviderCallback));
    }
}
