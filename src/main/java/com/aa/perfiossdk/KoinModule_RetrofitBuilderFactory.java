package com.aa.perfiossdk;

import X9.HicDZW;
import android.app.Application;
import retrofit2.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KoinModule_RetrofitBuilderFactory implements X9.N1vNRFSd {
    private final p134eb.MY3jR androidApplicationProvider;
    private final KoinModule module;

    public KoinModule_RetrofitBuilderFactory(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        this.module = koinModule;
        this.androidApplicationProvider = mY3jR;
    }

    public static KoinModule_RetrofitBuilderFactory create(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        return new KoinModule_RetrofitBuilderFactory(koinModule, mY3jR);
    }

    public static EY5bX retrofitBuilder(KoinModule koinModule, Application application) {
        return (EY5bX) HicDZW.ivfTYNl(koinModule.retrofitBuilder(application));
    }

    @Override // p134eb.MY3jR
    public EY5bX get() {
        return retrofitBuilder(this.module, (Application) this.androidApplicationProvider.get());
    }
}
