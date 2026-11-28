package com.paytm.android.chat.di.modules;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements X9.N1vNRFSd {
    public final MY3jR aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public AAnYcst(MY3jR mY3jR, X9.JQAVH jqavh) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = jqavh;
    }

    public static p157f3.MY3jR eLbhX59K(MY3jR mY3jR, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        return (p157f3.MY3jR) X9.HicDZW.ivfTYNl(mY3jR.eszJ2B0a(rfq3aa8));
    }

    public static AAnYcst eszJ2B0a(MY3jR mY3jR, X9.JQAVH jqavh) {
        return new AAnYcst(mY3jR, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public p157f3.MY3jR get() {
        return eLbhX59K(this.aXYSYCVY, (com.paytm.android.chat.data.repository.RFQ3AA8) this.eLbhX59K.get());
    }
}
