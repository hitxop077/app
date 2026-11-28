package com.paytm.android.pd.scanner.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public IMpOqqn(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static RkdvoZ eLbhX59K(H3.MY3jR mY3jR, O3.RFQ3AA8 rfq3aa8, com.paytm.android.pd.common.manager.utility.MY3jR mY3jR2) {
        return new RkdvoZ(mY3jR, rfq3aa8, mY3jR2);
    }

    public static IMpOqqn eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new IMpOqqn(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RkdvoZ get() {
        return eLbhX59K((H3.MY3jR) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get(), (com.paytm.android.pd.common.manager.utility.MY3jR) this.zDWsfFRp.get());
    }
}
