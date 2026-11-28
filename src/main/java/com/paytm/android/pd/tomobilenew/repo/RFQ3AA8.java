package com.paytm.android.pd.tomobilenew.repo;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public RFQ3AA8(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static AAnYcst eLbhX59K(Context context, O3.RFQ3AA8 rfq3aa8, H3.MY3jR mY3jR) {
        return new AAnYcst(context, rfq3aa8, mY3jR);
    }

    public static RFQ3AA8 eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get(), (H3.MY3jR) this.zDWsfFRp.get());
    }
}
