package Ia;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RNKsLmd extends LNd998w implements RkdvoZ {
    public long aunfN;
    public volatile boolean bBHqyf;
    public final Set cOkM2;
    public final Executor ca3iT;
    public final Queue dNE3s;
    public volatile long gzG2nSGx;
    public volatile Thread i2VlO;
    public volatile int kEFka3;
    public final ZKBAd lw3QOa;
    public final PGzD6265 lxTJQA;
    public volatile long nhkrxQ;
    public long qLTwSRg;
    public final boolean sRtu3PUY;
    public final CountDownLatch xnFvJEz;
    public final int ytgMq;
    public volatile QChIE25g zigsCJW;
    public static final int c7YX1WU9 = Math.max(16, p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.eventexecutor.maxPendingTasks", IntCompanionObject.MAX_VALUE));
    public static final p269io.netty.util.internal.logging.LNd998w unpHX = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(RNKsLmd.class);
    public static final Runnable jac3rpKK = new MY3jR();
    public static final AtomicIntegerFieldUpdater egwiL = AtomicIntegerFieldUpdater.newUpdater(RNKsLmd.class, "kEFka3");
    public static final AtomicReferenceFieldUpdater hPPIn = AtomicReferenceFieldUpdater.newUpdater(RNKsLmd.class, QChIE25g.class, "zigsCJW");
    public static final long tEbMphw = TimeUnit.SECONDS.toNanos(1);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            RNKsLmd.this.i2VlO = Thread.currentThread();
            if (RNKsLmd.this.bBHqyf) {
                RNKsLmd.this.i2VlO.interrupt();
            }
            RNKsLmd.this.mVyDwN();
            try {
                RNKsLmd.this.smw6jwGK();
                do {
                    i14 = RNKsLmd.this.kEFka3;
                    if (i14 >= 3) {
                        break;
                    }
                } while (!RNKsLmd.egwiL.compareAndSet(RNKsLmd.this, i14, 3));
                if (RNKsLmd.this.aunfN == 0 && RNKsLmd.unpHX.isErrorEnabled()) {
                    RNKsLmd.unpHX.error("Buggy " + VVpVRy.class.getSimpleName() + " implementation; " + RNKsLmd.class.getSimpleName() + ".confirmShutdown() must be called before run() implementation terminates.");
                }
                do {
                    try {
                    } catch (Throwable th2) {
                        try {
                            RNKsLmd.this.zqwV0();
                            throw th2;
                        } finally {
                            Gyx10a.rjljd6i();
                            RNKsLmd.egwiL.set(RNKsLmd.this, 5);
                            RNKsLmd.this.xnFvJEz.countDown();
                            int iMtvoSHYx = RNKsLmd.this.mtvoSHYx();
                            if (iMtvoSHYx > 0 && RNKsLmd.unpHX.isWarnEnabled()) {
                                RNKsLmd.unpHX.warn("An event executor terminated with non-empty task queue (" + iMtvoSHYx + ')');
                            }
                            RNKsLmd.this.lxTJQA.eImdmIyv(null);
                        }
                    }
                } while (!RNKsLmd.this.ouycaSm());
                do {
                    i15 = RNKsLmd.this.kEFka3;
                    if (i15 >= 4) {
                        break;
                    }
                } while (!RNKsLmd.egwiL.compareAndSet(RNKsLmd.this, i15, 4));
                RNKsLmd.this.ouycaSm();
                try {
                    RNKsLmd.this.zqwV0();
                } finally {
                    Gyx10a.rjljd6i();
                    RNKsLmd.egwiL.set(RNKsLmd.this, 5);
                    RNKsLmd.this.xnFvJEz.countDown();
                    int iMtvoSHYx2 = RNKsLmd.this.mtvoSHYx();
                    if (iMtvoSHYx2 > 0 && RNKsLmd.unpHX.isWarnEnabled()) {
                        RNKsLmd.unpHX.warn("An event executor terminated with non-empty task queue (" + iMtvoSHYx2 + ')');
                    }
                    RNKsLmd.this.lxTJQA.eImdmIyv(null);
                }
            } catch (Throwable th3) {
                try {
                    RNKsLmd.unpHX.warn("Unexpected exception from an event executor: ", th3);
                    do {
                        i12 = RNKsLmd.this.kEFka3;
                        if (i12 >= 3) {
                            break;
                        }
                    } while (!RNKsLmd.egwiL.compareAndSet(RNKsLmd.this, i12, 3));
                    do {
                        try {
                        } catch (Throwable th4) {
                            try {
                                RNKsLmd.this.zqwV0();
                                throw th4;
                            } finally {
                                Gyx10a.rjljd6i();
                                RNKsLmd.egwiL.set(RNKsLmd.this, 5);
                                RNKsLmd.this.xnFvJEz.countDown();
                                int iMtvoSHYx3 = RNKsLmd.this.mtvoSHYx();
                                if (iMtvoSHYx3 > 0 && RNKsLmd.unpHX.isWarnEnabled()) {
                                    RNKsLmd.unpHX.warn("An event executor terminated with non-empty task queue (" + iMtvoSHYx3 + ')');
                                }
                                RNKsLmd.this.lxTJQA.oZ7qYn(th3);
                            }
                        }
                    } while (!RNKsLmd.this.ouycaSm());
                    do {
                        i13 = RNKsLmd.this.kEFka3;
                        if (i13 >= 4) {
                            break;
                        }
                    } while (!RNKsLmd.egwiL.compareAndSet(RNKsLmd.this, i13, 4));
                    RNKsLmd.this.ouycaSm();
                    try {
                        RNKsLmd.this.zqwV0();
                    } finally {
                        Gyx10a.rjljd6i();
                        RNKsLmd.egwiL.set(RNKsLmd.this, 5);
                        RNKsLmd.this.xnFvJEz.countDown();
                        int iMtvoSHYx4 = RNKsLmd.this.mtvoSHYx();
                        if (iMtvoSHYx4 > 0 && RNKsLmd.unpHX.isWarnEnabled()) {
                            RNKsLmd.unpHX.warn("An event executor terminated with non-empty task queue (" + iMtvoSHYx4 + ')');
                        }
                        RNKsLmd.this.lxTJQA.oZ7qYn(th3);
                    }
                } catch (Throwable th5) {
                    do {
                        i10 = RNKsLmd.this.kEFka3;
                        if (i10 >= 3) {
                            break;
                        }
                    } while (!RNKsLmd.egwiL.compareAndSet(RNKsLmd.this, i10, 3));
                    do {
                        try {
                        } catch (Throwable th6) {
                            try {
                                RNKsLmd.this.zqwV0();
                                throw th6;
                            } finally {
                                Gyx10a.rjljd6i();
                                RNKsLmd.egwiL.set(RNKsLmd.this, 5);
                                RNKsLmd.this.xnFvJEz.countDown();
                                int iMtvoSHYx5 = RNKsLmd.this.mtvoSHYx();
                                if (iMtvoSHYx5 > 0 && RNKsLmd.unpHX.isWarnEnabled()) {
                                    RNKsLmd.unpHX.warn("An event executor terminated with non-empty task queue (" + iMtvoSHYx5 + ')');
                                }
                                RNKsLmd.this.lxTJQA.oZ7qYn(th3);
                            }
                        }
                    } while (!RNKsLmd.this.ouycaSm());
                    do {
                        i11 = RNKsLmd.this.kEFka3;
                        if (i11 >= 4) {
                            break;
                        }
                    } while (!RNKsLmd.egwiL.compareAndSet(RNKsLmd.this, i11, 4));
                    RNKsLmd.this.ouycaSm();
                    try {
                        RNKsLmd.this.zqwV0();
                        throw th5;
                    } finally {
                        Gyx10a.rjljd6i();
                        RNKsLmd.egwiL.set(RNKsLmd.this, 5);
                        RNKsLmd.this.xnFvJEz.countDown();
                        int iMtvoSHYx6 = RNKsLmd.this.mtvoSHYx();
                        if (iMtvoSHYx6 > 0 && RNKsLmd.unpHX.isWarnEnabled()) {
                            RNKsLmd.unpHX.warn("An event executor terminated with non-empty task queue (" + iMtvoSHYx6 + ')');
                        }
                        RNKsLmd.this.lxTJQA.oZ7qYn(th3);
                    }
                }
            }
        }
    }

    public RNKsLmd(U080F u080f, Executor executor, boolean z10, Queue queue, ZKBAd zKBAd) {
        super(u080f);
        this.xnFvJEz = new CountDownLatch(1);
        this.cOkM2 = new LinkedHashSet();
        this.kEFka3 = 1;
        this.lxTJQA = new Lx1jI(Jg4Z0Io9.lw3QOa);
        this.sRtu3PUY = z10;
        this.ytgMq = c7YX1WU9;
        this.ca3iT = p269io.netty.util.internal.RkdvoZ.aXYSYCVY(executor, this);
        this.dNE3s = (Queue) p269io.netty.util.internal.VVpVRy.eLbhX59K(queue, "taskQueue");
        this.lw3QOa = (ZKBAd) p269io.netty.util.internal.VVpVRy.eLbhX59K(zKBAd, "rejectedHandler");
    }

    public static Runnable c8t6q(Queue queue) {
        Runnable runnable;
        do {
            runnable = (Runnable) queue.poll();
        } while (runnable == LNd998w.pz7TsV);
        return runnable;
    }

    public static void mam7B() {
        throw new RejectedExecutionException("event executor terminated");
    }

    private void um2Aw() {
        if (this.kEFka3 == 1 && egwiL.compareAndSet(this, 1, 2)) {
            try {
                ahxwvx7();
            } catch (Throwable th2) {
                egwiL.compareAndSet(this, 2, 1);
                throw th2;
            }
        }
    }

    private void yFlnvGrD(Runnable runnable) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "task");
        xh7Miikf(runnable, qIyFhFZs(runnable));
    }

    public void aaT6EaG(Runnable runnable) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "task");
        if (m9CVKvQy(runnable)) {
            return;
        }
        rJf1uA1G(runnable);
    }

    public final void ahxwvx7() {
        this.ca3iT.execute(new AAnYcst());
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) throws InterruptedException {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(timeUnit, Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL);
        if (jNLC3lHE()) {
            throw new IllegalStateException("cannot await termination of the current thread");
        }
        this.xnFvJEz.await(j10, timeUnit);
        return isTerminated();
    }

    public boolean b1ka9(Runnable runnable) {
        return this.dNE3s.remove(p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "task"));
    }

    public void bxY7oY(boolean z10) {
        if (z10) {
            return;
        }
        this.dNE3s.offer(LNd998w.pz7TsV);
    }

    public final boolean e6rmnLZn() {
        Runnable runnableG6RGH0;
        p269io.netty.util.internal.Gyx10a gyx10a = this.zYD7SXW6;
        if (gyx10a == null || gyx10a.isEmpty()) {
            return true;
        }
        long jAB0u11 = aB0u11();
        do {
            runnableG6RGH0 = g6RGH0(jAB0u11);
            if (runnableG6RGH0 == null) {
                return true;
            }
        } while (this.dNE3s.offer(runnableG6RGH0));
        this.zYD7SXW6.add((AfGFIA) runnableG6RGH0);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0032  */
    public boolean ewis9(long j10) {
        long jAB0u11;
        e6rmnLZn();
        Runnable runnableSjlceay = sjlceay();
        if (runnableSjlceay == null) {
            hOufK();
            return false;
        }
        long jAB0u12 = j10 > 0 ? aB0u11() + j10 : 0L;
        long j11 = 0;
        do {
            Ia.MY3jR.qLLw0g(runnableSjlceay);
            j11++;
            if ((63 & j11) == 0) {
                jAB0u11 = aB0u11();
                if (jAB0u11 < jAB0u12) {
                    runnableSjlceay = sjlceay();
                }
            } else {
                runnableSjlceay = sjlceay();
            }
            hOufK();
            this.qLTwSRg = jAB0u11;
            return true;
        } while (runnableSjlceay != null);
        jAB0u11 = aB0u11();
        hOufK();
        this.qLTwSRg = jAB0u11;
        return true;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        yFlnvGrD(runnable);
    }

    public boolean hLnhOuCL() {
        return !this.dNE3s.isEmpty();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        p9kPGd("invokeAll");
        return super.invokeAll(collection);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        p9kPGd("invokeAny");
        return super.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.kEFka3 >= 4;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.kEFka3 == 5;
    }

    @Override // Ia.MY3jR
    public void ivfTYNl(Runnable runnable) {
        kD6QDVn(runnable);
    }

    public final boolean j7Fl83(int i10) throws Throwable {
        if (i10 != 1) {
            return false;
        }
        try {
            ahxwvx7();
            return false;
        } catch (Throwable th2) {
            egwiL.set(this, 5);
            this.lxTJQA.oyaOvpOs(th2);
            if (!(th2 instanceof Exception)) {
                p269io.netty.util.internal.U080F.o2Yc6s8(th2);
            }
            return true;
        }
    }

    @Override // Ia.VVpVRy
    public boolean jcL6PiUV(Thread thread) {
        return thread == this.i2VlO;
    }

    @Override // Ia.U080F
    public boolean jwHWK() {
        return this.kEFka3 >= 3;
    }

    public final void kD6QDVn(Runnable runnable) {
        xh7Miikf((Runnable) p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "task"), false);
    }

    public final boolean l7N8t() {
        boolean z10 = false;
        while (!this.cOkM2.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.cOkM2);
            this.cOkM2.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    Ia.MY3jR.dUI84((Runnable) it2.next());
                } catch (Throwable th2) {
                    unpHX.warn("Shutdown hook raised an exception.", th2);
                }
                z10 = true;
            }
        }
        if (z10) {
            this.qLTwSRg = aB0u11();
        }
        return z10;
    }

    @Override // Ia.U080F
    public AXWzg4r m7KrVcu() {
        return this.lxTJQA;
    }

    public final boolean m9CVKvQy(Runnable runnable) {
        if (isShutdown()) {
            mam7B();
        }
        return this.dNE3s.offer(runnable);
    }

    public boolean mVdmkF() {
        boolean zE6rmnLZn;
        boolean z10 = false;
        do {
            zE6rmnLZn = e6rmnLZn();
            if (sgsBv(this.dNE3s)) {
                z10 = true;
            }
        } while (!zE6rmnLZn);
        if (z10) {
            this.qLTwSRg = aB0u11();
        }
        hOufK();
        return z10;
    }

    public void mVyDwN() {
        this.qLTwSRg = aB0u11();
    }

    public final int mtvoSHYx() {
        int i10 = 0;
        while (true) {
            Runnable runnable = (Runnable) this.dNE3s.poll();
            if (runnable == null) {
                return i10;
            }
            if (LNd998w.pz7TsV != runnable) {
                i10++;
            }
        }
    }

    public boolean ouycaSm() {
        if (!jwHWK()) {
            return false;
        }
        if (!jNLC3lHE()) {
            throw new IllegalStateException("must be invoked from an event loop");
        }
        zlPyDfl();
        if (this.aunfN == 0) {
            this.aunfN = aB0u11();
        }
        if (mVdmkF() || l7N8t()) {
            if (isShutdown() || this.nhkrxQ == 0) {
                return true;
            }
            this.dNE3s.offer(LNd998w.pz7TsV);
            return false;
        }
        long jAB0u11 = aB0u11();
        if (isShutdown() || jAB0u11 - this.aunfN > this.gzG2nSGx || jAB0u11 - this.qLTwSRg > this.nhkrxQ) {
            return true;
        }
        this.dNE3s.offer(LNd998w.pz7TsV);
        try {
            Thread.sleep(100L);
        } catch (InterruptedException unused) {
        }
        return false;
    }

    public final void p9kPGd(String str) {
        if (jNLC3lHE()) {
            throw new RejectedExecutionException("Calling " + str + " from within the EventLoop is not allowed");
        }
    }

    public boolean qIyFhFZs(Runnable runnable) {
        return true;
    }

    @Override // Ia.U080F
    public AXWzg4r rGuJugJ(long j10, long j11, TimeUnit timeUnit) {
        p269io.netty.util.internal.VVpVRy.rjljd6i(j10, "quietPeriod");
        if (j11 < j10) {
            throw new IllegalArgumentException("timeout: " + j11 + " (expected >= quietPeriod (" + j10 + "))");
        }
        p269io.netty.util.internal.VVpVRy.eLbhX59K(timeUnit, Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL);
        if (jwHWK()) {
            return m7KrVcu();
        }
        boolean zJNLC3lHE = jNLC3lHE();
        while (!jwHWK()) {
            int i10 = this.kEFka3;
            int i11 = 3;
            boolean z10 = true;
            if (!zJNLC3lHE && i10 != 1 && i10 != 2) {
                z10 = false;
                i11 = i10;
            }
            if (egwiL.compareAndSet(this, i10, i11)) {
                this.nhkrxQ = timeUnit.toNanos(j10);
                this.gzG2nSGx = timeUnit.toNanos(j11);
                if (j7Fl83(i10)) {
                    return this.lxTJQA;
                }
                if (z10) {
                    this.dNE3s.offer(LNd998w.pz7TsV);
                    if (!this.sRtu3PUY) {
                        bxY7oY(zJNLC3lHE);
                    }
                }
                return m7KrVcu();
            }
        }
        return m7KrVcu();
    }

    public final void rJf1uA1G(Runnable runnable) {
        this.lw3QOa.eszJ2B0a(runnable, this);
    }

    public final boolean sgsBv(Queue queue) {
        Runnable runnableC8t6q = c8t6q(queue);
        if (runnableC8t6q == null) {
            return false;
        }
        do {
            Ia.MY3jR.qLLw0g(runnableC8t6q);
            runnableC8t6q = c8t6q(queue);
        } while (runnableC8t6q != null);
        return true;
    }

    @Override // Ia.MY3jR, java.util.concurrent.ExecutorService, Ia.U080F
    public void shutdown() {
        if (isShutdown()) {
            return;
        }
        boolean zJNLC3lHE = jNLC3lHE();
        while (!jwHWK()) {
            int i10 = this.kEFka3;
            int i11 = 4;
            boolean z10 = true;
            if (!zJNLC3lHE && i10 != 1 && i10 != 2 && i10 != 3) {
                z10 = false;
                i11 = i10;
            }
            if (egwiL.compareAndSet(this, i10, i11)) {
                if (!j7Fl83(i10) && z10) {
                    this.dNE3s.offer(LNd998w.pz7TsV);
                    if (this.sRtu3PUY) {
                        return;
                    }
                    bxY7oY(zJNLC3lHE);
                    return;
                }
                return;
            }
        }
    }

    public Runnable sjlceay() {
        return c8t6q(this.dNE3s);
    }

    public abstract void smw6jwGK();

    public final void xh7Miikf(Runnable runnable, boolean z10) {
        boolean zB1ka9;
        boolean zJNLC3lHE = jNLC3lHE();
        aaT6EaG(runnable);
        if (!zJNLC3lHE) {
            um2Aw();
            if (isShutdown()) {
                try {
                    zB1ka9 = b1ka9(runnable);
                } catch (UnsupportedOperationException unused) {
                    zB1ka9 = false;
                }
                if (zB1ka9) {
                    mam7B();
                }
            }
        }
        if (this.sRtu3PUY || !z10) {
            return;
        }
        bxY7oY(zJNLC3lHE);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        p9kPGd("invokeAll");
        return super.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        p9kPGd("invokeAny");
        return super.invokeAny(collection, j10, timeUnit);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public void hOufK() {
    }

    public void zqwV0() {
    }
}
