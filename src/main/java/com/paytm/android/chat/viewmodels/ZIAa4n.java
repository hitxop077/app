package com.paytm.android.chat.viewmodels;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ZIAa4n implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH dUI84;
    public final X9.JQAVH eLbhX59K;
    public final X9.JQAVH ivfTYNl;
    public final X9.JQAVH osx7Pl0E;
    public final X9.JQAVH zDWsfFRp;

    public ZIAa4n(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
        this.zDWsfFRp = jqavh3;
        this.ivfTYNl = jqavh4;
        this.osx7Pl0E = jqavh5;
        this.dUI84 = jqavh6;
    }

    public static VPCContactSelectionVM eLbhX59K(com.paytm.android.chat.data.repository.RFQ3AA8 rfq3aa8, com.paytm.android.chat.contact.GU39Hcg gU39Hcg, com.paytm.android.chat.data.MY3jR mY3jR, com.paytm.android.chat.AAnYcst aAnYcst, kotlinx.coroutines.UjGBKKw ujGBKKw, R2.N1vNRFSd n1vNRFSd) {
        return new VPCContactSelectionVM(rfq3aa8, gU39Hcg, mY3jR, aAnYcst, ujGBKKw, n1vNRFSd);
    }

    public static ZIAa4n eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2, X9.JQAVH jqavh3, X9.JQAVH jqavh4, X9.JQAVH jqavh5, X9.JQAVH jqavh6) {
        return new ZIAa4n(jqavh, jqavh2, jqavh3, jqavh4, jqavh5, jqavh6);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPCContactSelectionVM get() {
        return eLbhX59K((com.paytm.android.chat.data.repository.RFQ3AA8) this.aXYSYCVY.get(), (com.paytm.android.chat.contact.GU39Hcg) this.eLbhX59K.get(), (com.paytm.android.chat.data.MY3jR) this.zDWsfFRp.get(), (com.paytm.android.chat.AAnYcst) this.ivfTYNl.get(), (kotlinx.coroutines.UjGBKKw) this.osx7Pl0E.get(), (R2.N1vNRFSd) this.dUI84.get());
    }
}
