package p269io.reactivex.rxjava3.internal.observers;

import Qa.AXWzg4r;
import Ta.LNd998w;
import Ua.AAnYcst;
import Va.MY3jR;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class RFQ3AA8 extends AtomicReference implements AXWzg4r, Ra.RFQ3AA8 {
    private static final long serialVersionUID = -7012088219455310787L;
    final LNd998w onError;
    final LNd998w onSuccess;

    public RFQ3AA8(LNd998w lNd998w, LNd998w lNd998w2) {
        this.onSuccess = lNd998w;
        this.onError = lNd998w2;
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        AAnYcst.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != MY3jR.osx7Pl0E;
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return get() == AAnYcst.DISPOSED;
    }

    @Override // Qa.AXWzg4r
    public void onError(Throwable th2) {
        lazySet(AAnYcst.DISPOSED);
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            Sa.AAnYcst.aXYSYCVY(th3);
            Za.MY3jR.mTWLV(new Sa.MY3jR(th2, th3));
        }
    }

    @Override // Qa.AXWzg4r
    public void onSubscribe(Ra.RFQ3AA8 rfq3aa8) {
        AAnYcst.setOnce(this, rfq3aa8);
    }

    @Override // Qa.AXWzg4r
    public void onSuccess(Object obj) {
        lazySet(AAnYcst.DISPOSED);
        try {
            this.onSuccess.accept(obj);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            Za.MY3jR.mTWLV(th2);
        }
    }
}
