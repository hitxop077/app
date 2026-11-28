package p064c0;

import X9.HicDZW;
import X9.N1vNRFSd;
import com.google.firebase.perf.config.RemoteConfigManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b implements N1vNRFSd {
    public final MY3jR aXYSYCVY;

    public XbU7b(MY3jR mY3jR) {
        this.aXYSYCVY = mY3jR;
    }

    public static RemoteConfigManager eLbhX59K(MY3jR mY3jR) {
        return (RemoteConfigManager) HicDZW.eLbhX59K(mY3jR.ivfTYNl(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static XbU7b eszJ2B0a(MY3jR mY3jR) {
        return new XbU7b(mY3jR);
    }

    @Override // p134eb.MY3jR
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public RemoteConfigManager get() {
        return eLbhX59K(this.aXYSYCVY);
    }
}
