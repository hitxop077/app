package Cp;

import X9.HicDZW;
import X9.JQAVH;
import X9.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final MY3jR aXYSYCVY;
    public final JQAVH eLbhX59K;

    public RFQ3AA8(MY3jR mY3jR, JQAVH jqavh) {
        this.aXYSYCVY = mY3jR;
        this.eLbhX59K = jqavh;
    }

    public static Dp.AAnYcst eLbhX59K(MY3jR mY3jR, Dp.MY3jR mY3jR2) {
        return (Dp.AAnYcst) HicDZW.ivfTYNl(mY3jR.aXYSYCVY(mY3jR2));
    }

    public static RFQ3AA8 eszJ2B0a(MY3jR mY3jR, JQAVH jqavh) {
        return new RFQ3AA8(mY3jR, jqavh);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Dp.AAnYcst get() {
        return eLbhX59K(this.aXYSYCVY, (Dp.MY3jR) this.eLbhX59K.get());
    }
}
