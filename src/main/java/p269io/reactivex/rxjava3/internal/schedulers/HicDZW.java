package p269io.reactivex.rxjava3.internal.schedulers;

import Za.MY3jR;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class HicDZW extends MY3jR implements Callable {
    private static final long serialVersionUID = 1811839108042568751L;

    public HicDZW(Runnable runnable, boolean z10) {
        super(runnable, z10);
    }

    @Override // p269io.reactivex.rxjava3.internal.schedulers.MY3jR
    public /* bridge */ /* synthetic */ Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override // p269io.reactivex.rxjava3.internal.schedulers.MY3jR, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // java.util.concurrent.Callable
    public Void call() {
        this.runner = Thread.currentThread();
        try {
            try {
                this.runnable.run();
                return null;
            } finally {
                lazySet(MY3jR.FINISHED);
                this.runner = null;
            }
        } catch (Throwable th2) {
            MY3jR.mTWLV(th2);
            throw th2;
        }
    }
}
