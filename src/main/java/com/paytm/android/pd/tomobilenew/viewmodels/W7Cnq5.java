package com.paytm.android.pd.tomobilenew.viewmodels;

import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public W7Cnq5(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static VPDContactStore eLbhX59K(com.paytm.android.pd.common.manager.utility.MY3jR mY3jR, com.paytm.android.pd.tomobile.managers.contacts.AAnYcst aAnYcst, UjGBKKw ujGBKKw) {
        return new VPDContactStore(mY3jR, aAnYcst, ujGBKKw);
    }

    public static W7Cnq5 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new W7Cnq5(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPDContactStore get() {
        return eLbhX59K((com.paytm.android.pd.common.manager.utility.MY3jR) this.aXYSYCVY.get(), (com.paytm.android.pd.tomobile.managers.contacts.AAnYcst) this.eLbhX59K.get(), (UjGBKKw) this.zDWsfFRp.get());
    }
}
