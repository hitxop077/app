package Ia;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface U080F extends ScheduledExecutorService, Iterable, AutoCloseable {
    /* synthetic */ default void close() {
        n0wir8t.VI3TfJlk.eszJ2B0a(this);
    }

    boolean jwHWK();

    AXWzg4r lLajV96G();

    AXWzg4r m7KrVcu();

    VVpVRy next();

    AXWzg4r rGuJugJ(long j10, long j11, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    Qq2TyU2J schedule(Runnable runnable, long j10, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    Qq2TyU2J schedule(Callable callable, long j10, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    Qq2TyU2J scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit);

    @Override // java.util.concurrent.ScheduledExecutorService
    Qq2TyU2J scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit);

    @Override // java.util.concurrent.ExecutorService
    void shutdown();

    @Override // java.util.concurrent.ExecutorService
    AXWzg4r submit(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService
    AXWzg4r submit(Runnable runnable, Object obj);

    @Override // java.util.concurrent.ExecutorService
    AXWzg4r submit(Callable callable);
}
