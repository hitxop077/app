package Gp;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;
import android.content.Context;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst implements N1vNRFSd {
    public final MY3jR aXYSYCVY;
    public final JQAVH eLbhX59K;

    public AAnYcst(MY3jR mY3jR, JQAVH jqavh) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = jqavh;
    }

    public static net.one97.paytm.v2.repo.LNd998w eLbhX59K(MY3jR mY3jR, Context context) {
        return (net.one97.paytm.v2.repo.LNd998w) HicDZW.ivfTYNl(mY3jR.eszJ2B0a(context));
    }

    public static AAnYcst eszJ2B0a(MY3jR mY3jR, JQAVH jqavh) {
        return new AAnYcst(mY3jR, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public net.one97.paytm.v2.repo.LNd998w get() {
        return eLbhX59K(this.aXYSYCVY, (Context) this.eLbhX59K.get());
    }
}
