package dqrdahh;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RunnableScheduledFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import n0wir8t.VI3TfJlk;
import z4yzqcs.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {
    public static ThreadLocal vo5p9AUA = new MY3jR();
    public final Handler njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class AAnYcst implements Callable {
        public final /* synthetic */ Runnable njNibPNp;

        public AAnYcst(Runnable runnable) {
            this.njNibPNp = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            this.njNibPNp.run();
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends ThreadLocal {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ScheduledExecutorService initialValue() {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return dqrdahh.MY3jR.zDWsfFRp();
            }
            if (Looper.myLooper() != null) {
                return new RFQ3AA8(new Handler(Looper.myLooper()));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: dqrdahh.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RunnableScheduledFutureC1324RFQ3AA8 implements RunnableScheduledFuture {
        public final Callable gmzPK;
        public final AtomicReference njNibPNp = new AtomicReference(null);
        public final long vo5p9AUA;
        public final kh5243.N1vNRFSd zYD7SXW6;

        /* JADX INFO: renamed from: dqrdahh.RFQ3AA8$RFQ3AA8$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8 {
            public final /* synthetic */ Callable aXYSYCVY;
            public final /* synthetic */ Handler eszJ2B0a;

            /* JADX INFO: renamed from: dqrdahh.RFQ3AA8$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public class RunnableC1325MY3jR implements Runnable {
                public RunnableC1325MY3jR() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (RunnableScheduledFutureC1324RFQ3AA8.this.njNibPNp.getAndSet(null) != null) {
                        MY3jR mY3jR = MY3jR.this;
                        mY3jR.eszJ2B0a.removeCallbacks(RunnableScheduledFutureC1324RFQ3AA8.this);
                    }
                }
            }

            public MY3jR(Handler handler, Callable callable) {
                this.eszJ2B0a = handler;
                this.aXYSYCVY = callable;
            }

            @Override // androidx.concurrent.futures.RFQ3AA8.InterfaceC0564RFQ3AA8
            public Object eszJ2B0a(androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR) {
                mY3jR.eszJ2B0a(new RunnableC1325MY3jR(), dqrdahh.MY3jR.eszJ2B0a());
                RunnableScheduledFutureC1324RFQ3AA8.this.njNibPNp.set(mY3jR);
                return "HandlerScheduledFuture-" + this.aXYSYCVY.toString();
            }
        }

        public RunnableScheduledFutureC1324RFQ3AA8(Handler handler, long j10, Callable callable) {
            this.vo5p9AUA = j10;
            this.gmzPK = callable;
            this.zYD7SXW6 = androidx.concurrent.futures.RFQ3AA8.eszJ2B0a(new MY3jR(handler, callable));
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return this.zYD7SXW6.cancel(z10);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.zYD7SXW6.get();
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return timeUnit.convert(this.vo5p9AUA - System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.zYD7SXW6.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.zYD7SXW6.isDone();
        }

        @Override // java.util.concurrent.RunnableScheduledFuture
        public boolean isPeriodic() {
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            return Long.compare(getDelay(timeUnit), delayed.getDelay(timeUnit));
        }

        @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
        public void run() {
            androidx.concurrent.futures.RFQ3AA8.MY3jR mY3jR = (androidx.concurrent.futures.RFQ3AA8.MY3jR) this.njNibPNp.getAndSet(null);
            if (mY3jR != null) {
                try {
                    mY3jR.eLbhX59K(this.gmzPK.call());
                } catch (Exception e10) {
                    mY3jR.osx7Pl0E(e10);
                }
            }
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            return this.zYD7SXW6.get(j10, timeUnit);
        }
    }

    public RFQ3AA8(Handler handler) {
        this.njNibPNp = handler;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(RFQ3AA8.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        VI3TfJlk.eszJ2B0a(this);
    }

    public final RejectedExecutionException eszJ2B0a() {
        return new RejectedExecutionException(this.njNibPNp + " is shutting down");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (!this.njNibPNp.post(runnable)) {
            throw eszJ2B0a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        return schedule(new AAnYcst(runnable), j10, timeUnit);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(RFQ3AA8.class.getSimpleName() + " does not yet support fixed-rate scheduling.");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException(RFQ3AA8.class.getSimpleName() + " does not yet support fixed-delay scheduling.");
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException(RFQ3AA8.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException(RFQ3AA8.class.getSimpleName() + " cannot be shut down. Use Looper.quitSafely().");
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        long jUptimeMillis = SystemClock.uptimeMillis() + TimeUnit.MILLISECONDS.convert(j10, timeUnit);
        RunnableScheduledFutureC1324RFQ3AA8 runnableScheduledFutureC1324RFQ3AA8 = new RunnableScheduledFutureC1324RFQ3AA8(this.njNibPNp, jUptimeMillis, callable);
        return this.njNibPNp.postAtTime(runnableScheduledFutureC1324RFQ3AA8, jUptimeMillis) ? runnableScheduledFutureC1324RFQ3AA8 : SFMiYa.yxejkub(eszJ2B0a());
    }
}
