package su;

import Qa.Bv3FS;
import Qa.VI3TfJlk;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class XbU7b extends Bv3FS {
    public final Bv3FS njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements VI3TfJlk {
        public final VI3TfJlk njNibPNp;

        public MY3jR(VI3TfJlk vI3TfJlk) {
            this.njNibPNp = vI3TfJlk;
        }

        @Override // Qa.VI3TfJlk
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void onNext(ZKBAd zKBAd) {
            this.njNibPNp.onNext(N1vNRFSd.aXYSYCVY(zKBAd));
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            this.njNibPNp.onComplete();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            try {
                this.njNibPNp.onNext(N1vNRFSd.eszJ2B0a(th2));
                this.njNibPNp.onComplete();
            } catch (Throwable th3) {
                try {
                    this.njNibPNp.onError(th3);
                } catch (Throwable th4) {
                    Sa.AAnYcst.aXYSYCVY(th4);
                    Za.MY3jR.mTWLV(new Sa.MY3jR(th3, th4));
                }
            }
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
            this.njNibPNp.onSubscribe(rfq3aa8);
        }
    }

    public XbU7b(Bv3FS bv3FS) {
        this.njNibPNp = bv3FS;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        this.njNibPNp.eszJ2B0a(new MY3jR(vI3TfJlk));
    }
}
