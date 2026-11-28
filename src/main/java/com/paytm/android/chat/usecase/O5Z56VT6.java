package com.paytm.android.chat.usecase;

import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH zDWsfFRp;

    public O5Z56VT6(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static NUIvmoc eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, p126e3.LNd998w lNd998w, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, UjGBKKw ujGBKKw) {
        return new NUIvmoc(rfq3aa8, lNd998w, mY3jR, ujGBKKw);
    }

    public static O5Z56VT6 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        return new O5Z56VT6(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public NUIvmoc get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (p126e3.LNd998w) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get(), (UjGBKKw) this.ivfTYNl.get());
    }
}
