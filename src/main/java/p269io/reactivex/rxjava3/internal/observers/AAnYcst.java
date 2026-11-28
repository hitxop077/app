package p269io.reactivex.rxjava3.internal.observers;

import java.util.concurrent.atomic.AtomicInteger;
import p269io.reactivex.rxjava3.operators.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AAnYcst extends AtomicInteger implements MY3jR {
    private static final long serialVersionUID = -1001730202384742097L;

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public abstract /* synthetic */ void clear();

    @Override // Ra.RFQ3AA8
    public abstract /* synthetic */ void dispose();

    @Override // Ra.RFQ3AA8
    public abstract /* synthetic */ boolean isDisposed();

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public abstract /* synthetic */ boolean isEmpty();

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public abstract /* synthetic */ Object poll() throws Throwable;

    @Override // p269io.reactivex.rxjava3.operators.AAnYcst
    public abstract /* synthetic */ int requestFusion(int i10);

    public final boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
