package androidx.lifecycle;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class DrXCNOo9 {
    public final Handler aXYSYCVY;
    public MY3jR eLbhX59K;
    public final PGzD6265 eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Runnable {
        public boolean gmzPK;
        public final PGzD6265 njNibPNp;
        public final VI3TfJlk.MY3jR vo5p9AUA;

        public MY3jR(PGzD6265 registry, VI3TfJlk.MY3jR event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.njNibPNp = registry;
            this.vo5p9AUA = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.gmzPK) {
                return;
            }
            this.njNibPNp.rjljd6i(this.vo5p9AUA);
            this.gmzPK = true;
        }
    }

    public DrXCNOo9(RkdvoZ provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.eszJ2B0a = new PGzD6265(provider);
        this.aXYSYCVY = new Handler(Looper.getMainLooper());
    }

    public void aXYSYCVY() {
        osx7Pl0E(VI3TfJlk.MY3jR.ON_START);
    }

    public void eLbhX59K() {
        osx7Pl0E(VI3TfJlk.MY3jR.ON_CREATE);
    }

    public VI3TfJlk eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public void ivfTYNl() {
        osx7Pl0E(VI3TfJlk.MY3jR.ON_START);
    }

    public final void osx7Pl0E(VI3TfJlk.MY3jR mY3jR) {
        MY3jR mY3jR2 = this.eLbhX59K;
        if (mY3jR2 != null) {
            mY3jR2.run();
        }
        MY3jR mY3jR3 = new MY3jR(this.eszJ2B0a, mY3jR);
        this.eLbhX59K = mY3jR3;
        this.aXYSYCVY.postAtFrontOfQueue(mY3jR3);
    }

    public void zDWsfFRp() {
        osx7Pl0E(VI3TfJlk.MY3jR.ON_STOP);
        osx7Pl0E(VI3TfJlk.MY3jR.ON_DESTROY);
    }
}
