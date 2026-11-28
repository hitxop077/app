package De;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LksRT6 implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public LksRT6(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR eLbhX59K(Context context) {
        return (net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR) X9.HicDZW.ivfTYNl(XbU7b.uTIfLNK0(context));
    }

    public static LksRT6 eszJ2B0a(X9.JQAVH jqavh) {
        return new LksRT6(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public net.one97.paytm.moneytransfer.eas_revamp.repository.MY3jR get() {
        return eLbhX59K((Context) this.aXYSYCVY.get());
    }
}
