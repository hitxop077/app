package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class BgOcqi implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public BgOcqi(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
    }

    public static CWlPQz9u eLbhX59K(com.paytm.android.chat.managers.connectivity.HicDZW hicDZW, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR2, kotlinx.coroutines.UjGBKKw ujGBKKw) {
        return new CWlPQz9u(hicDZW, rfq3aa8, mY3jR, mY3jR2, ujGBKKw);
    }

    public static BgOcqi eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5) {
        return new BgOcqi(jqavh, jqavh2, jqavh3, jqavh4, jqavh5);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public CWlPQz9u get() {
        return eLbhX59K((com.paytm.android.chat.managers.connectivity.HicDZW) this.aXYSYCVY.get(), (com.paytm.android.chat.data.repository.RFQ3AA8) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.ivfTYNl.get(), (kotlinx.coroutines.UjGBKKw) this.osx7Pl0E.get());
    }
}
