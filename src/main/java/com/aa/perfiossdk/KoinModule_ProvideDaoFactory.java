package com.aa.perfiossdk;

import X9.HicDZW;
import android.content.Context;
import com.aa.db.dao.AnumatiTransactionsDao;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KoinModule_ProvideDaoFactory implements X9.N1vNRFSd {
    private final p134eb.MY3jR appContextProvider;
    private final KoinModule module;

    public KoinModule_ProvideDaoFactory(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        this.module = koinModule;
        this.appContextProvider = mY3jR;
    }

    public static KoinModule_ProvideDaoFactory create(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        return new KoinModule_ProvideDaoFactory(koinModule, mY3jR);
    }

    public static AnumatiTransactionsDao provideDao(KoinModule koinModule, Context context) {
        return (AnumatiTransactionsDao) HicDZW.ivfTYNl(koinModule.provideDao(context));
    }

    @Override // p134eb.MY3jR
    public AnumatiTransactionsDao get() {
        return provideDao(this.module, (Context) this.appContextProvider.get());
    }
}
