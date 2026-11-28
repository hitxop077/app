package com.paytm.android.pd.tomobilenew.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Qq2TyU2J implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public Qq2TyU2J(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static EY5bX eLbhX59K(com.paytm.android.pd.common.repo.MY3jR mY3jR, com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5 w7Cnq5) {
        return new EY5bX(mY3jR, w7Cnq5);
    }

    public static Qq2TyU2J eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new Qq2TyU2J(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public EY5bX get() {
        return eLbhX59K((com.paytm.android.pd.common.repo.MY3jR) this.aXYSYCVY.get(), (com.paytm.android.pd.tomobilenew.reminders.usecase.W7Cnq5) this.eLbhX59K.get());
    }
}
