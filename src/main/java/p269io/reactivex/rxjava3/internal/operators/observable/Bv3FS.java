package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.Gyx10a;
import Qa.U080F;
import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS extends p269io.reactivex.rxjava3.internal.operators.observable.MY3jR {
    public final Gyx10a vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements Runnable {
        public final MY3jR njNibPNp;

        public AAnYcst(MY3jR mY3jR) {
            this.njNibPNp = mY3jR;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bv3FS.this.njNibPNp.eszJ2B0a(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends AtomicReference implements VI3TfJlk, RFQ3AA8 {
        private static final long serialVersionUID = 8094547886072529208L;
        final VI3TfJlk downstream;
        final AtomicReference<RFQ3AA8> upstream = new AtomicReference<>();

        public MY3jR(VI3TfJlk vI3TfJlk) {
            this.downstream = vI3TfJlk;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            Ua.AAnYcst.dispose(this.upstream);
            Ua.AAnYcst.dispose(this);
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return Ua.AAnYcst.isDisposed((RFQ3AA8) get());
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            this.downstream.onComplete();
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            this.downstream.onError(th2);
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            this.downstream.onNext(obj);
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            Ua.AAnYcst.setOnce(this.upstream, rfq3aa8);
        }

        public void setDisposable(RFQ3AA8 rfq3aa8) {
            Ua.AAnYcst.setOnce(this, rfq3aa8);
        }
    }

    public Bv3FS(U080F u080f, Gyx10a gyx10a) {
        super(u080f);
        this.vo5p9AUA = gyx10a;
    }

    @Override // Qa.Bv3FS
    public void rtsRj(VI3TfJlk vI3TfJlk) {
        MY3jR mY3jR = new MY3jR(vI3TfJlk);
        vI3TfJlk.onSubscribe(mY3jR);
        mY3jR.setDisposable(this.vo5p9AUA.zDWsfFRp(new AAnYcst(mY3jR)));
    }
}
