package com.paytm.android.pd.tomobilenew.viewmodels;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;
    public final X9.JQAVH eLbhX59K;

    public VVpVRy(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        this.aXYSYCVY = jqavh;
        this.eLbhX59K = jqavh2;
    }

    public static VPDNewRecentsContainer eLbhX59K(H3.MY3jR mY3jR, O3.RFQ3AA8 rfq3aa8) {
        return new VPDNewRecentsContainer(mY3jR, rfq3aa8);
    }

    public static VVpVRy eszJ2B0a(X9.JQAVH jqavh, X9.JQAVH jqavh2) {
        return new VVpVRy(jqavh, jqavh2);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public VPDNewRecentsContainer get() {
        return eLbhX59K((H3.MY3jR) this.aXYSYCVY.get(), (O3.RFQ3AA8) this.eLbhX59K.get());
    }
}
