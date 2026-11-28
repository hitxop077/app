package com.paytm.android.chat.data;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class DuA2vx implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH oZ7qYn;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH rjljd6i;
    public final X9.JQAVH zDWsfFRp;
    public final X9.JQAVH zPJpxWz;

    public DuA2vx(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7, X9.JQAVH jqavh8, X9.JQAVH jqavh9) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
        this.oZ7qYn = jqavh7;
        this.rjljd6i = jqavh8;
        this.zPJpxWz = jqavh9;
    }

    public static MHwrO eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.managers.connectivity.HicDZW hicDZW, com.paytm.android.chat.usecase.channel.UvR31Td uvR31Td, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, MY3jR mY3jR2, com.paytm.android.chat.managers.syncing.MY3jR mY3jR3, com.paytm.android.chat.usecase.channel.Gyx10a gyx10a, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR4, kotlinx.coroutines.UjGBKKw ujGBKKw) {
        return new MHwrO(rfq3aa8, hicDZW, uvR31Td, mY3jR, mY3jR2, mY3jR3, gyx10a, mY3jR4, ujGBKKw);
    }

    public static DuA2vx eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7, X9.JQAVH jqavh8, X9.JQAVH jqavh9) {
        return new DuA2vx(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7, jqavh8, jqavh9);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MHwrO get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.managers.connectivity.HicDZW) this.eLbhX59K.get(), (com.paytm.android.chat.usecase.channel.UvR31Td) this.zDWsfFRp.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.ivfTYNl.get(), (MY3jR) this.osx7Pl0E.get(), (com.paytm.android.chat.managers.syncing.MY3jR) this.dUI84.get(), (com.paytm.android.chat.usecase.channel.Gyx10a) this.oZ7qYn.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.rjljd6i.get(), (kotlinx.coroutines.UjGBKKw) this.zPJpxWz.get());
    }
}
