package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class SiyNFU extends HTDmd {
    public static final /* synthetic */ AtomicIntegerFieldUpdater vskcqLTQ = AtomicIntegerFieldUpdater.newUpdater(SiyNFU.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;
    public IJQvNt fdmP9GD;
    public final Thread xINpNt2d = Thread.currentThread();

    @Override // kotlinx.coroutines.HTDmd
    public void bsO5Vo(Throwable th2) {
        int i10;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vskcqLTQ;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 1 || i10 == 2 || i10 == 3) {
                    return;
                }
                mK94T(i10);
                throw new KotlinNothingValueException();
            }
        } while (!vskcqLTQ.compareAndSet(this, i10, 2));
        this.xINpNt2d.interrupt();
        vskcqLTQ.set(this, 3);
    }

    public final void c1pvtY() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vskcqLTQ;
        while (true) {
            int i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        mK94T(i10);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (vskcqLTQ.compareAndSet(this, i10, 1)) {
                IJQvNt iJQvNt = this.fdmP9GD;
                if (iJQvNt != null) {
                    iJQvNt.dispose();
                    return;
                }
                return;
            }
        }
    }

    public final void eTQUrp(IDClkQ0 iDClkQ0) {
        int i10;
        this.fdmP9GD = HUx1xD.rJCQt16(iDClkQ0, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = vskcqLTQ;
        do {
            i10 = atomicIntegerFieldUpdater.get(this);
            if (i10 != 0) {
                if (i10 == 2 || i10 == 3) {
                    return;
                }
                mK94T(i10);
                throw new KotlinNothingValueException();
            }
        } while (!vskcqLTQ.compareAndSet(this, i10, 0));
    }

    public final Void mK94T(int i10) {
        throw new IllegalStateException(("Illegal state " + i10).toString());
    }

    @Override // kotlinx.coroutines.HTDmd
    public boolean n84TFkA9() {
        return true;
    }
}
