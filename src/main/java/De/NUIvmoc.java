package De;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NUIvmoc implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public NUIvmoc(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8 eLbhX59K(Context context) {
        return (net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8) X9.HicDZW.ivfTYNl(XbU7b.osx7Pl0E(context));
    }

    public static NUIvmoc eszJ2B0a(X9.JQAVH jqavh) {
        return new NUIvmoc(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public net.one97.paytm.moneytransfer.eas_revamp.repository.RFQ3AA8 get() {
        return eLbhX59K((Context) this.aXYSYCVY.get());
    }
}
