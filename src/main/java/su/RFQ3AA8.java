package su;

import Qa.Bv3FS;
import Qa.VI3TfJlk;
import retrofit2.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class RFQ3AA8 extends Bv3FS {
    public final retrofit2.LNd998w njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ra.RFQ3AA8 {
        public final retrofit2.LNd998w njNibPNp;
        public volatile boolean vo5p9AUA;

        public MY3jR(retrofit2.LNd998w lNd998w) {
            this.njNibPNp = lNd998w;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.vo5p9AUA = true;
            this.njNibPNp.cancel();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.vo5p9AUA;
        }
    }

    public RFQ3AA8(retrofit2.LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        retrofit2.LNd998w lNd998wClone = this.njNibPNp.clone();
        MY3jR mY3jR = new MY3jR(lNd998wClone);
        vI3TfJlk.onSubscribe(mY3jR);
        if (mY3jR.isDisposed()) {
            return;
        }
        boolean z10 = false;
        try {
            ZKBAd zKBAdExecute = lNd998wClone.execute();
            if (!mY3jR.isDisposed()) {
                vI3TfJlk.onNext(zKBAdExecute);
            }
            if (mY3jR.isDisposed()) {
                return;
            }
            try {
                vI3TfJlk.onComplete();
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                Sa.AAnYcst.aXYSYCVY(th);
                if (z10) {
                    Za.MY3jR.mTWLV(th);
                    return;
                }
                if (mY3jR.isDisposed()) {
                    return;
                }
                try {
                    vI3TfJlk.onError(th);
                } catch (Throwable th3) {
                    Sa.AAnYcst.aXYSYCVY(th3);
                    Za.MY3jR.mTWLV(new Sa.MY3jR(th, th3));
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
