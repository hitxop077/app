package com.paytm.android.chat.usecase.channel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GU39Hcg implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH zDWsfFRp;

    public GU39Hcg(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
    }

    public static W7Cnq5 eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.data.MY3jR mY3jR, com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR mY3jR2) {
        return new W7Cnq5(rfq3aa8, mY3jR, mY3jR2);
    }

    public static GU39Hcg eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3) {
        return new GU39Hcg(jqavh, jqavh2, jqavh3);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.data.MY3jR) this.eLbhX59K.get(), (com.paytm.android.chat.data.repository.datastores.sharedPreference.MY3jR) this.zDWsfFRp.get());
    }
}
