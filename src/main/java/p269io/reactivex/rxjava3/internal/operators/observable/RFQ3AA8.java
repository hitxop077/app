package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.Gyx10a;
import Qa.U080F;
import Qa.VI3TfJlk;
import Ta.LNd998w;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends p269io.reactivex.rxjava3.internal.operators.observable.MY3jR {
    public final TimeUnit gmzPK;
    public final long vo5p9AUA;
    public final LNd998w xINpNt2d;
    public final Gyx10a zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements VI3TfJlk, Ra.RFQ3AA8 {
        public boolean dNE3s;
        public Ra.RFQ3AA8 fdmP9GD;
        public final TimeUnit gmzPK;
        public final VI3TfJlk njNibPNp;
        public volatile long pz7TsV;
        public final long vo5p9AUA;
        public MY3jR vskcqLTQ;
        public final LNd998w xINpNt2d;
        public final Gyx10a.AAnYcst zYD7SXW6;

        public AAnYcst(VI3TfJlk vI3TfJlk, long j10, TimeUnit timeUnit, Gyx10a.AAnYcst aAnYcst, LNd998w lNd998w) {
            this.njNibPNp = vI3TfJlk;
            this.vo5p9AUA = j10;
            this.gmzPK = timeUnit;
            this.zYD7SXW6 = aAnYcst;
            this.xINpNt2d = lNd998w;
        }

        public void aXYSYCVY(long j10, Object obj, MY3jR mY3jR) {
            if (j10 == this.pz7TsV) {
                this.njNibPNp.onNext(obj);
                mY3jR.dispose();
            }
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.fdmP9GD.dispose();
            this.zYD7SXW6.dispose();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.zYD7SXW6.isDisposed();
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            if (this.dNE3s) {
                return;
            }
            this.dNE3s = true;
            MY3jR mY3jR = this.vskcqLTQ;
            if (mY3jR != null) {
                mY3jR.dispose();
            }
            if (mY3jR != null) {
                mY3jR.run();
            }
            this.njNibPNp.onComplete();
            this.zYD7SXW6.dispose();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            if (this.dNE3s) {
                Za.MY3jR.mTWLV(th2);
                return;
            }
            MY3jR mY3jR = this.vskcqLTQ;
            if (mY3jR != null) {
                mY3jR.dispose();
            }
            this.dNE3s = true;
            this.njNibPNp.onError(th2);
            this.zYD7SXW6.dispose();
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.dNE3s) {
                return;
            }
            long j10 = this.pz7TsV + 1;
            this.pz7TsV = j10;
            MY3jR mY3jR = this.vskcqLTQ;
            if (mY3jR != null) {
                mY3jR.dispose();
            }
            LNd998w lNd998w = this.xINpNt2d;
            if (lNd998w != null && mY3jR != null) {
                try {
                    lNd998w.accept(this.vskcqLTQ.value);
                } catch (Throwable th2) {
                    Sa.AAnYcst.aXYSYCVY(th2);
                    this.fdmP9GD.dispose();
                    this.njNibPNp.onError(th2);
                    this.dNE3s = true;
                }
            }
            MY3jR mY3jR2 = new MY3jR(obj, j10, this);
            this.vskcqLTQ = mY3jR2;
            mY3jR2.setResource(this.zYD7SXW6.zDWsfFRp(mY3jR2, this.vo5p9AUA, this.gmzPK));
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
            if (Ua.AAnYcst.validate(this.fdmP9GD, rfq3aa8)) {
                this.fdmP9GD = rfq3aa8;
                this.njNibPNp.onSubscribe(this);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements Runnable, Ra.RFQ3AA8 {
        private static final long serialVersionUID = 6812032969491025141L;
        final long idx;
        final AtomicBoolean once = new AtomicBoolean();
        final AAnYcst parent;
        final Object value;

        public MY3jR(Object obj, long j10, AAnYcst aAnYcst) {
            this.value = obj;
            this.idx = j10;
            this.parent = aAnYcst;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            Ua.AAnYcst.dispose(this);
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return get() == Ua.AAnYcst.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.once.compareAndSet(false, true)) {
                this.parent.aXYSYCVY(this.idx, this.value, this);
            }
        }

        public void setResource(Ra.RFQ3AA8 rfq3aa8) {
            Ua.AAnYcst.replace(this, rfq3aa8);
        }
    }

    public RFQ3AA8(U080F u080f, long j10, TimeUnit timeUnit, Gyx10a gyx10a, LNd998w lNd998w) {
        super(u080f);
        this.vo5p9AUA = j10;
        this.gmzPK = timeUnit;
        this.zYD7SXW6 = gyx10a;
        this.xINpNt2d = lNd998w;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        this.njNibPNp.eszJ2B0a(new AAnYcst(new p269io.reactivex.rxjava3.observers.AAnYcst(vI3TfJlk), this.vo5p9AUA, this.gmzPK, this.zYD7SXW6.eLbhX59K(), this.xINpNt2d));
    }
}
