package p257ib;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.MkXy0K3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ItX6BnZf extends RFQ3AA8 implements MkXy0K3 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater zYD7SXW6 = AtomicIntegerFieldUpdater.newUpdater(ItX6BnZf.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;
    public final long gmzPK;

    public ItX6BnZf(long j10, ItX6BnZf itX6BnZf, int i10) {
        super(itX6BnZf);
        this.gmzPK = j10;
        this.cleanedAndPointers$volatile = i10 << 16;
    }

    public abstract int jAM6dcNA();

    public final boolean mTWLV() {
        return zYD7SXW6.addAndGet(this, -65536) == jAM6dcNA() && !q1ORKN();
    }

    public final boolean n84TFkA9() {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = zYD7SXW6;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 == jAM6dcNA() && !q1ORKN()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 65536 + i10));
        return true;
    }

    public final void oyaOvpOs() {
        if (zYD7SXW6.incrementAndGet(this) == jAM6dcNA()) {
            uYRSwDm();
        }
    }

    @Override // p257ib.RFQ3AA8
    public boolean qLLw0g() {
        return zYD7SXW6.get(this) == jAM6dcNA() && !q1ORKN();
    }

    public abstract void rtsRj(int i10, Throwable th2, CoroutineContext coroutineContext);
}
