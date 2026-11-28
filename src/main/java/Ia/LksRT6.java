package Ia;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LksRT6 extends AAnYcst {
    public final AtomicInteger gmzPK;
    public final VVpVRy[] njNibPNp;
    public final Set vo5p9AUA;
    public final SFMiYa.MY3jR xINpNt2d;
    public final PGzD6265 zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements JmXmcSi {
        public MY3jR() {
        }

        @Override // Ia.JmXmcSi
        public void eszJ2B0a(AXWzg4r aXWzg4r) {
            if (LksRT6.this.gmzPK.incrementAndGet() == LksRT6.this.njNibPNp.length) {
                LksRT6.this.zYD7SXW6.eImdmIyv(null);
            }
        }
    }

    public LksRT6(int i10, Executor executor, Object... objArr) {
        this(i10, executor, GU39Hcg.eszJ2B0a, objArr);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        long jNanoTime;
        long jNanoTime2 = System.nanoTime() + timeUnit.toNanos(j10);
        loop0: for (VVpVRy vVpVRy : this.njNibPNp) {
            do {
                jNanoTime = jNanoTime2 - System.nanoTime();
                if (jNanoTime <= 0) {
                    break loop0;
                }
            } while (!vVpVRy.awaitTermination(jNanoTime, TimeUnit.NANOSECONDS));
        }
        return isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        for (VVpVRy vVpVRy : this.njNibPNp) {
            if (!vVpVRy.isShutdown()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        for (VVpVRy vVpVRy : this.njNibPNp) {
            if (!vVpVRy.isTerminated()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.vo5p9AUA.iterator();
    }

    @Override // Ia.U080F
    public boolean jwHWK() {
        for (VVpVRy vVpVRy : this.njNibPNp) {
            if (!vVpVRy.jwHWK()) {
                return false;
            }
        }
        return true;
    }

    @Override // Ia.U080F
    public AXWzg4r m7KrVcu() {
        return this.zYD7SXW6;
    }

    @Override // Ia.U080F
    public VVpVRy next() {
        return this.xINpNt2d.next();
    }

    public abstract VVpVRy q1ORKN(Executor executor, Object... objArr);

    @Override // Ia.U080F
    public AXWzg4r rGuJugJ(long j10, long j11, TimeUnit timeUnit) {
        for (VVpVRy vVpVRy : this.njNibPNp) {
            vVpVRy.rGuJugJ(j10, j11, timeUnit);
        }
        return m7KrVcu();
    }

    @Override // Ia.AAnYcst, Ia.U080F, java.util.concurrent.ExecutorService
    public void shutdown() {
        for (VVpVRy vVpVRy : this.njNibPNp) {
            vVpVRy.shutdown();
        }
    }

    public abstract ThreadFactory yxejkub();

    public LksRT6(int i10, Executor executor, SFMiYa sFMiYa, Object... objArr) {
        this.gmzPK = new AtomicInteger();
        this.zYD7SXW6 = new Lx1jI(Jg4Z0Io9.lw3QOa);
        p269io.netty.util.internal.VVpVRy.osx7Pl0E(i10, "nThreads");
        executor = executor == null ? new UjGBKKw(yxejkub()) : executor;
        this.njNibPNp = new VVpVRy[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            try {
                try {
                    this.njNibPNp[i12] = q1ORKN(executor, objArr);
                } catch (Exception e10) {
                    throw new IllegalStateException("failed to create a child event loop", e10);
                }
            } catch (Throwable th2) {
                for (int i13 = 0; i13 < i12; i13++) {
                    this.njNibPNp[i13].lLajV96G();
                }
                while (i11 < i12) {
                    VVpVRy vVpVRy = this.njNibPNp[i11];
                    while (!vVpVRy.isTerminated()) {
                        try {
                            vVpVRy.awaitTermination(2147483647L, TimeUnit.SECONDS);
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw th2;
                        }
                    }
                    i11++;
                }
                throw th2;
            }
        }
        this.xINpNt2d = sFMiYa.eszJ2B0a(this.njNibPNp);
        MY3jR mY3jR = new MY3jR();
        VVpVRy[] vVpVRyArr = this.njNibPNp;
        int length = vVpVRyArr.length;
        while (i11 < length) {
            vVpVRyArr[i11].m7KrVcu().eszJ2B0a(mY3jR);
            i11++;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(this.njNibPNp.length);
        Collections.addAll(linkedHashSet, this.njNibPNp);
        this.vo5p9AUA = Collections.unmodifiableSet(linkedHashSet);
    }
}
