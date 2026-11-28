package com.paytm.android.chat.usecase.prefetch;

import X9.JQAVH;
import X9.N1vNRFSd;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH zDWsfFRp;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static AAnYcst eLbhX59K(com.paytm.android.chat.managers.channel.N1vNRFSd n1vNRFSd, com.paytm.android.chat.managers.messaging.RFQ3AA8 rfq3aa8, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR, UjGBKKw ujGBKKw) {
        return new AAnYcst(n1vNRFSd, rfq3aa8, mY3jR, ujGBKKw);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K((com.paytm.android.chat.managers.channel.N1vNRFSd) this.aXYSYCVY.get(), (com.paytm.android.chat.managers.messaging.RFQ3AA8) this.eLbhX59K.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.zDWsfFRp.get(), (UjGBKKw) this.ivfTYNl.get());
    }
}
