package com.paytm.android.chat.usecase.eventflux;

import X9.JQAVH;
import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH dUI84;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH oZ7qYn;
    public final JQAVH osx7Pl0E;
    public final JQAVH rjljd6i;
    public final JQAVH zDWsfFRp;
    public final JQAVH zPJpxWz;

    public XbU7b(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7, JQAVH jqavh8, JQAVH jqavh9) {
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

    public static N1vNRFSd eLbhX59K(com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.MY3jR mY3jR, R2.N1vNRFSd n1vNRFSd, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, p126e3.LNd998w lNd998w, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2, p097d3.MY3jR mY3jR3, UjGBKKw ujGBKKw, Context context) {
        return new N1vNRFSd(aAnYcst, mY3jR, n1vNRFSd, rfq3aa8, lNd998w, mY3jR2, mY3jR3, ujGBKKw, context);
    }

    public static XbU7b eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7, JQAVH jqavh8, JQAVH jqavh9) {
        return new XbU7b(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7, jqavh8, jqavh9);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd get() {
        return eLbhX59K((com.paytm.android.chat.AAnYcst) this.aXYSYCVY.get(), (com.paytm.android.chat.data.MY3jR) this.eLbhX59K.get(), (R2.N1vNRFSd) this.zDWsfFRp.get(), (com.paytm.android.chat.data.repository.RFQ3AA8) this.ivfTYNl.get(), (p126e3.LNd998w) this.osx7Pl0E.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.dUI84.get(), (p097d3.MY3jR) this.oZ7qYn.get(), (UjGBKKw) this.rjljd6i.get(), (Context) this.zPJpxWz.get());
    }
}
