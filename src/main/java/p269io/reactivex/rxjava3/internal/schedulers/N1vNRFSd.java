package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import androidx.camera.view.H8UuVVi;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd extends Gyx10a {
    public static final GU39Hcg ivfTYNl;
    public static final GU39Hcg osx7Pl0E;
    public static final MY3jR qLLw0g;
    public static final RFQ3AA8 rjljd6i;
    public static boolean zPJpxWz;
    public final ThreadFactory eLbhX59K;
    public final AtomicReference zDWsfFRp;
    public static final TimeUnit oZ7qYn = TimeUnit.SECONDS;
    public static final long dUI84 = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Gyx10a.AAnYcst implements Runnable {
        public final RFQ3AA8 gmzPK;
        public final MY3jR vo5p9AUA;
        public final AtomicBoolean zYD7SXW6 = new AtomicBoolean();
        public final Ra.AAnYcst njNibPNp = new Ra.AAnYcst();

        public AAnYcst(MY3jR mY3jR) {
            this.vo5p9AUA = mY3jR;
            this.gmzPK = mY3jR.aXYSYCVY();
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.zYD7SXW6.compareAndSet(false, true)) {
                this.njNibPNp.dispose();
                if (N1vNRFSd.zPJpxWz) {
                    this.gmzPK.ivfTYNl(this, 0L, TimeUnit.NANOSECONDS, null);
                } else {
                    this.vo5p9AUA.zDWsfFRp(this.gmzPK);
                }
            }
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.zYD7SXW6.get();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.vo5p9AUA.zDWsfFRp(this.gmzPK);
        }

        @Override // Qa.Gyx10a.AAnYcst
        public Ra.RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.njNibPNp.isDisposed() ? Ua.RFQ3AA8.INSTANCE : this.gmzPK.ivfTYNl(runnable, j10, timeUnit, this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Runnable {
        public final ThreadFactory fdmP9GD;
        public final Ra.AAnYcst gmzPK;
        public final long njNibPNp;
        public final ConcurrentLinkedQueue vo5p9AUA;
        public final Future xINpNt2d;
        public final ScheduledExecutorService zYD7SXW6;

        public MY3jR(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            MY3jR mY3jR;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool;
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j10) : 0L;
            this.njNibPNp = nanos;
            this.vo5p9AUA = new ConcurrentLinkedQueue();
            this.gmzPK = new Ra.AAnYcst();
            this.fdmP9GD = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, N1vNRFSd.osx7Pl0E);
                mY3jR = this;
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(mY3jR, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                mY3jR = this;
                scheduledExecutorServiceNewScheduledThreadPool = null;
                scheduledFutureScheduleWithFixedDelay = null;
            }
            mY3jR.zYD7SXW6 = scheduledExecutorServiceNewScheduledThreadPool;
            mY3jR.xINpNt2d = scheduledFutureScheduleWithFixedDelay;
        }

        public static long eLbhX59K() {
            return System.nanoTime();
        }

        public static void eszJ2B0a(ConcurrentLinkedQueue concurrentLinkedQueue, Ra.AAnYcst aAnYcst) {
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            long jELbhX59K = eLbhX59K();
            Iterator it2 = concurrentLinkedQueue.iterator();
            while (it2.hasNext()) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) it2.next();
                if (rfq3aa8.qLLw0g() > jELbhX59K) {
                    return;
                }
                if (concurrentLinkedQueue.remove(rfq3aa8)) {
                    aAnYcst.aXYSYCVY(rfq3aa8);
                }
            }
        }

        public RFQ3AA8 aXYSYCVY() {
            if (this.gmzPK.isDisposed()) {
                return N1vNRFSd.rjljd6i;
            }
            while (!this.vo5p9AUA.isEmpty()) {
                RFQ3AA8 rfq3aa8 = (RFQ3AA8) this.vo5p9AUA.poll();
                if (rfq3aa8 != null) {
                    return rfq3aa8;
                }
            }
            RFQ3AA8 rfq3aa9 = new RFQ3AA8(this.fdmP9GD);
            this.gmzPK.zDWsfFRp(rfq3aa9);
            return rfq3aa9;
        }

        public void ivfTYNl() {
            this.gmzPK.dispose();
            Future future = this.xINpNt2d;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.zYD7SXW6;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            eszJ2B0a(this.vo5p9AUA, this.gmzPK);
        }

        public void zDWsfFRp(RFQ3AA8 rfq3aa8) {
            rfq3aa8.q1ORKN(eLbhX59K() + this.njNibPNp);
            this.vo5p9AUA.offer(rfq3aa8);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends W7Cnq5 {
        public long gmzPK;

        public RFQ3AA8(ThreadFactory threadFactory) {
            super(threadFactory);
            this.gmzPK = 0L;
        }

        public void q1ORKN(long j10) {
            this.gmzPK = j10;
        }

        public long qLLw0g() {
            return this.gmzPK;
        }
    }

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(new GU39Hcg("RxCachedThreadSchedulerShutdown"));
        rjljd6i = rfq3aa8;
        rfq3aa8.dispose();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        GU39Hcg gU39Hcg = new GU39Hcg("RxCachedThreadScheduler", iMax);
        ivfTYNl = gU39Hcg;
        osx7Pl0E = new GU39Hcg("RxCachedWorkerPoolEvictor", iMax);
        zPJpxWz = Boolean.getBoolean("rx3.io-scheduled-release");
        MY3jR mY3jR = new MY3jR(0L, null, gU39Hcg);
        qLLw0g = mY3jR;
        mY3jR.ivfTYNl();
    }

    public N1vNRFSd() {
        this(ivfTYNl);
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new AAnYcst((MY3jR) this.zDWsfFRp.get());
    }

    public void osx7Pl0E() {
        MY3jR mY3jR = new MY3jR(dUI84, oZ7qYn, this.eLbhX59K);
        if (H8UuVVi.eszJ2B0a(this.zDWsfFRp, qLLw0g, mY3jR)) {
            return;
        }
        mY3jR.ivfTYNl();
    }

    public N1vNRFSd(ThreadFactory threadFactory) {
        this.eLbhX59K = threadFactory;
        this.zDWsfFRp = new AtomicReference(qLLw0g);
        osx7Pl0E();
    }
}
