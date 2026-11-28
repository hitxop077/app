package com.paytm.android.receivemoney.viewmodel;

import O3.RFQ3AA8;
import X9.JQAVH;
import X9.N1vNRFSd;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final JQAVH zDWsfFRp;

    public MY3jR(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
    }

    public static VPDReceiveMoney eLbhX59K(RFQ3AA8 rfq3aa8, com.paytm.android.pd.common.manager.utility.MY3jR mY3jR, G3.MY3jR mY3jR2, UjGBKKw ujGBKKw, UjGBKKw ujGBKKw2) {
        return new VPDReceiveMoney(rfq3aa8, mY3jR, mY3jR2, ujGBKKw, ujGBKKw2);
    }

    public static MY3jR eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        return new MY3jR(jqavh, jqavh2, jqavh3, jqavh4, jqavh5);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPDReceiveMoney get() {
        return eLbhX59K((RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.pd.common.manager.utility.MY3jR) this.eLbhX59K.get(), (G3.MY3jR) this.zDWsfFRp.get(), (UjGBKKw) this.ivfTYNl.get(), (UjGBKKw) this.osx7Pl0E.get());
    }
}
