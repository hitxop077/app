package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public N1vNRFSd(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static LNd998w eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR) {
        return new LNd998w(rfq3aa8, mY3jR);
    }

    public static N1vNRFSd eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new N1vNRFSd(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LNd998w get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.eLbhX59K.get());
    }
}
