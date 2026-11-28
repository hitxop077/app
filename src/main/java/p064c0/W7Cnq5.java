package p064c0;

import X9.HicDZW;
import X9.N1vNRFSd;
import com.google.firebase.perf.session.SessionManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public W7Cnq5(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static SessionManager eLbhX59K(MY3jR mY3jR) {
        return (SessionManager) HicDZW.eLbhX59K(mY3jR.osx7Pl0E(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static W7Cnq5 eszJ2B0a(MY3jR mY3jR) {
        return new W7Cnq5(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public SessionManager get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
