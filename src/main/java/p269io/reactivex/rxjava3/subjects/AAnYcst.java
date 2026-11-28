package p269io.reactivex.rxjava3.subjects;

import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import androidx.camera.view.H8UuVVi;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p269io.reactivex.rxjava3.internal.util.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AAnYcst extends LNd998w {
    public static final MY3jR[] gmzPK = new MY3jR[0];
    public static final MY3jR[] zYD7SXW6 = new MY3jR[0];
    public final AtomicReference njNibPNp = new AtomicReference(zYD7SXW6);
    public Throwable vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicBoolean implements RFQ3AA8 {
        private static final long serialVersionUID = 3562861878281475070L;
        final VI3TfJlk downstream;
        final AAnYcst parent;

        public MY3jR(VI3TfJlk vI3TfJlk, AAnYcst aAnYcst) {
            this.downstream = vI3TfJlk;
            this.parent = aAnYcst;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.parent.c1pvtY(this);
            }
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return get();
        }

        public void onComplete() {
            if (get()) {
                return;
            }
            this.downstream.onComplete();
        }

        public void onError(Throwable th2) {
            if (get()) {
                Za.MY3jR.mTWLV(th2);
            } else {
                this.downstream.onError(th2);
            }
        }

        public void onNext(Object obj) {
            if (get()) {
                return;
            }
            this.downstream.onNext(obj);
        }
    }

    public static AAnYcst sMxPLer() {
        return new AAnYcst();
    }

    public boolean bsO5Vo(MY3jR mY3jR) {
        MY3jR[] mY3jRArr;
        MY3jR[] mY3jRArr2;
        do {
            mY3jRArr = (MY3jR[]) this.njNibPNp.get();
            if (mY3jRArr == gmzPK) {
                return false;
            }
            int length = mY3jRArr.length;
            mY3jRArr2 = new MY3jR[length + 1];
            System.arraycopy(mY3jRArr, 0, mY3jRArr2, 0, length);
            mY3jRArr2[length] = mY3jR;
        } while (!H8UuVVi.eszJ2B0a(this.njNibPNp, mY3jRArr, mY3jRArr2));
        return true;
    }

    public void c1pvtY(MY3jR mY3jR) {
        MY3jR[] mY3jRArr;
        MY3jR[] mY3jRArr2;
        do {
            mY3jRArr = (MY3jR[]) this.njNibPNp.get();
            if (mY3jRArr == gmzPK || mY3jRArr == zYD7SXW6) {
                return;
            }
            int length = mY3jRArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (mY3jRArr[i10] == mY3jR) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                mY3jRArr2 = zYD7SXW6;
            } else {
                MY3jR[] mY3jRArr3 = new MY3jR[length - 1];
                System.arraycopy(mY3jRArr, 0, mY3jRArr3, 0, i10);
                System.arraycopy(mY3jRArr, i10 + 1, mY3jRArr3, i10, (length - i10) - 1);
                mY3jRArr2 = mY3jRArr3;
            }
        } while (!H8UuVVi.eszJ2B0a(this.njNibPNp, mY3jRArr, mY3jRArr2));
    }

    @Override // Qa.VI3TfJlk
    public void onComplete() {
        Object obj = this.njNibPNp.get();
        Object obj2 = gmzPK;
        if (obj == obj2) {
            return;
        }
        for (MY3jR mY3jR : (MY3jR[]) this.njNibPNp.getAndSet(obj2)) {
            mY3jR.onComplete();
        }
    }

    @Override // Qa.VI3TfJlk
    public void onError(Throwable th2) {
        N1vNRFSd.eLbhX59K(th2, "onError called with a null Throwable.");
        Object obj = this.njNibPNp.get();
        Object obj2 = gmzPK;
        if (obj == obj2) {
            Za.MY3jR.mTWLV(th2);
            return;
        }
        this.vo5p9AUA = th2;
        for (MY3jR mY3jR : (MY3jR[]) this.njNibPNp.getAndSet(obj2)) {
            mY3jR.onError(th2);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onNext(Object obj) {
        N1vNRFSd.eLbhX59K(obj, "onNext called with a null value.");
        for (MY3jR mY3jR : (MY3jR[]) this.njNibPNp.get()) {
            mY3jR.onNext(obj);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (this.njNibPNp.get() == gmzPK) {
            rfq3aa8.dispose();
        }
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        MY3jR mY3jR = new MY3jR(vI3TfJlk, this);
        vI3TfJlk.onSubscribe(mY3jR);
        if (bsO5Vo(mY3jR)) {
            if (mY3jR.isDisposed()) {
                c1pvtY(mY3jR);
            }
        } else {
            Throwable th2 = this.vo5p9AUA;
            if (th2 != null) {
                vI3TfJlk.onError(th2);
            } else {
                vI3TfJlk.onComplete();
            }
        }
    }
}
