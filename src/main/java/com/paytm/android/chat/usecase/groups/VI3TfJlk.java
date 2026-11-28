package com.paytm.android.chat.usecase.groups;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public VI3TfJlk(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static U080F eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        return new U080F(rfq3aa8);
    }

    public static VI3TfJlk eszJ2B0a(X9.JQAVH jqavh) {
        return new VI3TfJlk(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public U080F get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get());
    }
}
