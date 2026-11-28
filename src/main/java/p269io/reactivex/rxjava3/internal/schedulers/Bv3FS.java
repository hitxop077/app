package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import Ra.AAnYcst;
import Ra.RFQ3AA8;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS extends Gyx10a {
    public static final GU39Hcg ivfTYNl;
    public static final ScheduledExecutorService osx7Pl0E;
    public final ThreadFactory eLbhX59K;
    public final AtomicReference zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends Gyx10a.AAnYcst {
        public volatile boolean gmzPK;
        public final ScheduledExecutorService njNibPNp;
        public final AAnYcst vo5p9AUA = new AAnYcst();

        public MY3jR(ScheduledExecutorService scheduledExecutorService) {
            this.njNibPNp = scheduledExecutorService;
        }

        @Override // Ra.RFQ3AA8
        public void dispose() {
            if (this.gmzPK) {
                return;
            }
            this.gmzPK = true;
            this.vo5p9AUA.dispose();
        }

        @Override // Ra.RFQ3AA8
        public boolean isDisposed() {
            return this.gmzPK;
        }

        @Override // Qa.Gyx10a.AAnYcst
        public RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.gmzPK) {
                return Ua.RFQ3AA8.INSTANCE;
            }
            JQAVH jqavh = new JQAVH(Za.MY3jR.jAM6dcNA(runnable), this.vo5p9AUA);
            this.vo5p9AUA.zDWsfFRp(jqavh);
            try {
                jqavh.setFuture(j10 <= 0 ? this.njNibPNp.submit((Callable) jqavh) : this.njNibPNp.schedule((Callable) jqavh, j10, timeUnit));
                return jqavh;
            } catch (RejectedExecutionException e10) {
                dispose();
                Za.MY3jR.mTWLV(e10);
                return Ua.RFQ3AA8.INSTANCE;
            }
        }
    }

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        osx7Pl0E = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        ivfTYNl = new GU39Hcg("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public Bv3FS() {
        this(ivfTYNl);
    }

    public static ScheduledExecutorService osx7Pl0E(ThreadFactory threadFactory) {
        return Lx1jI.eszJ2B0a(threadFactory);
    }

    @Override // Qa.Gyx10a
    public Gyx10a.AAnYcst eLbhX59K() {
        return new MY3jR((ScheduledExecutorService) this.zDWsfFRp.get());
    }

    @Override // Qa.Gyx10a
    public RFQ3AA8 ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit) {
        HicDZW hicDZW = new HicDZW(Za.MY3jR.jAM6dcNA(runnable), true);
        try {
            hicDZW.setFuture(j10 <= 0 ? ((ScheduledExecutorService) this.zDWsfFRp.get()).submit(hicDZW) : ((ScheduledExecutorService) this.zDWsfFRp.get()).schedule(hicDZW, j10, timeUnit));
            return hicDZW;
        } catch (RejectedExecutionException e10) {
            Za.MY3jR.mTWLV(e10);
            return Ua.RFQ3AA8.INSTANCE;
        }
    }

    public Bv3FS(ThreadFactory threadFactory) {
        AtomicReference atomicReference = new AtomicReference();
        this.zDWsfFRp = atomicReference;
        this.eLbhX59K = threadFactory;
        atomicReference.lazySet(osx7Pl0E(threadFactory));
    }
}
