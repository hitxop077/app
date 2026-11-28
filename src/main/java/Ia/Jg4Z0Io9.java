package Ia;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Jg4Z0Io9 extends Ia.LNd998w implements RkdvoZ {
    public static final Jg4Z0Io9 lw3QOa;
    public static final p269io.netty.util.internal.logging.LNd998w sRtu3PUY;
    public static final long ytgMq;
    public final AtomicBoolean bBHqyf;
    public final AXWzg4r cOkM2;
    public final LNd998w ca3iT;
    public final BlockingQueue dNE3s = new LinkedBlockingQueue();
    public final AfGFIA i2VlO;
    public volatile Thread xnFvJEz;
    public final ThreadFactory zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements PrivilegedAction {
        public final /* synthetic */ Thread eszJ2B0a;

        public AAnYcst(Thread thread) {
            this.eszJ2B0a = thread;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public ClassLoader run() {
            return this.eszJ2B0a.getContextClassLoader();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements Runnable {
        public LNd998w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                Runnable runnableLRish = Jg4Z0Io9.this.lRish();
                if (runnableLRish != null) {
                    try {
                        Ia.MY3jR.dUI84(runnableLRish);
                    } catch (Throwable th2) {
                        Jg4Z0Io9.sRtu3PUY.warn("Unexpected exception from the global event executor: ", th2);
                    }
                    if (runnableLRish != Jg4Z0Io9.this.i2VlO) {
                        continue;
                    }
                }
                Jg4Z0Io9 jg4Z0Io9 = Jg4Z0Io9.this;
                p269io.netty.util.internal.Gyx10a gyx10a = jg4Z0Io9.zYD7SXW6;
                if (jg4Z0Io9.dNE3s.isEmpty() && (gyx10a == null || gyx10a.size() == 1)) {
                    Jg4Z0Io9.this.bBHqyf.compareAndSet(true, false);
                    if (Jg4Z0Io9.this.dNE3s.isEmpty() || !Jg4Z0Io9.this.bBHqyf.compareAndSet(false, true)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements PrivilegedAction {
        public final /* synthetic */ ClassLoader aXYSYCVY;
        public final /* synthetic */ Thread eszJ2B0a;

        public RFQ3AA8(Thread thread, ClassLoader classLoader) {
            this.eszJ2B0a = thread;
            this.aXYSYCVY = classLoader;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void run() {
            this.eszJ2B0a.setContextClassLoader(this.aXYSYCVY);
            return null;
        }
    }

    static {
        p269io.netty.util.internal.logging.LNd998w lNd998wAXYSYCVY = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(Jg4Z0Io9.class);
        sRtu3PUY = lNd998wAXYSYCVY;
        int iIvfTYNl = p269io.netty.util.internal.LksRT6.ivfTYNl("io.netty.globalEventExecutor.quietPeriodSeconds", 1);
        int i10 = iIvfTYNl > 0 ? iIvfTYNl : 1;
        lNd998wAXYSYCVY.debug("-Dio.netty.globalEventExecutor.quietPeriodSeconds: {}", Integer.valueOf(i10));
        ytgMq = TimeUnit.SECONDS.toNanos(i10);
        lw3QOa = new Jg4Z0Io9();
    }

    public Jg4Z0Io9() {
        Callable callable = Executors.callable(new MY3jR(), null);
        long jAB0u11 = aB0u11();
        long j10 = ytgMq;
        AfGFIA afGFIA = new AfGFIA(this, callable, Ia.LNd998w.gbFHS2(jAB0u11, j10), -j10);
        this.i2VlO = afGFIA;
        this.ca3iT = new LNd998w();
        this.bBHqyf = new AtomicBoolean();
        k3b39g5(afGFIA);
        this.zigsCJW = p269io.netty.util.internal.RkdvoZ.eLbhX59K(new Bv3FS(Bv3FS.aXYSYCVY(Jg4Z0Io9.class), false, 5, null), this);
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        p269io.netty.util.internal.PGzD6265.zDWsfFRp(unsupportedOperationException, Jg4Z0Io9.class, "terminationFuture");
        this.cOkM2 = new VI3TfJlk(this, unsupportedOperationException);
    }

    private void t6NhO2(Runnable runnable) {
        this.dNE3s.add(p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "task"));
    }

    public static void zY0gbzI(Thread thread, ClassLoader classLoader) {
        AccessController.doPrivileged(new RFQ3AA8(thread, classLoader));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return false;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        znIff(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // Ia.VVpVRy
    public boolean jcL6PiUV(Thread thread) {
        return thread == this.xnFvJEz;
    }

    @Override // Ia.U080F
    public boolean jwHWK() {
        return false;
    }

    public final void kHUok5hr() {
        long jAB0u11 = aB0u11();
        Runnable runnableG6RGH0 = g6RGH0(jAB0u11);
        while (runnableG6RGH0 != null) {
            this.dNE3s.add(runnableG6RGH0);
            runnableG6RGH0 = g6RGH0(jAB0u11);
        }
    }

    public Runnable lRish() {
        Runnable runnable;
        BlockingQueue blockingQueue = this.dNE3s;
        do {
            AfGFIA afGFIAJQ1un5PA = jQ1un5PA();
            runnable = null;
            if (afGFIAJQ1un5PA == null) {
                try {
                    return (Runnable) blockingQueue.take();
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            long jCn2fu = afGFIAJQ1un5PA.cn2fu();
            if (jCn2fu > 0) {
                try {
                    runnable = (Runnable) blockingQueue.poll(jCn2fu, TimeUnit.NANOSECONDS);
                } catch (InterruptedException unused2) {
                    return null;
                }
            }
            if (runnable == null) {
                kHUok5hr();
                runnable = (Runnable) blockingQueue.poll();
            }
        } while (runnable == null);
        return runnable;
    }

    @Override // Ia.U080F
    public AXWzg4r m7KrVcu() {
        return this.cOkM2;
    }

    @Override // Ia.U080F
    public AXWzg4r rGuJugJ(long j10, long j11, TimeUnit timeUnit) {
        return m7KrVcu();
    }

    @Override // Ia.MY3jR, java.util.concurrent.ExecutorService, Ia.U080F
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    public final void xaBTL6e() {
        if (this.bBHqyf.compareAndSet(false, true)) {
            Thread threadCurrentThread = Thread.currentThread();
            ClassLoader classLoader = (ClassLoader) AccessController.doPrivileged(new AAnYcst(threadCurrentThread));
            zY0gbzI(threadCurrentThread, null);
            try {
                Thread threadNewThread = this.zigsCJW.newThread(this.ca3iT);
                zY0gbzI(threadNewThread, null);
                this.xnFvJEz = threadNewThread;
                threadNewThread.start();
            } finally {
                zY0gbzI(threadCurrentThread, classLoader);
            }
        }
    }

    public final void znIff(Runnable runnable) {
        t6NhO2((Runnable) p269io.netty.util.internal.VVpVRy.eLbhX59K(runnable, "task"));
        if (jNLC3lHE()) {
            return;
        }
        xaBTL6e();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public MY3jR() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }
}
