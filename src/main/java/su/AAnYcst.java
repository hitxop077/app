package su;

import Qa.Bv3FS;
import Qa.VI3TfJlk;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class AAnYcst extends Bv3FS {
    public final retrofit2.LNd998w njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ra.RFQ3AA8, retrofit2.XbU7b {
        public volatile boolean gmzPK;
        public final retrofit2.LNd998w njNibPNp;
        public final VI3TfJlk vo5p9AUA;
        public boolean zYD7SXW6 = false;

        public MY3jR(retrofit2.LNd998w lNd998w, VI3TfJlk vI3TfJlk) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = vI3TfJlk;
        }

        @Override // retrofit2.XbU7b
        public void aXYSYCVY(retrofit2.LNd998w lNd998w, Throwable th2) {
            if (lNd998w.isCanceled()) {
                return;
            }
            try {
                this.vo5p9AUA.onError(th2);
            } catch (Throwable th3) {
                Sa.AAnYcst.aXYSYCVY(th3);
                Za.MY3jR.mTWLV(new Sa.MY3jR(th2, th3));
            }
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.gmzPK = true;
            this.njNibPNp.cancel();
        }

        @Override // retrofit2.XbU7b
        public void eLbhX59K(retrofit2.LNd998w lNd998w, ZKBAd zKBAd) {
            if (this.gmzPK) {
                return;
            }
            try {
                this.vo5p9AUA.onNext(zKBAd);
                if (this.gmzPK) {
                    return;
                }
                this.zYD7SXW6 = true;
                this.vo5p9AUA.onComplete();
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                if (this.zYD7SXW6) {
                    Za.MY3jR.mTWLV(th2);
                    return;
                }
                if (this.gmzPK) {
                    return;
                }
                try {
                    this.vo5p9AUA.onError(th2);
                } catch (Throwable th3) {
                    Sa.AAnYcst.aXYSYCVY(th3);
                    Za.MY3jR.mTWLV(new Sa.MY3jR(th2, th3));
                }
            }
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.gmzPK;
        }
    }

    public AAnYcst(retrofit2.LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        retrofit2.LNd998w lNd998wClone = this.njNibPNp.clone();
        MY3jR mY3jR = new MY3jR(lNd998wClone, vI3TfJlk);
        vI3TfJlk.onSubscribe(mY3jR);
        if (mY3jR.isDisposed()) {
            return;
        }
        lNd998wClone.zlPyDfl(mY3jR);
    }
}
