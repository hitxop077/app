package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public VI3TfJlk(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static U080F eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, Qq2TyU2J qq2TyU2J, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR) {
        return new U080F(rfq3aa8, qq2TyU2J, mY3jR);
    }

    public static VI3TfJlk eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new VI3TfJlk(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public U080F get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (Qq2TyU2J) this.eLbhX59K.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.zDWsfFRp.get());
    }
}
