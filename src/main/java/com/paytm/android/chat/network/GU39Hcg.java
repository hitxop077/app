package com.paytm.android.chat.network;

import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public GU39Hcg(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
    }

    public static XbU7b eLbhX59K(Context context, UjGBKKw ujGBKKw, p126e3.LNd998w lNd998w, com.paytm.android.chat.managers.file.MY3jR mY3jR, com.paytm.android.chat.data.MY3jR mY3jR2, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR3) {
        return new XbU7b(context, ujGBKKw, lNd998w, mY3jR, mY3jR2, mY3jR3);
    }

    public static GU39Hcg eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6) {
        return new GU39Hcg(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public XbU7b get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (UjGBKKw) this.eLbhX59K.get(), (p126e3.LNd998w) this.zDWsfFRp.get(), (com.paytm.android.chat.managers.file.MY3jR) this.ivfTYNl.get(), (com.paytm.android.chat.data.MY3jR) this.osx7Pl0E.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.dUI84.get());
    }
}
