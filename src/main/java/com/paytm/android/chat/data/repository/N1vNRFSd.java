package com.paytm.android.chat.data.repository;

import X9.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final JQAVH zDWsfFRp;

    public N1vNRFSd(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
    }

    public static LNd998w eLbhX59K(com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd n1vNRFSd, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR2) {
        return new LNd998w(rfq3aa8, n1vNRFSd, mY3jR, aAnYcst, mY3jR2);
    }

    public static N1vNRFSd eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        return new N1vNRFSd(jqavh, jqavh2, jqavh3, jqavh4, jqavh5);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.datastores.remote.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.data.repository.datastores.local.N1vNRFSd) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.AAnYcst) this.ivfTYNl.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.osx7Pl0E.get());
    }
}
