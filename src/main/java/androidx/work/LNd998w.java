package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Ctz0A;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements QChIE25g {
        @Override // androidx.work.QChIE25g
        public void aXYSYCVY(String methodName, int i10) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            zsspz4.MY3jR.zDWsfFRp(methodName, i10);
        }

        @Override // androidx.work.QChIE25g
        public void eLbhX59K(String methodName, int i10) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            zsspz4.MY3jR.eszJ2B0a(methodName, i10);
        }

        @Override // androidx.work.QChIE25g
        public void eszJ2B0a(String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            zsspz4.MY3jR.eLbhX59K(label);
        }

        @Override // androidx.work.QChIE25g
        public boolean isEnabled() {
            return zsspz4.MY3jR.oZ7qYn();
        }

        @Override // androidx.work.QChIE25g
        public void zDWsfFRp() {
            zsspz4.MY3jR.osx7Pl0E();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements ThreadFactory {
        public final AtomicInteger njNibPNp = new AtomicInteger(0);
        public final /* synthetic */ boolean vo5p9AUA;

        public MY3jR(boolean z10) {
            this.vo5p9AUA = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            return new Thread(runnable, (this.vo5p9AUA ? "WM.task-" : "androidx.work-") + this.njNibPNp.incrementAndGet());
        }
    }

    public static final Executor ivfTYNl(boolean z10) {
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new MY3jR(z10));
        Intrinsics.checkNotNullExpressionValue(executorServiceNewFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executorServiceNewFixedThreadPool;
    }

    public static final QChIE25g osx7Pl0E() {
        return new AAnYcst();
    }

    public static final Executor zDWsfFRp(CoroutineContext coroutineContext) {
        ContinuationInterceptor continuationInterceptor = coroutineContext != null ? (ContinuationInterceptor) coroutineContext.get(ContinuationInterceptor.INSTANCE) : null;
        kotlinx.coroutines.UjGBKKw ujGBKKw = continuationInterceptor instanceof kotlinx.coroutines.UjGBKKw ? (kotlinx.coroutines.UjGBKKw) continuationInterceptor : null;
        if (ujGBKKw != null) {
            return Ctz0A.eszJ2B0a(ujGBKKw);
        }
        return null;
    }
}
