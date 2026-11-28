package V4;

import android.os.Process;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;
import kotlinx.coroutines.ZIAa4n;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class BgOcqi {
    public static final Lazy eszJ2B0a = LazyKt.lazy(new Function0() { // from class: V4.QLaNltKD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return BgOcqi.aXYSYCVY();
        }
    });
    public static final AtomicInteger aXYSYCVY = new AtomicInteger(1);

    public static final ZIAa4n aXYSYCVY() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: V4.YcaGN
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BgOcqi.eszJ2B0a(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return Ctz0A.eLbhX59K(executorServiceNewSingleThreadExecutor);
    }

    public static final void eLbhX59K(Runnable runnable) {
        try {
            Process.setThreadPriority(10);
        } catch (Throwable unused) {
        }
        runnable.run();
    }

    public static final Thread eszJ2B0a(final Runnable runnable) {
        Thread thread = new Thread(new Runnable() { // from class: V4.CWlPQz9u
            @Override // java.lang.Runnable
            public final void run() {
                BgOcqi.eLbhX59K(runnable);
            }
        }, "paytm-integrity-exp-" + aXYSYCVY.getAndIncrement());
        thread.setDaemon(true);
        thread.setPriority(1);
        return thread;
    }
}
