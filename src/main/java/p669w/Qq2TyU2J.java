package p669w;

import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import p579t.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Qq2TyU2J {

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends LNd998w {
        public final /* synthetic */ long gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ ExecutorService vo5p9AUA;
        public final /* synthetic */ TimeUnit zYD7SXW6;

        public AAnYcst(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
            this.njNibPNp = str;
            this.vo5p9AUA = executorService;
            this.gmzPK = j10;
            this.zYD7SXW6 = timeUnit;
        }

        @Override // p669w.LNd998w
        public void eszJ2B0a() {
            try {
                W7Cnq5.osx7Pl0E().aXYSYCVY("Executing shutdown hook for " + this.njNibPNp);
                this.vo5p9AUA.shutdown();
                if (this.vo5p9AUA.awaitTermination(this.gmzPK, this.zYD7SXW6)) {
                    return;
                }
                W7Cnq5.osx7Pl0E().aXYSYCVY(this.njNibPNp + " did not shut down in the allocated time. Requesting immediate shutdown.");
                this.vo5p9AUA.shutdownNow();
            } catch (InterruptedException unused) {
                W7Cnq5.osx7Pl0E().aXYSYCVY(String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", this.njNibPNp));
                this.vo5p9AUA.shutdownNow();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ThreadFactory {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ AtomicLong vo5p9AUA;

        /* JADX INFO: renamed from: w.Qq2TyU2J$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        /* JADX INFO: loaded from: classes8.dex */
        public class C2305MY3jR extends LNd998w {
            public final /* synthetic */ Runnable njNibPNp;

            public C2305MY3jR(Runnable runnable) {
                this.njNibPNp = runnable;
            }

            @Override // p669w.LNd998w
            public void eszJ2B0a() {
                this.njNibPNp.run();
            }
        }

        public MY3jR(String str, AtomicLong atomicLong) {
            this.njNibPNp = str;
            this.vo5p9AUA = atomicLong;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(new C2305MY3jR(runnable));
            threadNewThread.setName(this.njNibPNp + this.vo5p9AUA.getAndIncrement());
            return threadNewThread;
        }
    }

    public static void aXYSYCVY(String str, ExecutorService executorService, long j10, TimeUnit timeUnit) {
        Runtime.getRuntime().addShutdownHook(new Thread(new AAnYcst(str, executorService, j10, timeUnit), "Crashlytics Shutdown Hook for " + str));
    }

    public static ExecutorService eLbhX59K(String str) {
        ExecutorService executorServiceIvfTYNl = ivfTYNl(zDWsfFRp(str), new ThreadPoolExecutor.DiscardPolicy());
        eszJ2B0a(str, executorServiceIvfTYNl);
        return executorServiceIvfTYNl;
    }

    public static void eszJ2B0a(String str, ExecutorService executorService) {
        aXYSYCVY(str, executorService, 2L, TimeUnit.SECONDS);
    }

    public static ExecutorService ivfTYNl(ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        return Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler));
    }

    public static ThreadFactory zDWsfFRp(String str) {
        return new MY3jR(str, new AtomicLong(1L));
    }
}
