package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class QLaNltKD implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH oZ7qYn;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public QLaNltKD(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
        this.oZ7qYn = jqavh7;
    }

    public static O0DWnU eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, S2.MY3jR mY3jR, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2, com.paytm.android.chat.data.MY3jR mY3jR3, Qq2TyU2J qq2TyU2J, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR4, R2.N1vNRFSd n1vNRFSd) {
        return new O0DWnU(rfq3aa8, mY3jR, mY3jR2, mY3jR3, qq2TyU2J, mY3jR4, n1vNRFSd);
    }

    public static QLaNltKD eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6, X9.JQAVH jqavh7) {
        return new QLaNltKD(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6, jqavh7);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public O0DWnU get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (S2.MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.data.MY3jR) this.ivfTYNl.get(), (Qq2TyU2J) this.osx7Pl0E.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.dUI84.get(), (R2.N1vNRFSd) this.oZ7qYn.get());
    }
}
