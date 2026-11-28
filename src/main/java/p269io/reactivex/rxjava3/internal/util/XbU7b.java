package p269io.reactivex.rxjava3.internal.util;

import java.util.concurrent.atomic.AtomicInteger;
import ju.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XbU7b {
    public static void aXYSYCVY(AAnYcst aAnYcst, Throwable th2, AtomicInteger atomicInteger, AAnYcst aAnYcst2) {
        if (aAnYcst2.tryAddThrowableOrReport(th2) && atomicInteger.getAndIncrement() == 0) {
            aAnYcst2.tryTerminateConsumer(aAnYcst);
        }
    }

    public static boolean eLbhX59K(AAnYcst aAnYcst, Object obj, AtomicInteger atomicInteger, AAnYcst aAnYcst2) {
        if (atomicInteger.get() == 0 && atomicInteger.compareAndSet(0, 1)) {
            aAnYcst.onNext(obj);
            if (atomicInteger.decrementAndGet() == 0) {
                return true;
            }
            aAnYcst2.tryTerminateConsumer(aAnYcst);
        }
        return false;
    }

    public static void eszJ2B0a(AAnYcst aAnYcst, AtomicInteger atomicInteger, AAnYcst aAnYcst2) {
        if (atomicInteger.getAndIncrement() == 0) {
            aAnYcst2.tryTerminateConsumer(aAnYcst);
        }
    }
}
