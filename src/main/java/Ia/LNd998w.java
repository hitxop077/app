package Ia;

import java.util.Comparator;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w extends Ia.MY3jR {
    public long xINpNt2d;
    public p269io.netty.util.internal.Gyx10a zYD7SXW6;
    public static final Comparator fdmP9GD = new MY3jR();
    public static final long vskcqLTQ = System.nanoTime();
    public static final Runnable pz7TsV = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Comparator {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public int compare(AfGFIA afGFIA, AfGFIA afGFIA2) {
            return afGFIA.compareTo(afGFIA2);
        }
    }

    public LNd998w() {
    }

    public static long cn2fu(long j10) {
        return AfGFIA.supclA(qCP0O(), j10);
    }

    public static long gbFHS2(long j10, long j11) {
        long j12 = j10 + j11;
        return j12 < 0 ? LongCompanionObject.MAX_VALUE : j12;
    }

    public static boolean nZaGFW(Queue queue) {
        return queue == null || queue.isEmpty();
    }

    public static long qCP0O() {
        return System.nanoTime() - vskcqLTQ;
    }

    public long aB0u11() {
        return qCP0O();
    }

    public final void e0iijGfH(AfGFIA afGFIA) {
        if (jNLC3lHE()) {
            r1Qlf().ajI4U(afGFIA);
        } else {
            ivfTYNl(afGFIA);
        }
    }

    public final Runnable g6RGH0(long j10) {
        AfGFIA afGFIAJQ1un5PA = jQ1un5PA();
        if (afGFIAJQ1un5PA == null || afGFIAJQ1un5PA.gbFHS2() - j10 > 0) {
            return null;
        }
        this.zYD7SXW6.remove();
        afGFIAJQ1un5PA.yRhi0ouT();
        return afGFIAJQ1un5PA;
    }

    public final AfGFIA jQ1un5PA() {
        p269io.netty.util.internal.Gyx10a gyx10a = this.zYD7SXW6;
        if (gyx10a != null) {
            return (AfGFIA) gyx10a.peek();
        }
        return null;
    }

    public final void k3b39g5(AfGFIA afGFIA) {
        if (afGFIA.e13FQ6() == 0) {
            long j10 = this.xINpNt2d + 1;
            this.xINpNt2d = j10;
            afGFIA.iQPti(j10);
        }
        r1Qlf().add(afGFIA);
    }

    public final void owktvLvb(long j10, TimeUnit timeUnit) {
        dSqtT(j10, timeUnit);
    }

    public boolean q1ORKN(long j10) {
        return true;
    }

    public p269io.netty.util.internal.Gyx10a r1Qlf() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new p269io.netty.util.internal.N1vNRFSd(fdmP9GD, 11);
        }
        return this.zYD7SXW6;
    }

    public final long tV9jQB5() {
        AfGFIA afGFIAJQ1un5PA = jQ1un5PA();
        if (afGFIAJQ1un5PA != null) {
            return afGFIAJQ1un5PA.gbFHS2();
        }
        return -1L;
    }

    public final Qq2TyU2J xtDvlagA(AfGFIA afGFIA) {
        if (jNLC3lHE()) {
            k3b39g5(afGFIA);
            return afGFIA;
        }
        long jGbFHS2 = afGFIA.gbFHS2();
        if (yxejkub(jGbFHS2)) {
            execute(afGFIA);
            return afGFIA;
        }
        ivfTYNl(afGFIA);
        if (q1ORKN(jGbFHS2)) {
            execute(pz7TsV);
        }
        return afGFIA;
    }

    public boolean yxejkub(long j10) {
        return true;
    }

    public void zlPyDfl() {
        p269io.netty.util.internal.Gyx10a gyx10a = this.zYD7SXW6;
        if (nZaGFW(gyx10a)) {
            return;
        }
        for (AfGFIA afGFIA : (AfGFIA[]) gyx10a.toArray(new AfGFIA[0])) {
            afGFIA.zlPyDfl(false);
        }
        gyx10a.r5PETn();
    }

    public LNd998w(U080F u080f) {
        super(u080f);
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public Qq2TyU2J scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "command");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(timeUnit, Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL);
        if (j10 < 0) {
            throw new IllegalArgumentException(String.format("initialDelay: %d (expected: >= 0)", Long.valueOf(j10)));
        }
        if (j11 <= 0) {
            throw new IllegalArgumentException(String.format("period: %d (expected: > 0)", Long.valueOf(j11)));
        }
        owktvLvb(j10, timeUnit);
        owktvLvb(j11, timeUnit);
        return xtDvlagA(new AfGFIA(this, runnable, gbFHS2(aB0u11(), timeUnit.toNanos(j10)), timeUnit.toNanos(j11)));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public Qq2TyU2J scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "command");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(timeUnit, Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL);
        if (j10 < 0) {
            throw new IllegalArgumentException(String.format("initialDelay: %d (expected: >= 0)", Long.valueOf(j10)));
        }
        if (j11 <= 0) {
            throw new IllegalArgumentException(String.format("delay: %d (expected: > 0)", Long.valueOf(j11)));
        }
        owktvLvb(j10, timeUnit);
        owktvLvb(j11, timeUnit);
        return xtDvlagA(new AfGFIA(this, runnable, gbFHS2(aB0u11(), timeUnit.toNanos(j10)), -timeUnit.toNanos(j11)));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public Qq2TyU2J schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "command");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(timeUnit, Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL);
        if (j10 < 0) {
            j10 = 0;
        }
        owktvLvb(j10, timeUnit);
        return xtDvlagA(new AfGFIA(this, runnable, gbFHS2(aB0u11(), timeUnit.toNanos(j10))));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public Qq2TyU2J schedule(Callable callable, long j10, TimeUnit timeUnit) {
        p269io.netty.util.internal.VVpVRy.eLbhX59K(callable, "callable");
        p269io.netty.util.internal.VVpVRy.eLbhX59K(timeUnit, Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL);
        if (j10 < 0) {
            j10 = 0;
        }
        owktvLvb(j10, timeUnit);
        return xtDvlagA(new AfGFIA(this, callable, gbFHS2(aB0u11(), timeUnit.toNanos(j10))));
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public void dSqtT(long j10, TimeUnit timeUnit) {
    }
}
