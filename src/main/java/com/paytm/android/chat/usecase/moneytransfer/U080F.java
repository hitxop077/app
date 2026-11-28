package com.paytm.android.chat.usecase.moneytransfer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class U080F implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public U080F(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static SFMiYa eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        return new SFMiYa(rfq3aa8);
    }

    public static U080F eszJ2B0a(X9.JQAVH jqavh) {
        return new U080F(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public SFMiYa get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get());
    }
}
