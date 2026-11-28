package X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static volatile X.MY3jR aXYSYCVY;
    public static final X.MY3jR eszJ2B0a;

    /* JADX INFO: renamed from: X.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C0227AAnYcst implements X.MY3jR {
        public C0227AAnYcst() {
        }

        public ExecutorService aXYSYCVY(int i10, ThreadFactory threadFactory, RFQ3AA8 rfq3aa8) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }

        @Override // X.MY3jR
        public ExecutorService eszJ2B0a(ThreadFactory threadFactory, RFQ3AA8 rfq3aa8) {
            return aXYSYCVY(1, threadFactory, rfq3aa8);
        }
    }

    static {
        C0227AAnYcst c0227AAnYcst = new C0227AAnYcst();
        eszJ2B0a = c0227AAnYcst;
        aXYSYCVY = c0227AAnYcst;
    }

    public static X.MY3jR eszJ2B0a() {
        return aXYSYCVY;
    }
}
