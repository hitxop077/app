package com.paytm.android.chat.usecase.moneytransfer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public XbU7b(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static N1vNRFSd eLbhX59K(com.paytm.android.chat.AAnYcst aAnYcst) {
        return new N1vNRFSd(aAnYcst);
    }

    public static XbU7b eszJ2B0a(X9.JQAVH jqavh) {
        return new XbU7b(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public N1vNRFSd get() {
        return eLbhX59K((com.paytm.android.chat.AAnYcst) this.aXYSYCVY.get());
    }
}
