package p269io.reactivex.rxjava3.internal.observers;

import Qa.VI3TfJlk;
import Ra.RFQ3AA8;
import Ta.LNd998w;
import Ta.MY3jR;
import Ua.AAnYcst;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd extends AtomicReference implements VI3TfJlk, RFQ3AA8 {
    private static final long serialVersionUID = -7251123623727029452L;
    final MY3jR onComplete;
    final LNd998w onError;
    final LNd998w onNext;
    final LNd998w onSubscribe;

    public N1vNRFSd(LNd998w lNd998w, LNd998w lNd998w2, MY3jR mY3jR, LNd998w lNd998w3) {
        this.onNext = lNd998w;
        this.onError = lNd998w2;
        this.onComplete = mY3jR;
        this.onSubscribe = lNd998w3;
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        AAnYcst.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != Va.MY3jR.osx7Pl0E;
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return get() == AAnYcst.DISPOSED;
    }

    @Override // Qa.VI3TfJlk
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(AAnYcst.DISPOSED);
        try {
            this.onComplete.run();
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            Za.MY3jR.mTWLV(th2);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onError(Throwable th2) {
        if (isDisposed()) {
            Za.MY3jR.mTWLV(th2);
            return;
        }
        lazySet(AAnYcst.DISPOSED);
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            Sa.AAnYcst.aXYSYCVY(th3);
            Za.MY3jR.mTWLV(new Sa.MY3jR(th2, th3));
        }
    }

    @Override // Qa.VI3TfJlk
    public void onNext(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(obj);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            ((RFQ3AA8) get()).dispose();
            onError(th2);
        }
    }

    @Override // Qa.VI3TfJlk
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (AAnYcst.setOnce(this, rfq3aa8)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                rfq3aa8.dispose();
                onError(th2);
            }
        }
    }
}
