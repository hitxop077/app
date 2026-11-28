package com.paytm.android.pd.common.repo;

import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH osx7Pl0E;
    public final JQAVH zDWsfFRp;

    public LNd998w(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
    }

    public static RFQ3AA8 eLbhX59K(Context context, com.paytm.android.pd.common.network.MY3jR mY3jR, P3.MY3jR mY3jR2, UjGBKKw ujGBKKw, O3.RFQ3AA8 rfq3aa8) {
        return new RFQ3AA8(context, mY3jR, mY3jR2, ujGBKKw, rfq3aa8);
    }

    public static LNd998w eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5) {
        return new LNd998w(jqavh, jqavh2, jqavh3, jqavh4, jqavh5);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RFQ3AA8 get() {
        return eLbhX59K((Context) this.aXYSYCVY.get(), (com.paytm.android.pd.common.network.MY3jR) this.eLbhX59K.get(), (P3.MY3jR) this.zDWsfFRp.get(), (UjGBKKw) this.ivfTYNl.get(), (O3.RFQ3AA8) this.osx7Pl0E.get());
    }
}
