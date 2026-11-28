package p269io.reactivex.rxjava3.internal.operators.observable;

import Qa.AXWzg4r;
import Qa.NUIvmoc;
import Qa.U080F;
import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import Ua.AAnYcst;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Lx1jI extends NUIvmoc {
    public final Object aXYSYCVY;
    public final U080F eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements VI3TfJlk, RFQ3AA8 {
        public RFQ3AA8 gmzPK;
        public final AXWzg4r njNibPNp;
        public final Object vo5p9AUA;
        public boolean xINpNt2d;
        public Object zYD7SXW6;

        public MY3jR(AXWzg4r aXWzg4r, Object obj) {
            this.njNibPNp = aXWzg4r;
            this.vo5p9AUA = obj;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            this.gmzPK.dispose();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.gmzPK.isDisposed();
        }

        @Override // Qa.VI3TfJlk
        public void onComplete() {
            if (this.xINpNt2d) {
                return;
            }
            this.xINpNt2d = true;
            Object obj = this.zYD7SXW6;
            this.zYD7SXW6 = null;
            if (obj == null) {
                obj = this.vo5p9AUA;
            }
            if (obj != null) {
                this.njNibPNp.onSuccess(obj);
            } else {
                this.njNibPNp.onError(new NoSuchElementException());
            }
        }

        @Override // Qa.VI3TfJlk
        public void onError(Throwable th2) {
            if (this.xINpNt2d) {
                Za.MY3jR.mTWLV(th2);
            } else {
                this.xINpNt2d = true;
                this.njNibPNp.onError(th2);
            }
        }

        @Override // Qa.VI3TfJlk
        public void onNext(Object obj) {
            if (this.xINpNt2d) {
                return;
            }
            if (this.zYD7SXW6 == null) {
                this.zYD7SXW6 = obj;
                return;
            }
            this.xINpNt2d = true;
            this.gmzPK.dispose();
            this.njNibPNp.onError(new IllegalArgumentException("Sequence contains more than one element!"));
        }

        @Override // Qa.VI3TfJlk
        public void onSubscribe(RFQ3AA8 rfq3aa8) {
            if (AAnYcst.validate(this.gmzPK, rfq3aa8)) {
                this.gmzPK = rfq3aa8;
                this.njNibPNp.onSubscribe(this);
            }
        }
    }

    public Lx1jI(U080F u080f, Object obj) {
        this.eszJ2B0a = u080f;
        this.aXYSYCVY = obj;
    }

    @Override // Qa.NUIvmoc
    public void dUI84(AXWzg4r aXWzg4r) {
        this.eszJ2B0a.eszJ2B0a(new MY3jR(aXWzg4r, this.aXYSYCVY));
    }
}
