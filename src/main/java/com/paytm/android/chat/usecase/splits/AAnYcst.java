package com.paytm.android.chat.usecase.splits;

import X9.JQAVH;
import X9.N1vNRFSd;
import kotlinx.coroutines.UjGBKKw;
import p126e3.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH zDWsfFRp;

    public AAnYcst(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static MY3jR eLbhX59K(com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, LNd998w lNd998w, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, UjGBKKw ujGBKKw) {
        return new MY3jR(mY3jR, lNd998w, rfq3aa8, ujGBKKw);
    }

    public static AAnYcst eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        return new AAnYcst(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.aXYSYCVY.get(), (LNd998w) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.RFQ3AA8) this.zDWsfFRp.get(), (UjGBKKw) this.ivfTYNl.get());
    }
}
