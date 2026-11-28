package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class DrXCNOo9 extends p257ib.AliKj1I {
    public static final /* synthetic */ AtomicIntegerFieldUpdater xINpNt2d = AtomicIntegerFieldUpdater.newUpdater(DrXCNOo9.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public DrXCNOo9(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
    }

    public final Object bYzRfh() {
        if (fJF5ikJ()) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
        }
        Object objOZ7qYn = EfnyevO.oZ7qYn(yRhi0ouT());
        if (objOZ7qYn instanceof AliKj1I) {
            throw ((AliKj1I) objOZ7qYn).eszJ2B0a;
        }
        return objOZ7qYn;
    }

    public final boolean e0iijGfH() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = xINpNt2d;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!xINpNt2d.compareAndSet(this, 0, 2));
        return true;
    }

    @Override // p257ib.AliKj1I, kotlinx.coroutines.GJpNs6
    public void fIz14cTt(Object obj) {
        ixFdeR(obj);
    }

    public final boolean fJF5ikJ() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = xINpNt2d;
        do {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!xINpNt2d.compareAndSet(this, 0, 1));
        return true;
    }

    @Override // p257ib.AliKj1I, kotlinx.coroutines.MY3jR
    public void ixFdeR(Object obj) {
        if (e0iijGfH()) {
            return;
        }
        p257ib.JQAVH.aXYSYCVY(IntrinsicsKt.intercepted(this.zYD7SXW6), GMtmhHQ.eszJ2B0a(obj, this.zYD7SXW6));
    }
}
