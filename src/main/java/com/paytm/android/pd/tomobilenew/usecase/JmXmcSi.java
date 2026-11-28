package com.paytm.android.pd.tomobilenew.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public JmXmcSi(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static AXWzg4r eLbhX59K(com.paytm.android.pd.common.repo.MY3jR mY3jR, com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR mY3jR2, AfGFIA afGFIA) {
        return new AXWzg4r(mY3jR, mY3jR2, afGFIA);
    }

    public static JmXmcSi eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new JmXmcSi(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AXWzg4r get() {
        return eLbhX59K((com.paytm.android.pd.common.repo.MY3jR) this.aXYSYCVY.get(), (com.paytm.android.pd.tomobilenew.reminders.usecase.MY3jR) this.eLbhX59K.get(), (AfGFIA) this.zDWsfFRp.get());
    }
}
