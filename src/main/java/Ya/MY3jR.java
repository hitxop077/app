package Ya;

import java.util.concurrent.atomic.AtomicInteger;
import p269io.reactivex.rxjava3.operators.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends AtomicInteger implements RFQ3AA8 {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // ju.RFQ3AA8
    public abstract /* synthetic */ void cancel();

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public abstract /* synthetic */ void clear();

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public abstract /* synthetic */ boolean isEmpty();

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p269io.reactivex.rxjava3.operators.N1vNRFSd
    public abstract /* synthetic */ Object poll() throws Throwable;

    @Override // ju.RFQ3AA8
    public abstract /* synthetic */ void request(long j10);

    @Override // p269io.reactivex.rxjava3.operators.AAnYcst
    public abstract /* synthetic */ int requestFusion(int i10);

    public final boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
