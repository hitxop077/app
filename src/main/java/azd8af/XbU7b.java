package azd8af;

import androidx.lifecycle.LksRT6;
import androidx.lifecycle.RkdvoZ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b extends androidx.lifecycle.VI3TfJlk {
    public static final XbU7b aXYSYCVY = new XbU7b();
    public static final MY3jR eLbhX59K = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements RkdvoZ {
        @Override // androidx.lifecycle.RkdvoZ
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public XbU7b getLifecycle() {
            return XbU7b.aXYSYCVY;
        }
    }

    @Override // androidx.lifecycle.VI3TfJlk
    public androidx.lifecycle.VI3TfJlk.AAnYcst aXYSYCVY() {
        return androidx.lifecycle.VI3TfJlk.AAnYcst.RESUMED;
    }

    @Override // androidx.lifecycle.VI3TfJlk
    public void eszJ2B0a(LksRT6 lksRT6) {
        if (!(lksRT6 instanceof androidx.lifecycle.N1vNRFSd)) {
            throw new IllegalArgumentException((lksRT6 + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        androidx.lifecycle.N1vNRFSd n1vNRFSd = (androidx.lifecycle.N1vNRFSd) lksRT6;
        MY3jR mY3jR = eLbhX59K;
        n1vNRFSd.onCreate(mY3jR);
        n1vNRFSd.onStart(mY3jR);
        n1vNRFSd.onResume(mY3jR);
    }

    public String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // androidx.lifecycle.VI3TfJlk
    public void zDWsfFRp(LksRT6 lksRT6) {
    }
}
