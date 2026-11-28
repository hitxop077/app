package net.one97.paytm.moneytransfer.sprint.bioauth;

import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AliKj1I implements X9.N1vNRFSd {
    public final X9.JQAVH aXYSYCVY;

    public AliKj1I(X9.JQAVH jqavh) {
        this.aXYSYCVY = jqavh;
    }

    public static PGzD6265 eLbhX59K(Context context) {
        return new PGzD6265(context);
    }

    public static AliKj1I eszJ2B0a(X9.JQAVH jqavh) {
        return new AliKj1I(jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public PGzD6265 get() {
        return eLbhX59K((Context) this.aXYSYCVY.get());
    }
}
