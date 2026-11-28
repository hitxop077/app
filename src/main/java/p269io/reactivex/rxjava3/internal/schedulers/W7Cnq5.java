package p269io.reactivex.rxjava3.internal.schedulers;

import Qa.Gyx10a;
import Ra.LNd998w;
import Ra.RFQ3AA8;
import Za.MY3jR;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class W7Cnq5 extends Gyx10a.AAnYcst {
    public final ScheduledExecutorService njNibPNp;
    public volatile boolean vo5p9AUA;

    public W7Cnq5(ThreadFactory threadFactory) {
        this.njNibPNp = Lx1jI.eszJ2B0a(threadFactory);
    }

    @Override // Ra.RFQ3AA8
    public void dispose() {
        if (this.vo5p9AUA) {
            return;
        }
        this.vo5p9AUA = true;
        this.njNibPNp.shutdownNow();
    }

    @Override // Qa.Gyx10a.AAnYcst
    public RFQ3AA8 eLbhX59K(Runnable runnable) {
        return zDWsfFRp(runnable, 0L, null);
    }

    @Override // Ra.RFQ3AA8
    public boolean isDisposed() {
        return this.vo5p9AUA;
    }

    public JQAVH ivfTYNl(Runnable runnable, long j10, TimeUnit timeUnit, LNd998w lNd998w) {
        JQAVH jqavh = new JQAVH(MY3jR.jAM6dcNA(runnable), lNd998w);
        if (lNd998w == null || lNd998w.zDWsfFRp(jqavh)) {
            try {
                jqavh.setFuture(j10 <= 0 ? this.njNibPNp.submit((Callable) jqavh) : this.njNibPNp.schedule((Callable) jqavh, j10, timeUnit));
                return jqavh;
            } catch (RejectedExecutionException e10) {
                if (lNd998w != null) {
                    lNd998w.aXYSYCVY(jqavh);
                }
                MY3jR.mTWLV(e10);
            }
        }
        return jqavh;
    }

    public RFQ3AA8 rjljd6i(Runnable runnable, long j10, TimeUnit timeUnit) {
        HicDZW hicDZW = new HicDZW(MY3jR.jAM6dcNA(runnable), true);
        try {
            hicDZW.setFuture(j10 <= 0 ? this.njNibPNp.submit(hicDZW) : this.njNibPNp.schedule(hicDZW, j10, timeUnit));
            return hicDZW;
        } catch (RejectedExecutionException e10) {
            MY3jR.mTWLV(e10);
            return Ua.RFQ3AA8.INSTANCE;
        }
    }

    @Override // Qa.Gyx10a.AAnYcst
    public RFQ3AA8 zDWsfFRp(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.vo5p9AUA ? Ua.RFQ3AA8.INSTANCE : ivfTYNl(runnable, j10, timeUnit, null);
    }

    public void zPJpxWz() {
        if (this.vo5p9AUA) {
            return;
        }
        this.vo5p9AUA = true;
        this.njNibPNp.shutdown();
    }
}
