package com.aa.perfiossdk;

import X9.HicDZW;
import android.content.Context;
import com.aa.db.AnumatiDatabase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class KoinModule_ProvideRoomDbFactory implements X9.N1vNRFSd {
    private final p134eb.MY3jR appContextProvider;
    private final KoinModule module;

    public KoinModule_ProvideRoomDbFactory(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        this.module = koinModule;
        this.appContextProvider = mY3jR;
    }

    public static KoinModule_ProvideRoomDbFactory create(KoinModule koinModule, p134eb.MY3jR mY3jR) {
        return new KoinModule_ProvideRoomDbFactory(koinModule, mY3jR);
    }

    public static AnumatiDatabase provideRoomDb(KoinModule koinModule, Context context) {
        return (AnumatiDatabase) HicDZW.ivfTYNl(koinModule.provideRoomDb(context));
    }

    @Override // p134eb.MY3jR
    public AnumatiDatabase get() {
        return provideRoomDb(this.module, (Context) this.appContextProvider.get());
    }
}
