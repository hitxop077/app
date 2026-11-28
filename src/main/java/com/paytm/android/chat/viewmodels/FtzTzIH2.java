package com.paytm.android.chat.viewmodels;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FtzTzIH2 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public FtzTzIH2(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static VPCFullScreenVM eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.AAnYcst aAnYcst) {
        return new VPCFullScreenVM(rfq3aa8, aAnYcst);
    }

    public static FtzTzIH2 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new FtzTzIH2(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPCFullScreenVM get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.AAnYcst) this.eLbhX59K.get());
    }
}
