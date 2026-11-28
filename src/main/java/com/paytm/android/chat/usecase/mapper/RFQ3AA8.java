package com.paytm.android.chat.usecase.mapper;

import X9.JQAVH;
import X9.N1vNRFSd;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static AAnYcst eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, UjGBKKw ujGBKKw) {
        return new AAnYcst(rfq3aa8, ujGBKKw);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2) {
        return new RFQ3AA8(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (UjGBKKw) this.eLbhX59K.get());
    }
}
