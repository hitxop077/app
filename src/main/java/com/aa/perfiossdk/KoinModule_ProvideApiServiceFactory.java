package com.aa.perfiossdk;

import X9.HicDZW;
import com.aa.service_api.ServiceAPI;
import retrofit2.EY5bX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KoinModule_ProvideApiServiceFactory implements X9.N1vNRFSd {
    private final KoinModule module;
    private final p134eb.MY3jR retrofitProvider;

    public KoinModule_ProvideApiServiceFactory(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        this.module = koinModule;
        this.retrofitProvider = mY3jR;
    }

    public static KoinModule_ProvideApiServiceFactory create(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        return new KoinModule_ProvideApiServiceFactory(koinModule, mY3jR);
    }

    public static ServiceAPI provideApiService(KoinModule koinModule, EY5bX eY5bX) {
        return (ServiceAPI) HicDZW.ivfTYNl(koinModule.provideApiService(eY5bX));
    }

    @Override // p134eb.MY3jR
    public ServiceAPI get() {
        return provideApiService(this.module, (EY5bX) this.retrofitProvider.get());
    }
}
