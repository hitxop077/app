package Q6;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class GU39Hcg {
    public static final ThreadFactory aXYSYCVY(final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        return new ThreadFactory() { // from class: Q6.W7Cnq5
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return GU39Hcg.eLbhX59K(name, atomicInteger, runnable);
            }
        };
    }

    public static final Thread eLbhX59K(String str, AtomicInteger atomicInteger, Runnable runnable) {
        Thread thread = new Thread(new ThreadGroup(str), runnable, str + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + atomicInteger.incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }
}
