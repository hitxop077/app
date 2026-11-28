package H3;

import com.paytm.android.pd.common.manager.remoteconfig.PDConfigStoreImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KeEzd6Yp implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public KeEzd6Yp(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static PDConfigStoreImpl eLbhX59K(O3.RFQ3AA8 rfq3aa8) {
        return new PDConfigStoreImpl(rfq3aa8);
    }

    public static KeEzd6Yp eszJ2B0a(X9.JQAVH jqavh) {
        return new KeEzd6Yp(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PDConfigStoreImpl get() {
        return eLbhX59K((O3.RFQ3AA8) this.aXYSYCVY.get());
    }
}
