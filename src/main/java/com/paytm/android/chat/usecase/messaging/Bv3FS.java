package com.paytm.android.chat.usecase.messaging;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Bv3FS implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public Bv3FS(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static Lx1jI eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        return new Lx1jI(rfq3aa8);
    }

    public static Bv3FS eszJ2B0a(X9.JQAVH jqavh) {
        return new Bv3FS(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Lx1jI get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get());
    }
}
