package com.paytm.android.chat.usecase.messaging;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public RFQ3AA8(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static AAnYcst eLbhX59K(com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.MY3jR mY3jR) {
        return new AAnYcst(aAnYcst, mY3jR);
    }

    public static RFQ3AA8 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new RFQ3AA8(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((com.paytm.android.chat.AAnYcst) this.aXYSYCVY.get(), (com.paytm.android.chat.data.MY3jR) this.eLbhX59K.get());
    }
}
