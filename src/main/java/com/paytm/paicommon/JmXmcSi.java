package com.paytm.paicommon;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi {
    public static final Executor aXYSYCVY;
    public static final JmXmcSi eszJ2B0a = new JmXmcSi();

    static {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewCachedThreadPool, "newCachedThreadPool(...)");
        aXYSYCVY = executorServiceNewCachedThreadPool;
    }

    public final void aXYSYCVY(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        aXYSYCVY.execute(runnable);
    }

    public final UjGBKKw eLbhX59K() {
        return Q5YIo.aXYSYCVY();
    }

    public final void eszJ2B0a(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        new Thread(runnable).start();
    }

    public final UjGBKKw zDWsfFRp() {
        return Q5YIo.eLbhX59K();
    }
}
