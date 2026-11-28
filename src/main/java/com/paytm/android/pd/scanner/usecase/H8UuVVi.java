package com.paytm.android.pd.scanner.usecase;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class H8UuVVi implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public H8UuVVi(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static XR9Xco eLbhX59K(H3.MY3jR mY3jR, O3.RFQ3AA8 rfq3aa8) {
        return new XR9Xco(mY3jR, rfq3aa8);
    }

    public static H8UuVVi eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new H8UuVVi(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public XR9Xco get() {
        return eLbhX59K((H3.MY3jR) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get());
    }
}
