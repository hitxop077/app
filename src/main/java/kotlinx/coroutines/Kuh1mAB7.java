package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Kuh1mAB7 extends VaiTyLF implements Runnable {
    private static volatile Thread _thread;
    public static final long dNE3s;
    private static volatile int debugStatus;
    public static final Kuh1mAB7 pz7TsV;

    static {
        Long l10;
        Kuh1mAB7 kuh1mAB7 = new Kuh1mAB7();
        pz7TsV = kuh1mAB7;
        PNhZ1c.aB0u11(kuh1mAB7, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        dNE3s = timeUnit.toNanos(l10.longValue());
    }

    public final boolean aaT6EaG() {
        int i10 = debugStatus;
        return i10 == 2 || i10 == 3;
    }

    public final boolean dQccS3() {
        return debugStatus == 4;
    }

    @Override // kotlinx.coroutines.VaiTyLF
    public void e0iijGfH(Runnable runnable) {
        if (dQccS3()) {
            lJEvO();
        }
        super.e0iijGfH(runnable);
    }

    @Override // kotlinx.coroutines.ROakya
    public void hFmLjv(long j10, VaiTyLF.RFQ3AA8 rfq3aa8) {
        lJEvO();
    }

    public final synchronized boolean hOufK() {
        if (aaT6EaG()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    public final void lJEvO() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized Thread lRish() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(pz7TsV.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    @Override // kotlinx.coroutines.VaiTyLF, kotlinx.coroutines.AL02fFI
    public IJQvNt rJCQt16(long j10, Runnable runnable, CoroutineContext coroutineContext) {
        return znIff(j10, runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zOwktvLvb;
        DuA2vx.eszJ2B0a.zDWsfFRp(this);
        RFQ3AA8.eszJ2B0a();
        try {
            if (!hOufK()) {
                if (zOwktvLvb) {
                    return;
                } else {
                    return;
                }
            }
            long j10 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jRD35B = rD35B();
                if (jRD35B == LongCompanionObject.MAX_VALUE) {
                    RFQ3AA8.eszJ2B0a();
                    long jNanoTime = System.nanoTime();
                    if (j10 == LongCompanionObject.MAX_VALUE) {
                        j10 = dNE3s + jNanoTime;
                    }
                    long j11 = j10 - jNanoTime;
                    if (j11 <= 0) {
                        if (zOwktvLvb) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jRD35B = RangesKt.coerceAtMost(jRD35B, j11);
                } else {
                    j10 = Long.MAX_VALUE;
                }
                if (jRD35B > 0) {
                    if (aaT6EaG()) {
                        if (zOwktvLvb) {
                            return;
                        } else {
                            return;
                        }
                    } else {
                        RFQ3AA8.eszJ2B0a();
                        LockSupport.parkNanos(this, jRD35B);
                    }
                }
            }
        } finally {
            _thread = null;
            xaBTL6e();
            RFQ3AA8.eszJ2B0a();
            if (!owktvLvb()) {
                sxIF4R1();
            }
        }
    }

    @Override // kotlinx.coroutines.VaiTyLF, kotlinx.coroutines.PNhZ1c
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.ROakya
    public Thread sxIF4R1() {
        Thread thread = _thread;
        return thread == null ? lRish() : thread;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        return "DefaultExecutor";
    }

    public final synchronized void xaBTL6e() {
        if (aaT6EaG()) {
            debugStatus = 3;
            pRC4y();
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }
}
