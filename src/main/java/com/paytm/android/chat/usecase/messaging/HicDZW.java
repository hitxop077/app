package com.paytm.android.chat.usecase.messaging;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class HicDZW implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public HicDZW(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static GU39Hcg eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8) {
        return new GU39Hcg(rfq3aa8);
    }

    public static HicDZW eszJ2B0a(X9.JQAVH jqavh) {
        return new HicDZW(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public GU39Hcg get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get());
    }
}
