package Ia;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class MY3jR extends AbstractExecutorService implements VVpVRy, AutoCloseable {
    public static final p269io.netty.util.internal.logging.LNd998w gmzPK = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(MY3jR.class);
    public final U080F njNibPNp;
    public final Collection vo5p9AUA;

    public MY3jR() {
        this(null);
    }

    public static void dUI84(Runnable runnable) {
        runnable.run();
    }

    public static void qLLw0g(Runnable runnable) {
        try {
            dUI84(runnable);
        } catch (Throwable th2) {
            gmzPK.warn("A task raised an exception. Task: {}", runnable, th2);
        }
    }

    @Override // Ia.U080F, java.lang.AutoCloseable
    public /* synthetic */ void close() {
        n0wir8t.VI3TfJlk.eszJ2B0a(this);
    }

    @Override // Ia.VVpVRy
    public AXWzg4r htsFy(Object obj) {
        return new I1KGSb0S(this, obj);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.vo5p9AUA.iterator();
    }

    public void ivfTYNl(Runnable runnable) {
        execute(runnable);
    }

    @Override // Ia.VVpVRy
    public boolean jNLC3lHE() {
        return jcL6PiUV(Thread.currentThread());
    }

    @Override // Ia.U080F
    public AXWzg4r lLajV96G() {
        return rGuJugJ(2L, 15L, TimeUnit.SECONDS);
    }

    @Override // Ia.VVpVRy
    public AXWzg4r newFailedFuture(Throwable th2) {
        return new VI3TfJlk(this, th2);
    }

    @Override // Ia.VVpVRy
    public PGzD6265 newPromise() {
        return new Lx1jI(this);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return new GMtmhHQ(this, runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService, Ia.U080F
    public abstract void shutdown();

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        shutdown();
        return Collections.EMPTY_LIST;
    }

    public MY3jR(U080F u080f) {
        this.vo5p9AUA = Collections.singleton(this);
        this.njNibPNp = u080f;
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new GMtmhHQ(this, callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public AXWzg4r submit(Runnable runnable) {
        return (AXWzg4r) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public AXWzg4r submit(Runnable runnable, Object obj) {
        return (AXWzg4r) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public AXWzg4r submit(Callable callable) {
        return (AXWzg4r) super.submit(callable);
    }

    @Override // Ia.U080F
    public VVpVRy next() {
        return this;
    }
}
