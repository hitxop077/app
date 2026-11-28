package com.paytm.android.chat.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public RFQ3AA8(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static AAnYcst eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        return new AAnYcst(rfq3aa8);
    }

    public static RFQ3AA8 eszJ2B0a(X9.JQAVH jqavh) {
        return new RFQ3AA8(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get());
    }
}
