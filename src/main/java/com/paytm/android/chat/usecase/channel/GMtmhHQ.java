package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH zDWsfFRp;

    public GMtmhHQ(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
    }

    public static ItX6BnZf eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.MY3jR mY3jR, com.paytm.android.chat.AAnYcst aAnYcst, com.paytm.android.chat.usecase.messaging.MY3jR mY3jR2) {
        return new ItX6BnZf(rfq3aa8, mY3jR, aAnYcst, mY3jR2);
    }

    public static GMtmhHQ eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4) {
        return new GMtmhHQ(jqavh, jqavh2, jqavh3, jqavh4);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public ItX6BnZf get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.data.MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.AAnYcst) this.zDWsfFRp.get(), (com.paytm.android.chat.usecase.messaging.MY3jR) this.ivfTYNl.get());
    }
}
