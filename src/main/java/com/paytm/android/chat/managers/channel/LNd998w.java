package com.paytm.android.chat.managers.channel;

import X9.JQAVH;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH dUI84;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH oZ7qYn;
    public final JQAVH osx7Pl0E;
    public final JQAVH zDWsfFRp;

    public LNd998w(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
        this.oZ7qYn = jqavh7;
    }

    public static AAnYcst eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, S2.MY3jR mY3jR, com.paytm.android.chat.managers.connectivity.LNd998w lNd998w, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2) {
        return new AAnYcst(rfq3aa8, mY3jR, lNd998w, ujGBKKw, ujGBKKw2, aAnYcst, mY3jR2);
    }

    public static LNd998w eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7) {
        return new LNd998w(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (S2.MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.managers.connectivity.LNd998w) this.zDWsfFRp.get(), (UjGBKKw) this.ivfTYNl.get(), (UjGBKKw) this.osx7Pl0E.get(), (com.paytm.android.chat.AAnYcst) this.dUI84.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.oZ7qYn.get());
    }
}
