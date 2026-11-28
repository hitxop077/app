package com.aa.cryptography.repository;

import X9.N1vNRFSd;
import com.aa.service_api.ServiceAPI;
import p134eb.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CryptographyRepo_Factory implements N1vNRFSd {
    private final MY3jR serviceAPIProvider;

    public CryptographyRepo_Factory(MY3jR mY3jR) {
        this.serviceAPIProvider = mY3jR;
    }

    public static CryptographyRepo_Factory create(MY3jR mY3jR) {
        return new CryptographyRepo_Factory(mY3jR);
    }

    public static CryptographyRepo newInstance(ServiceAPI serviceAPI) {
        return new CryptographyRepo(serviceAPI);
    }

    @Override // p134eb.MY3jR
    public CryptographyRepo get() {
        return newInstance((ServiceAPI) this.serviceAPIProvider.get());
    }
}
