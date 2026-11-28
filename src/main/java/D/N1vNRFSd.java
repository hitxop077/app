package D;

import android.os.SystemClock;
import hd07qwtb.Bv3FS;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p579t.W7Cnq5;
import p669w.AliKj1I;
import p669w.Db8eU7XV;
import p669w.QLaNltKD;
import qszy7qz.HicDZW;
import qszy7qz.Lx1jI;
import qszy7qz.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd {
    public final double aXYSYCVY;
    public final ThreadPoolExecutor dUI84;
    public final long eLbhX59K;
    public final double eszJ2B0a;
    public final int ivfTYNl;
    public final HicDZW oZ7qYn;
    public final BlockingQueue osx7Pl0E;
    public long qLLw0g;
    public final QLaNltKD rjljd6i;
    public final long zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public final class AAnYcst implements Runnable {
        public final AliKj1I njNibPNp;
        public final a4dh7ol.HicDZW vo5p9AUA;

        @Override // java.lang.Runnable
        public void run() {
            N1vNRFSd.this.uYRSwDm(this.njNibPNp, this.vo5p9AUA);
            N1vNRFSd.this.rjljd6i.eLbhX59K();
            double dDUI84 = N1vNRFSd.this.dUI84();
            W7Cnq5.osx7Pl0E().aXYSYCVY("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dDUI84 / 1000.0d)) + " s for report: " + this.njNibPNp.zDWsfFRp());
            N1vNRFSd.yxejkub(dDUI84);
        }

        public AAnYcst(AliKj1I aliKj1I, a4dh7ol.HicDZW hicDZW) {
            this.njNibPNp = aliKj1I;
            this.vo5p9AUA = hicDZW;
        }
    }

    public N1vNRFSd(HicDZW hicDZW, E.LNd998w lNd998w, QLaNltKD qLaNltKD) {
        this(lNd998w.osx7Pl0E, lNd998w.dUI84, ((long) lNd998w.oZ7qYn) * 1000, hicDZW, qLaNltKD);
    }

    public static /* synthetic */ void aXYSYCVY(N1vNRFSd n1vNRFSd, CountDownLatch countDownLatch) {
        n1vNRFSd.getClass();
        try {
            Bv3FS.eszJ2B0a(n1vNRFSd.oZ7qYn, XbU7b.HIGHEST);
        } catch (Exception unused) {
        }
        countDownLatch.countDown();
    }

    public static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd, a4dh7ol.HicDZW hicDZW, boolean z10, AliKj1I aliKj1I, Exception exc) {
        n1vNRFSd.getClass();
        if (exc != null) {
            hicDZW.zDWsfFRp(exc);
            return;
        }
        if (z10) {
            n1vNRFSd.zPJpxWz();
        }
        hicDZW.ivfTYNl(aliKj1I);
    }

    public static void yxejkub(double d10) {
        try {
            Thread.sleep((long) d10);
        } catch (InterruptedException unused) {
        }
    }

    public final double dUI84() {
        return Math.min(3600000.0d, (60000.0d / this.eszJ2B0a) * Math.pow(this.aXYSYCVY, oZ7qYn()));
    }

    public final int oZ7qYn() {
        if (this.qLLw0g == 0) {
            this.qLLw0g = uTIfLNK0();
        }
        int iUTIfLNK0 = (int) ((uTIfLNK0() - this.qLLw0g) / this.eLbhX59K);
        int iMin = q1ORKN() ? Math.min(100, this.zPJpxWz + iUTIfLNK0) : Math.max(0, this.zPJpxWz - iUTIfLNK0);
        if (this.zPJpxWz != iMin) {
            this.zPJpxWz = iMin;
            this.qLLw0g = uTIfLNK0();
        }
        return iMin;
    }

    public final boolean q1ORKN() {
        return this.osx7Pl0E.size() == this.ivfTYNl;
    }

    public final boolean qLLw0g() {
        return this.osx7Pl0E.size() < this.ivfTYNl;
    }

    public a4dh7ol.HicDZW rjljd6i(AliKj1I aliKj1I, boolean z10) {
        synchronized (this.osx7Pl0E) {
            try {
                a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
                if (!z10) {
                    uYRSwDm(aliKj1I, hicDZW);
                    return hicDZW;
                }
                this.rjljd6i.aXYSYCVY();
                if (!qLLw0g()) {
                    oZ7qYn();
                    W7Cnq5.osx7Pl0E().aXYSYCVY("Dropping report due to queue being full: " + aliKj1I.zDWsfFRp());
                    this.rjljd6i.eszJ2B0a();
                    hicDZW.ivfTYNl(aliKj1I);
                    return hicDZW;
                }
                W7Cnq5.osx7Pl0E().aXYSYCVY("Enqueueing report: " + aliKj1I.zDWsfFRp());
                W7Cnq5.osx7Pl0E().aXYSYCVY("Queue size: " + this.osx7Pl0E.size());
                this.dUI84.execute(new AAnYcst(aliKj1I, hicDZW));
                W7Cnq5.osx7Pl0E().aXYSYCVY("Closing task for report: " + aliKj1I.zDWsfFRp());
                hicDZW.ivfTYNl(aliKj1I);
                return hicDZW;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final long uTIfLNK0() {
        return System.currentTimeMillis();
    }

    public final void uYRSwDm(final AliKj1I aliKj1I, final a4dh7ol.HicDZW hicDZW) {
        W7Cnq5.osx7Pl0E().aXYSYCVY("Sending report through Google DataTransport: " + aliKj1I.zDWsfFRp());
        final boolean z10 = SystemClock.elapsedRealtime() - this.zDWsfFRp < 2000;
        this.oZ7qYn.eszJ2B0a(qszy7qz.LNd998w.rjljd6i(aliKj1I.aXYSYCVY()), new Lx1jI() { // from class: D.RFQ3AA8
            @Override // qszy7qz.Lx1jI
            public final void eszJ2B0a(Exception exc) {
                N1vNRFSd.eszJ2B0a(this.eszJ2B0a, hicDZW, z10, aliKj1I, exc);
            }
        });
    }

    public void zPJpxWz() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: D.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                N1vNRFSd.aXYSYCVY(this.njNibPNp, countDownLatch);
            }
        }).start();
        Db8eU7XV.eLbhX59K(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    public N1vNRFSd(double d10, double d11, long j10, HicDZW hicDZW, QLaNltKD qLaNltKD) {
        this.eszJ2B0a = d10;
        this.aXYSYCVY = d11;
        this.eLbhX59K = j10;
        this.oZ7qYn = hicDZW;
        this.rjljd6i = qLaNltKD;
        this.zDWsfFRp = SystemClock.elapsedRealtime();
        int i10 = (int) d10;
        this.ivfTYNl = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.osx7Pl0E = arrayBlockingQueue;
        this.dUI84 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.zPJpxWz = 0;
        this.qLLw0g = 0L;
    }
}
