package p064c0;

import X9.HicDZW;
import X9.N1vNRFSd;
import p183g.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 implements N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public RFQ3AA8(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static W7Cnq5 eLbhX59K(MY3jR mY3jR) {
        return (W7Cnq5) HicDZW.eLbhX59K(mY3jR.aXYSYCVY(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static RFQ3AA8 eszJ2B0a(MY3jR mY3jR) {
        return new RFQ3AA8(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public W7Cnq5 get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
