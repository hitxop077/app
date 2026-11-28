package p064c0;

import Q.AAnYcst;
import X9.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements X9.N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public N1vNRFSd(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static AAnYcst eLbhX59K(MY3jR mY3jR) {
        return (AAnYcst) HicDZW.eLbhX59K(mY3jR.zDWsfFRp(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static N1vNRFSd eszJ2B0a(MY3jR mY3jR) {
        return new N1vNRFSd(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public AAnYcst get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
