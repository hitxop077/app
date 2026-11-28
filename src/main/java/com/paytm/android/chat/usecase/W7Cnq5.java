package com.paytm.android.chat.usecase;

import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH oZ7qYn;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public W7Cnq5(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
        this.oZ7qYn = jqavh7;
    }

    public static XbU7b eLbhX59K(Context context, com.paytm.android.chat.data.MY3jR mY3jR, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2, com.paytm.android.chat.AAnYcst aAnYcst, p126e3.LNd998w lNd998w, R2.N1vNRFSd n1vNRFSd, UjGBKKw ujGBKKw) {
        return new XbU7b(context, mY3jR, mY3jR2, aAnYcst, lNd998w, n1vNRFSd, ujGBKKw);
    }

    public static W7Cnq5 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        return new W7Cnq5(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public XbU7b get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (com.paytm.android.chat.data.MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.AAnYcst) this.ivfTYNl.get(), (p126e3.LNd998w) this.osx7Pl0E.get(), (R2.N1vNRFSd) this.dUI84.get(), (UjGBKKw) this.oZ7qYn.get());
    }
}
