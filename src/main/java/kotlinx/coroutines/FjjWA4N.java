package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class FjjWA4N extends ZIAa4n implements AL02fFI {
    public final Executor gmzPK;

    public FjjWA4N(Executor executor) {
        this.gmzPK = executor;
        p257ib.MY3jR.eszJ2B0a(cn2fu());
    }

    public final ScheduledFuture ajI4U(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            qCP0O(coroutineContext, e10);
            return null;
        }
    }

    @Override // kotlinx.coroutines.ZIAa4n, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorCn2fu = cn2fu();
        ExecutorService executorService = executorCn2fu instanceof ExecutorService ? (ExecutorService) executorCn2fu : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // kotlinx.coroutines.ZIAa4n
    public Executor cn2fu() {
        return this.gmzPK;
    }

    public boolean equals(Object obj) {
        return (obj instanceof FjjWA4N) && ((FjjWA4N) obj).cn2fu() == cn2fu();
    }

    public int hashCode() {
        return System.identityHashCode(cn2fu());
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        try {
            Executor executorCn2fu = cn2fu();
            RFQ3AA8.eszJ2B0a();
            executorCn2fu.execute(runnable);
        } catch (RejectedExecutionException e10) {
            RFQ3AA8.eszJ2B0a();
            qCP0O(coroutineContext, e10);
            Q5YIo.aXYSYCVY().jAM6dcNA(coroutineContext, runnable);
        }
    }

    @Override // kotlinx.coroutines.AL02fFI
    public void osx7Pl0E(long j10, SFMiYa sFMiYa) {
        long j11;
        Executor executorCn2fu = cn2fu();
        ScheduledFuture scheduledFutureAjI4U = null;
        ScheduledExecutorService scheduledExecutorService = executorCn2fu instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorCn2fu : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            scheduledFutureAjI4U = ajI4U(scheduledExecutorService, new Sk4GIh(this, sFMiYa), sFMiYa.get$context(), j11);
        } else {
            j11 = j10;
        }
        if (scheduledFutureAjI4U != null) {
            NUIvmoc.eLbhX59K(sFMiYa, new Bv3FS(scheduledFutureAjI4U));
        } else {
            Kuh1mAB7.pz7TsV.osx7Pl0E(j11, sFMiYa);
        }
    }

    public final void qCP0O(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        FtzTzIH2.eLbhX59K(coroutineContext, AjKBk.eszJ2B0a("The task was rejected", rejectedExecutionException));
    }

    @Override // kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        long j11;
        Runnable runnable2;
        CoroutineContext coroutineContext2;
        Executor executorCn2fu = cn2fu();
        ScheduledFuture scheduledFutureAjI4U = null;
        ScheduledExecutorService scheduledExecutorService = executorCn2fu instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorCn2fu : null;
        if (scheduledExecutorService != null) {
            j11 = j10;
            runnable2 = runnable;
            coroutineContext2 = coroutineContext;
            scheduledFutureAjI4U = ajI4U(scheduledExecutorService, runnable2, coroutineContext2, j11);
        } else {
            j11 = j10;
            runnable2 = runnable;
            coroutineContext2 = coroutineContext;
        }
        return scheduledFutureAjI4U != null ? new CuakH3s9(scheduledFutureAjI4U) : Kuh1mAB7.pz7TsV.rJCQt16(j11, runnable2, coroutineContext2);
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        return cn2fu().toString();
    }
}
