package com.paytm.android.chat.usecase.moneytransfer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class NUIvmoc implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public NUIvmoc(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static Gyx10a eLbhX59K(com.paytm.android.chat.AAnYcst aAnYcst, R2.N1vNRFSd n1vNRFSd) {
        return new Gyx10a(aAnYcst, n1vNRFSd);
    }

    public static NUIvmoc eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new NUIvmoc(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Gyx10a get() {
        return eLbhX59K((com.paytm.android.chat.AAnYcst) this.aXYSYCVY.get(), (R2.N1vNRFSd) this.eLbhX59K.get());
    }
}
