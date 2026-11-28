package p246i0;

import com.google.firebase.perf.util.Lx1jI;
import com.google.firebase.perf.util.SFMiYa;
import com.google.firebase.perf.util.Timer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p094d0.MY3jR;
import p307k0.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Bv3FS {
    public static final MY3jR osx7Pl0E = MY3jR.ivfTYNl();
    public final ConcurrentLinkedQueue aXYSYCVY;
    public final Runtime eLbhX59K;
    public final ScheduledExecutorService eszJ2B0a;
    public long ivfTYNl;
    public ScheduledFuture zDWsfFRp;

    public Bv3FS() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    public static /* synthetic */ void aXYSYCVY(Bv3FS bv3FS, Timer timer) {
        AAnYcst aAnYcstZPJpxWz = bv3FS.zPJpxWz(timer);
        if (aAnYcstZPJpxWz != null) {
            bv3FS.aXYSYCVY.add(aAnYcstZPJpxWz);
        }
    }

    public static /* synthetic */ void eszJ2B0a(Bv3FS bv3FS, Timer timer) {
        AAnYcst aAnYcstZPJpxWz = bv3FS.zPJpxWz(timer);
        if (aAnYcstZPJpxWz != null) {
            bv3FS.aXYSYCVY.add(aAnYcstZPJpxWz);
        }
    }

    public static boolean ivfTYNl(long j10) {
        return j10 <= 0;
    }

    public final synchronized void dUI84(long j10, final Timer timer) {
        this.ivfTYNl = j10;
        try {
            this.zDWsfFRp = this.eszJ2B0a.scheduleAtFixedRate(new Runnable() { // from class: i0.JQAVH
                @Override // java.lang.Runnable
                public final void run() {
                    Bv3FS.eszJ2B0a(this.njNibPNp, timer);
                }
            }, 0L, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            osx7Pl0E.zPJpxWz("Unable to start collecting Memory Metrics: " + e10.getMessage());
        }
    }

    public void eLbhX59K(Timer timer) {
        osx7Pl0E(timer);
    }

    public void oZ7qYn(long j10, Timer timer) {
        if (ivfTYNl(j10)) {
            return;
        }
        if (this.zDWsfFRp == null) {
            dUI84(j10, timer);
        } else if (this.ivfTYNl != j10) {
            rjljd6i();
            dUI84(j10, timer);
        }
    }

    public final synchronized void osx7Pl0E(final Timer timer) {
        try {
            this.eszJ2B0a.schedule(new Runnable() { // from class: i0.Lx1jI
                @Override // java.lang.Runnable
                public final void run() {
                    Bv3FS.aXYSYCVY(this.njNibPNp, timer);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            osx7Pl0E.zPJpxWz("Unable to collect Memory Metric: " + e10.getMessage());
        }
    }

    public void rjljd6i() {
        ScheduledFuture scheduledFuture = this.zDWsfFRp;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.zDWsfFRp = null;
        this.ivfTYNl = -1L;
    }

    public final int zDWsfFRp() {
        return SFMiYa.eLbhX59K(Lx1jI.BYTES.toKilobytes(this.eLbhX59K.totalMemory() - this.eLbhX59K.freeMemory()));
    }

    public final AAnYcst zPJpxWz(Timer timer) {
        if (timer == null) {
            return null;
        }
        return (AAnYcst) AAnYcst.oqgjooY().mK94T(timer.aXYSYCVY()).eTQUrp(zDWsfFRp()).jAM6dcNA();
    }

    public Bv3FS(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.zDWsfFRp = null;
        this.ivfTYNl = -1L;
        this.eszJ2B0a = scheduledExecutorService;
        this.aXYSYCVY = new ConcurrentLinkedQueue();
        this.eLbhX59K = runtime;
    }
}
