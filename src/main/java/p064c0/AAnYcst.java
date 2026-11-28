package p064c0;

import X9.HicDZW;
import X9.N1vNRFSd;
import p004a0.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public AAnYcst(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static MY3jR eLbhX59K(MY3jR mY3jR) {
        return (MY3jR) HicDZW.eLbhX59K(mY3jR.eszJ2B0a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static AAnYcst eszJ2B0a(MY3jR mY3jR) {
        return new AAnYcst(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public MY3jR get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
