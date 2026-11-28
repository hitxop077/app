package De;

import android.app.Application;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements X9.N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public AAnYcst(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static Application eLbhX59K(MY3jR mY3jR) {
        return (Application) X9.HicDZW.ivfTYNl(mY3jR.eszJ2B0a());
    }

    public static AAnYcst eszJ2B0a(MY3jR mY3jR) {
        return new AAnYcst(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
