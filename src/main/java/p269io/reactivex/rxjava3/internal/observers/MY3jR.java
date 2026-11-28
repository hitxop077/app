package p269io.reactivex.rxjava3.internal.observers;

import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import Ua.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR implements VI3TfJlk, p269io.reactivex.rxjava3.operators.MY3jR {
    public p269io.reactivex.rxjava3.operators.MY3jR gmzPK;
    public final VI3TfJlk njNibPNp;
    public RFQ3AA8 vo5p9AUA;
    public int xINpNt2d;
    public boolean zYD7SXW6;

    public MY3jR(VI3TfJlk vI3TfJlk) {
        this.njNibPNp = vI3TfJlk;
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public void clear() {
        this.gmzPK.clear();
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        this.vo5p9AUA.dispose();
    }

    public boolean eLbhX59K() {
        return true;
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return this.vo5p9AUA.isDisposed();
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public boolean isEmpty() {
        return this.gmzPK.isEmpty();
    }

    public final int ivfTYNl(int i10) {
        p269io.reactivex.rxjava3.operators.MY3jR mY3jR = this.gmzPK;
        if (mY3jR == null || (i10 & 4) != 0) {
            return 0;
        }
        int iRequestFusion = mY3jR.requestFusion(i10);
        if (iRequestFusion != 0) {
            this.xINpNt2d = iRequestFusion;
        }
        return iRequestFusion;
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // Qa.VI3TfJlk
    public void onComplete() {
        if (this.zYD7SXW6) {
            return;
        }
        this.zYD7SXW6 = true;
        this.njNibPNp.onComplete();
    }

    @Override // Qa.VI3TfJlk
    public void onError(Throwable th2) {
        if (this.zYD7SXW6) {
            Za.MY3jR.mTWLV(th2);
        } else {
            this.zYD7SXW6 = true;
            this.njNibPNp.onError(th2);
        }
    }

    @Override // Qa.VI3TfJlk
    public final void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (AAnYcst.validate(this.vo5p9AUA, rfq3aa8)) {
            this.vo5p9AUA = rfq3aa8;
            if (rfq3aa8 instanceof p269io.reactivex.rxjava3.operators.MY3jR) {
                this.gmzPK = (p269io.reactivex.rxjava3.operators.MY3jR) rfq3aa8;
            }
            if (eLbhX59K()) {
                this.njNibPNp.onSubscribe(this);
                aXYSYCVY();
            }
        }
    }

    public final void zDWsfFRp(Throwable th2) {
        Sa.AAnYcst.aXYSYCVY(th2);
        this.vo5p9AUA.dispose();
        onError(th2);
    }

    public void aXYSYCVY() {
    }
}
