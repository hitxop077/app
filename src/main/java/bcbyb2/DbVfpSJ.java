package bcbyb2;

import android.content.Context;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class DbVfpSJ extends IoNC2g6m {
    public static final AtomicLong q1ORKN = new AtomicLong(Long.MIN_VALUE);
    public final Thread.UncaughtExceptionHandler dUI84;
    public IxACKa eLbhX59K;
    public final PriorityBlockingQueue ivfTYNl;
    public final Thread.UncaughtExceptionHandler oZ7qYn;
    public final BlockingQueue osx7Pl0E;
    public volatile boolean qLLw0g;
    public final Object rjljd6i;
    public IxACKa zDWsfFRp;
    public final Semaphore zPJpxWz;

    public DbVfpSJ(RwTuuqnz rwTuuqnz) {
        super(rwTuuqnz);
        this.rjljd6i = new Object();
        this.zPJpxWz = new Semaphore(2);
        this.ivfTYNl = new PriorityBlockingQueue();
        this.osx7Pl0E = new LinkedBlockingQueue();
        this.dUI84 = new ZSCv5(this, "Thread death: Uncaught exception on worker thread");
        this.oZ7qYn = new ZSCv5(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ LNd998w aXYSYCVY() {
        return super.aXYSYCVY();
    }

    public final void c1pvtY(Runnable runnable) {
        uYRSwDm();
        f5zilcb.VVpVRy.uTIfLNK0(runnable);
        B56B0 b56b0 = new B56B0(this, runnable, false, "Task exception on network thread");
        synchronized (this.rjljd6i) {
            try {
                this.osx7Pl0E.add(b56b0);
                IxACKa ixACKa = this.zDWsfFRp;
                if (ixACKa == null) {
                    IxACKa ixACKa2 = new IxACKa(this, "Measurement Network", this.osx7Pl0E);
                    this.zDWsfFRp = ixACKa2;
                    ixACKa2.setUncaughtExceptionHandler(this.oZ7qYn);
                    this.zDWsfFRp.start();
                } else {
                    ixACKa.eszJ2B0a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ O4dWSEah dUI84() {
        return super.dUI84();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ GU39Hcg eLbhX59K() {
        return super.eLbhX59K();
    }

    public final boolean egsKh() {
        return Thread.currentThread() == this.eLbhX59K;
    }

    public final void gA0EO(Runnable runnable) {
        uYRSwDm();
        f5zilcb.VVpVRy.uTIfLNK0(runnable);
        sMxPLer(new B56B0(this, runnable, true, "Task exception on worker thread"));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ Xz7dCg ivfTYNl() {
        return super.ivfTYNl();
    }

    @Override // bcbyb2.IoNC2g6m
    public final boolean jAM6dcNA() {
        return false;
    }

    public final Future mK94T(Callable callable) {
        uYRSwDm();
        f5zilcb.VVpVRy.uTIfLNK0(callable);
        B56B0 b56b0 = new B56B0(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.eLbhX59K) {
            b56b0.run();
            return b56b0;
        }
        sMxPLer(b56b0);
        return b56b0;
    }

    public final Future n84TFkA9(Callable callable) {
        uYRSwDm();
        f5zilcb.VVpVRy.uTIfLNK0(callable);
        B56B0 b56b0 = new B56B0(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() != this.eLbhX59K) {
            sMxPLer(b56b0);
            return b56b0;
        }
        if (!this.ivfTYNl.isEmpty()) {
            dUI84().d3penA().eszJ2B0a("Callable skipped the worker queue.");
        }
        b56b0.run();
        return b56b0;
    }

    public final void nyeBEo(Runnable runnable) {
        uYRSwDm();
        f5zilcb.VVpVRy.uTIfLNK0(runnable);
        sMxPLer(new B56B0(this, runnable, false, "Task exception on worker thread"));
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ UmEcNy oZ7qYn() {
        return super.oZ7qYn();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ JWMyM osx7Pl0E() {
        return super.osx7Pl0E();
    }

    public final Object oyaOvpOs(AtomicReference atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            qLLw0g().nyeBEo(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                dUI84().d3penA().eszJ2B0a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            dUI84().d3penA().eszJ2B0a("Timed out waiting for " + str);
        }
        return obj;
    }

    @Override // bcbyb2.KOcix7AQ
    public final void q1ORKN() {
        if (Thread.currentThread() != this.eLbhX59K) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ DbVfpSJ qLLw0g() {
        return super.qLLw0g();
    }

    @Override // bcbyb2.KOcix7AQ
    public final void rjljd6i() {
        if (Thread.currentThread() != this.zDWsfFRp) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    public final void sMxPLer(B56B0 b56b0) {
        synchronized (this.rjljd6i) {
            try {
                this.ivfTYNl.add(b56b0);
                IxACKa ixACKa = this.eLbhX59K;
                if (ixACKa == null) {
                    IxACKa ixACKa2 = new IxACKa(this, "Measurement Worker", this.ivfTYNl);
                    this.eLbhX59K = ixACKa2;
                    ixACKa2.setUncaughtExceptionHandler(this.dUI84);
                    this.eLbhX59K.start();
                } else {
                    ixACKa.eszJ2B0a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ PGzD6265 zDWsfFRp() {
        return super.zDWsfFRp();
    }

    @Override // bcbyb2.KOcix7AQ
    public final /* bridge */ /* synthetic */ void zPJpxWz() {
        super.zPJpxWz();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ Context zza() {
        return super.zza();
    }

    @Override // bcbyb2.KOcix7AQ, bcbyb2.QZbqw9bE
    public final /* bridge */ /* synthetic */ an89d.XbU7b zzb() {
        return super.zzb();
    }
}
