package com.paytm.android.chat.usecase;

import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public Jg4Z0Io9(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
    }

    public static JmXmcSi eLbhX59K(com.paytm.android.chat.usecase.messaging.MY3jR mY3jR, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2, com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd n1vNRFSd, com.paytm.android.chat.data.MY3jR mY3jR3, UjGBKKw ujGBKKw) {
        return new JmXmcSi(mY3jR, mY3jR2, n1vNRFSd, mY3jR3, ujGBKKw);
    }

    public static Jg4Z0Io9 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5) {
        return new Jg4Z0Io9(jqavh, jqavh2, jqavh3, jqavh4, jqavh5);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public JmXmcSi get() {
        return eLbhX59K((com.paytm.android.chat.usecase.messaging.MY3jR) this.aXYSYCVY.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd) this.zDWsfFRp.get(), (com.paytm.android.chat.data.MY3jR) this.ivfTYNl.get(), (UjGBKKw) this.osx7Pl0E.get());
    }
}
