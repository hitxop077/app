package com.paytm.android.pd.tomobilenew.reminders.usecase;

import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XR9Xco implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public XR9Xco(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static Jg4Z0Io9 eLbhX59K(com.paytm.android.pd.common.repo.MY3jR mY3jR, UjGBKKw ujGBKKw) {
        return new Jg4Z0Io9(mY3jR, ujGBKKw);
    }

    public static XR9Xco eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new XR9Xco(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Jg4Z0Io9 get() {
        return eLbhX59K((com.paytm.android.pd.common.repo.MY3jR) this.aXYSYCVY.get(), (UjGBKKw) this.eLbhX59K.get());
    }
}
