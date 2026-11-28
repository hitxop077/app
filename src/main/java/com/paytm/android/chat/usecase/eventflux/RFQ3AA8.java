package com.paytm.android.chat.usecase.eventflux;

import X9.JQAVH;
import android.content.Context;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements X9.N1vNRFSd {
    public final JQAVH aXYSYCVY;
    public final JQAVH dUI84;
    public final JQAVH eLbhX59K;
    public final JQAVH ivfTYNl;
    public final JQAVH oZ7qYn;
    public final JQAVH osx7Pl0E;
    public final JQAVH rjljd6i;
    public final JQAVH zDWsfFRp;

    public RFQ3AA8(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7, JQAVH jqavh8) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
        this.oZ7qYn = jqavh7;
        this.rjljd6i = jqavh8;
    }

    public static NewPublishEventUseCaseImpl eLbhX59K(R2.N1vNRFSd n1vNRFSd, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.data.MY3jR mY3jR, Context context, p097d3.MY3jR mY3jR2, UjGBKKw ujGBKKw, com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR3) {
        return new NewPublishEventUseCaseImpl(n1vNRFSd, aAnYcst, mY3jR, context, mY3jR2, ujGBKKw, rfq3aa8, mY3jR3);
    }

    public static RFQ3AA8 eszJ2B0a(JQAVH jqavh, JQAVH jqavh2, JQAVH jqavh3, JQAVH jqavh4, JQAVH jqavh5, JQAVH jqavh6, JQAVH jqavh7, JQAVH jqavh8) {
        return new RFQ3AA8(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7, jqavh8);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public NewPublishEventUseCaseImpl get() {
        return eLbhX59K((R2.N1vNRFSd) this.aXYSYCVY.get(), (com.paytm.android.chat.AAnYcst) this.eLbhX59K.get(), (com.paytm.android.chat.data.MY3jR) this.zDWsfFRp.get(), (Context) this.ivfTYNl.get(), (p097d3.MY3jR) this.osx7Pl0E.get(), (UjGBKKw) this.dUI84.get(), (com.paytm.android.chat.data.repository.RFQ3AA8) this.oZ7qYn.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.rjljd6i.get());
    }
}
