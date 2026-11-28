package su;

import Qa.Bv3FS;
import Qa.VI3TfJlk;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class MY3jR extends Bv3FS {
    public final Bv3FS njNibPNp;

    /* JADX INFO: renamed from: su.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2250MY3jR implements VI3TfJlk {
        public final VI3TfJlk njNibPNp;
        public boolean vo5p9AUA;

        public C2250MY3jR(VI3TfJlk vI3TfJlk) {
            this.njNibPNp = vI3TfJlk;
        }

        @Override // Qa.VI3TfJlk
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onNext(ZKBAd zKBAd) {
            if (zKBAd.zDWsfFRp()) {
                this.njNibPNp.onNext(zKBAd.eszJ2B0a());
                return;
            }
            this.vo5p9AUA = true;
            LNd998w lNd998w = new LNd998w(zKBAd);
            try {
                this.njNibPNp.onError(lNd998w);
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                Za.MY3jR.mTWLV(new Sa.MY3jR(lNd998w, th2));
            }
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            if (this.vo5p9AUA) {
                return;
            }
            this.njNibPNp.onComplete();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            if (!this.vo5p9AUA) {
                this.njNibPNp.onError(th2);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th2);
            Za.MY3jR.mTWLV(assertionError);
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
            this.njNibPNp.onSubscribe(rfq3aa8);
        }
    }

    public MY3jR(Bv3FS bv3FS) {
        this.njNibPNp = bv3FS;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        this.njNibPNp.eszJ2B0a(new C2250MY3jR(vI3TfJlk));
    }
}
