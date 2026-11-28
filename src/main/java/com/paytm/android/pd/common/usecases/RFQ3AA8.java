package com.paytm.android.pd.common.usecases;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public RFQ3AA8(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static AAnYcst eLbhX59K(com.paytm.android.pd.common.repo.MY3jR mY3jR) {
        return new AAnYcst(mY3jR);
    }

    public static RFQ3AA8 eszJ2B0a(X9.JQAVH jqavh) {
        return new RFQ3AA8(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((com.paytm.android.pd.common.repo.MY3jR) this.aXYSYCVY.get());
    }
}
