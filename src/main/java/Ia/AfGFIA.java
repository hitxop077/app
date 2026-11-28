package Ia;

import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AfGFIA extends GMtmhHQ implements Qq2TyU2J, p269io.netty.util.internal.NUIvmoc {
    public int gzG2nSGx;
    public long kEFka3;
    public final long nhkrxQ;
    public long qLTwSRg;

    public AfGFIA(LNd998w lNd998w, Runnable runnable, long j10) {
        super(lNd998w, runnable);
        this.gzG2nSGx = -1;
        this.kEFka3 = j10;
        this.nhkrxQ = 0L;
    }

    public static long rCZ0V(long j10) {
        if (j10 != 0) {
            return j10;
        }
        throw new IllegalArgumentException("period: 0 (expected: != 0)");
    }

    public static long supclA(long j10, long j11) {
        if (j11 == 0) {
            return 0L;
        }
        return Math.max(0L, j11 - j10);
    }

    public final LNd998w ajI4U() {
        return (LNd998w) d3penA();
    }

    @Override // Ia.GMtmhHQ, Ia.Lx1jI
    public StringBuilder akPTh9t() {
        StringBuilder sbAkPTh9t = super.akPTh9t();
        sbAkPTh9t.setCharAt(sbAkPTh9t.length() - 1, ',');
        sbAkPTh9t.append(" deadline: ");
        sbAkPTh9t.append(this.kEFka3);
        sbAkPTh9t.append(", period: ");
        sbAkPTh9t.append(this.nhkrxQ);
        sbAkPTh9t.append(')');
        return sbAkPTh9t;
    }

    @Override // Ia.GMtmhHQ, Ia.Lx1jI, Ia.AXWzg4r, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        boolean zCancel = super.cancel(z10);
        if (zCancel) {
            ajI4U().e0iijGfH(this);
        }
        return zCancel;
    }

    public long cn2fu() {
        if (this.kEFka3 == 0) {
            return 0L;
        }
        return qCP0O(ajI4U().aB0u11());
    }

    @Override // Ia.Lx1jI
    public VVpVRy d3penA() {
        return super.d3penA();
    }

    public long e13FQ6() {
        return this.qLTwSRg;
    }

    public long gbFHS2() {
        return this.kEFka3;
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return timeUnit.convert(cn2fu(), TimeUnit.NANOSECONDS);
    }

    public AfGFIA iQPti(long j10) {
        if (this.qLTwSRg == 0) {
            this.qLTwSRg = j10;
        }
        return this;
    }

    @Override // p269io.netty.util.internal.NUIvmoc
    public int n84TFkA9(p269io.netty.util.internal.N1vNRFSd n1vNRFSd) {
        return this.gzG2nSGx;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: oFBLnx7, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        if (this == delayed) {
            return 0;
        }
        AfGFIA afGFIA = (AfGFIA) delayed;
        long jGbFHS2 = gbFHS2() - afGFIA.gbFHS2();
        if (jGbFHS2 < 0) {
            return -1;
        }
        return (jGbFHS2 <= 0 && this.qLTwSRg < afGFIA.qLTwSRg) ? -1 : 1;
    }

    public long qCP0O(long j10) {
        return supclA(j10, this.kEFka3);
    }

    @Override // p269io.netty.util.internal.NUIvmoc
    public void rJCQt16(p269io.netty.util.internal.N1vNRFSd n1vNRFSd, int i10) {
        this.gzG2nSGx = i10;
    }

    @Override // Ia.GMtmhHQ, java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        try {
            if (cn2fu() > 0) {
                if (isCancelled()) {
                    ajI4U().r1Qlf().ajI4U(this);
                    return;
                } else {
                    ajI4U().k3b39g5(this);
                    return;
                }
            }
            if (this.nhkrxQ == 0) {
                if (baBvqf()) {
                    pXVfQS(htsFy());
                }
            } else {
                if (isCancelled()) {
                    return;
                }
                htsFy();
                if (d3penA().isShutdown()) {
                    return;
                }
                long j10 = this.nhkrxQ;
                if (j10 > 0) {
                    this.kEFka3 += j10;
                } else {
                    this.kEFka3 = ajI4U().aB0u11() - this.nhkrxQ;
                }
                if (isCancelled()) {
                    return;
                }
                ajI4U().k3b39g5(this);
            }
        } catch (Throwable th2) {
            dhljW(th2);
        }
    }

    public void yRhi0ouT() {
        if (this.nhkrxQ == 0) {
            this.kEFka3 = 0L;
        }
    }

    public boolean zlPyDfl(boolean z10) {
        return super.cancel(z10);
    }

    public AfGFIA(LNd998w lNd998w, Runnable runnable, long j10, long j11) {
        super(lNd998w, runnable);
        this.gzG2nSGx = -1;
        this.kEFka3 = j10;
        this.nhkrxQ = rCZ0V(j11);
    }

    public AfGFIA(LNd998w lNd998w, Callable callable, long j10, long j11) {
        super(lNd998w, callable);
        this.gzG2nSGx = -1;
        this.kEFka3 = j10;
        this.nhkrxQ = rCZ0V(j11);
    }

    public AfGFIA(LNd998w lNd998w, Callable callable, long j10) {
        super(lNd998w, callable);
        this.gzG2nSGx = -1;
        this.kEFka3 = j10;
        this.nhkrxQ = 0L;
    }
}
