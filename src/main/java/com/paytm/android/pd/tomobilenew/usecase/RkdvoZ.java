package com.paytm.android.pd.tomobilenew.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public RkdvoZ(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static LksRT6 eLbhX59K(O3.RFQ3AA8 rfq3aa8, com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR mY3jR, AfGFIA afGFIA) {
        return new LksRT6(rfq3aa8, mY3jR, afGFIA);
    }

    public static RkdvoZ eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new RkdvoZ(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LksRT6 get() {
        return eLbhX59K((O3.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR) this.eLbhX59K.get(), (AfGFIA) this.zDWsfFRp.get());
    }
}
