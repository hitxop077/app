package p519r;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import n0wir8t.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F implements ScheduledExecutorService, AutoCloseable {
    public final ExecutorService njNibPNp;
    public final ScheduledExecutorService vo5p9AUA;

    public U080F(ExecutorService executorService, ScheduledExecutorService scheduledExecutorService) {
        this.njNibPNp = executorService;
        this.vo5p9AUA = scheduledExecutorService;
    }

    public static /* synthetic */ void dUI84(Callable callable, VI3TfJlk.AAnYcst aAnYcst) {
        try {
            aAnYcst.set(callable.call());
        } catch (Exception e10) {
            aAnYcst.eszJ2B0a(e10);
        }
    }

    public static /* synthetic */ void oZ7qYn(Runnable runnable, VI3TfJlk.AAnYcst aAnYcst) throws Exception {
        try {
            runnable.run();
        } catch (Exception e10) {
            aAnYcst.eszJ2B0a(e10);
            throw e10;
        }
    }

    public static /* synthetic */ void qLLw0g(Runnable runnable, VI3TfJlk.AAnYcst aAnYcst) {
        try {
            runnable.run();
        } catch (Exception e10) {
            aAnYcst.eszJ2B0a(e10);
        }
    }

    public static /* synthetic */ void uTIfLNK0(Runnable runnable, VI3TfJlk.AAnYcst aAnYcst) {
        try {
            runnable.run();
            aAnYcst.set(null);
        } catch (Exception e10) {
            aAnYcst.eszJ2B0a(e10);
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.njNibPNp.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        VI3TfJlk.eszJ2B0a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.njNibPNp.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.njNibPNp.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.njNibPNp.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.njNibPNp.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.njNibPNp.isTerminated();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Runnable runnable, final long j10, final TimeUnit timeUnit) {
        return new VI3TfJlk(new VI3TfJlk.RFQ3AA8() { // from class: r.RFQ3AA8
            @Override // r.VI3TfJlk.RFQ3AA8
            public final ScheduledFuture eszJ2B0a(VI3TfJlk.AAnYcst aAnYcst) {
                U080F u080f = this.eszJ2B0a;
                return u080f.vo5p9AUA.schedule(new Runnable() { // from class: r.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.njNibPNp.execute(new Runnable() { // from class: r.VVpVRy
                            @Override // java.lang.Runnable
                            public final void run() {
                                U080F.uTIfLNK0(runnable, aAnYcst);
                            }
                        });
                    }
                }, j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new VI3TfJlk(new VI3TfJlk.RFQ3AA8() { // from class: r.XbU7b
            @Override // r.VI3TfJlk.RFQ3AA8
            public final ScheduledFuture eszJ2B0a(VI3TfJlk.AAnYcst aAnYcst) {
                U080F u080f = this.eszJ2B0a;
                return u080f.vo5p9AUA.scheduleAtFixedRate(new Runnable() { // from class: r.HicDZW
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.njNibPNp.execute(new Runnable() { // from class: r.LNd998w
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                U080F.oZ7qYn(runnable, aAnYcst);
                            }
                        });
                    }
                }, j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(final Runnable runnable, final long j10, final long j11, final TimeUnit timeUnit) {
        return new VI3TfJlk(new VI3TfJlk.RFQ3AA8() { // from class: r.W7Cnq5
            @Override // r.VI3TfJlk.RFQ3AA8
            public final ScheduledFuture eszJ2B0a(VI3TfJlk.AAnYcst aAnYcst) {
                U080F u080f = this.eszJ2B0a;
                return u080f.vo5p9AUA.scheduleWithFixedDelay(new Runnable() { // from class: r.Bv3FS
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.njNibPNp.execute(new Runnable() { // from class: r.N1vNRFSd
                            @Override // java.lang.Runnable
                            public final void run() {
                                U080F.qLLw0g(runnable, aAnYcst);
                            }
                        });
                    }
                }, j10, j11, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.njNibPNp.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        return this.njNibPNp.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        return this.njNibPNp.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(final Callable callable, final long j10, final TimeUnit timeUnit) {
        return new VI3TfJlk(new VI3TfJlk.RFQ3AA8() { // from class: r.GU39Hcg
            @Override // r.VI3TfJlk.RFQ3AA8
            public final ScheduledFuture eszJ2B0a(VI3TfJlk.AAnYcst aAnYcst) {
                U080F u080f = this.eszJ2B0a;
                return u080f.vo5p9AUA.schedule(new Callable() { // from class: r.Lx1jI
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return u080f.njNibPNp.submit(new Runnable() { // from class: r.SFMiYa
                            @Override // java.lang.Runnable
                            public final void run() {
                                U080F.dUI84(callable, aAnYcst);
                            }
                        });
                    }
                }, j10, timeUnit);
            }
        });
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.njNibPNp.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.njNibPNp.submit(runnable);
    }
}
