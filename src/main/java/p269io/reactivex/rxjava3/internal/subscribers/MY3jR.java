package p269io.reactivex.rxjava3.internal.subscribers;

import Qa.GU39Hcg;
import Ta.LNd998w;
import Ya.AAnYcst;
import java.util.concurrent.atomic.AtomicReference;
import ju.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR extends AtomicReference implements GU39Hcg, RFQ3AA8, Ra.RFQ3AA8 {
    private static final long serialVersionUID = -7251123623727029452L;
    final Ta.MY3jR onComplete;
    final LNd998w onError;
    final LNd998w onNext;
    final LNd998w onSubscribe;

    public MY3jR(LNd998w lNd998w, LNd998w lNd998w2, Ta.MY3jR mY3jR, LNd998w lNd998w3) {
        this.onNext = lNd998w;
        this.onError = lNd998w2;
        this.onComplete = mY3jR;
        this.onSubscribe = lNd998w3;
    }

    @Override // ju.RFQ3AA8
    public void cancel() {
        AAnYcst.cancel(this);
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        cancel();
    }

    public boolean hasCustomOnError() {
        return this.onError != Va.MY3jR.osx7Pl0E;
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return get() == AAnYcst.CANCELLED;
    }

    @Override // ju.AAnYcst
    public void onComplete() {
        Object obj = get();
        AAnYcst aAnYcst = AAnYcst.CANCELLED;
        if (obj != aAnYcst) {
            lazySet(aAnYcst);
            try {
                this.onComplete.run();
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                Za.MY3jR.mTWLV(th2);
            }
        }
    }

    @Override // ju.AAnYcst
    public void onError(Throwable th2) {
        Object obj = get();
        AAnYcst aAnYcst = AAnYcst.CANCELLED;
        if (obj == aAnYcst) {
            Za.MY3jR.mTWLV(th2);
            return;
        }
        lazySet(aAnYcst);
        try {
            this.onError.accept(th2);
        } catch (Throwable th3) {
            Sa.AAnYcst.aXYSYCVY(th3);
            Za.MY3jR.mTWLV(new Sa.MY3jR(th2, th3));
        }
    }

    @Override // ju.AAnYcst
    public void onNext(Object obj) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(obj);
        } catch (Throwable th2) {
            Sa.AAnYcst.aXYSYCVY(th2);
            ((RFQ3AA8) get()).cancel();
            onError(th2);
        }
    }

    @Override // ju.AAnYcst
    public void onSubscribe(RFQ3AA8 rfq3aa8) {
        if (AAnYcst.setOnce(this, rfq3aa8)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th2) {
                Sa.AAnYcst.aXYSYCVY(th2);
                rfq3aa8.cancel();
                onError(th2);
            }
        }
    }

    @Override // ju.RFQ3AA8
    public void request(long j10) {
        ((RFQ3AA8) get()).request(j10);
    }
}
