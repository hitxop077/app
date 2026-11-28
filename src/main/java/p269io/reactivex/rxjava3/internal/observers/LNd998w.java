package p269io.reactivex.rxjava3.internal.observers;

import Qa.VI3TfJlk;
import Za.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class LNd998w extends AAnYcst {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final VI3TfJlk downstream;
    protected Object value;

    public LNd998w(VI3TfJlk vI3TfJlk) {
        this.downstream = vI3TfJlk;
    }

    @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.N1vNRFSd
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(Object obj) {
        int i10 = get();
        if ((i10 & 54) != 0) {
            return;
        }
        VI3TfJlk vI3TfJlk = this.downstream;
        if (i10 == 8) {
            this.value = obj;
            lazySet(16);
            vI3TfJlk.onNext(null);
        } else {
            lazySet(2);
            vI3TfJlk.onNext(obj);
        }
        if (get() != 4) {
            vI3TfJlk.onComplete();
        }
    }

    @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, Ra.RFQ3AA8
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th2) {
        if ((get() & 54) != 0) {
            MY3jR.mTWLV(th2);
        } else {
            lazySet(2);
            this.downstream.onError(th2);
        }
    }

    @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, Ra.RFQ3AA8
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.N1vNRFSd
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.N1vNRFSd
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.value;
        this.value = null;
        lazySet(32);
        return obj;
    }

    @Override // p269io.reactivex.rxjava3.internal.observers.AAnYcst, p269io.reactivex.rxjava3.operators.AAnYcst
    public final int requestFusion(int i10) {
        if ((i10 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
