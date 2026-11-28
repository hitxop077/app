package i050z;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.IntCompanionObject;
import n0wir8t.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR implements ExecutorService, AutoCloseable {
    public static volatile int gmzPK;
    public static final long vo5p9AUA = TimeUnit.SECONDS.toMillis(10);
    public final ExecutorService njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public int aXYSYCVY;
        public long dUI84;
        public int eLbhX59K;
        public final boolean eszJ2B0a;
        public String osx7Pl0E;
        public ThreadFactory zDWsfFRp = new RFQ3AA8();
        public N1vNRFSd ivfTYNl = N1vNRFSd.zDWsfFRp;

        public AAnYcst(boolean z10) {
            this.eszJ2B0a = z10;
        }

        public AAnYcst aXYSYCVY(String str) {
            this.osx7Pl0E = str;
            return this;
        }

        public AAnYcst eLbhX59K(int i10) {
            this.aXYSYCVY = i10;
            this.eLbhX59K = i10;
            return this;
        }

        public MY3jR eszJ2B0a() {
            if (TextUtils.isEmpty(this.osx7Pl0E)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.osx7Pl0E);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.aXYSYCVY, this.eLbhX59K, this.dUI84, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new LNd998w(this.zDWsfFRp, this.osx7Pl0E, this.ivfTYNl, this.eszJ2B0a));
            if (this.dUI84 != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new MY3jR(threadPoolExecutor);
        }

        public AAnYcst zDWsfFRp(N1vNRFSd n1vNRFSd) {
            this.ivfTYNl = n1vNRFSd;
            return this;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements ThreadFactory {
        public final N1vNRFSd gmzPK;
        public final ThreadFactory njNibPNp;
        public final String vo5p9AUA;
        public final AtomicInteger xINpNt2d = new AtomicInteger();
        public final boolean zYD7SXW6;

        /* JADX INFO: renamed from: i050z.MY3jR$LNd998w$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class RunnableC1405MY3jR implements Runnable {
            public final /* synthetic */ Runnable njNibPNp;

            public RunnableC1405MY3jR(Runnable runnable) {
                this.njNibPNp = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (LNd998w.this.zYD7SXW6) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    this.njNibPNp.run();
                } catch (Throwable th2) {
                    LNd998w.this.gmzPK.eszJ2B0a(th2);
                }
            }
        }

        public LNd998w(ThreadFactory threadFactory, String str, N1vNRFSd n1vNRFSd, boolean z10) {
            this.njNibPNp = threadFactory;
            this.vo5p9AUA = str;
            this.gmzPK = n1vNRFSd;
            this.zYD7SXW6 = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.njNibPNp.newThread(new RunnableC1405MY3jR(runnable));
            threadNewThread.setName("glide-" + this.vo5p9AUA + "-thread-" + this.xINpNt2d.getAndIncrement());
            return threadNewThread;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements ThreadFactory {

        /* JADX INFO: renamed from: i050z.MY3jR$RFQ3AA8$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1408MY3jR extends Thread {
            public C1408MY3jR(Runnable runnable) {
                super(runnable);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                super.run();
            }
        }

        public RFQ3AA8() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C1408MY3jR(runnable);
        }
    }

    public MY3jR(ExecutorService executorService) {
        this.njNibPNp = executorService;
    }

    public static MY3jR dUI84() {
        return osx7Pl0E().eszJ2B0a();
    }

    public static int eszJ2B0a() {
        return ivfTYNl() >= 4 ? 2 : 1;
    }

    public static int ivfTYNl() {
        if (gmzPK == 0) {
            gmzPK = Math.min(4, i050z.AAnYcst.eszJ2B0a());
        }
        return gmzPK;
    }

    public static AAnYcst oZ7qYn() {
        return new AAnYcst(true).eLbhX59K(1).aXYSYCVY("disk-cache");
    }

    public static AAnYcst osx7Pl0E() {
        return new AAnYcst(true).eLbhX59K(eszJ2B0a()).aXYSYCVY("animation");
    }

    public static MY3jR q1ORKN() {
        return qLLw0g().eszJ2B0a();
    }

    public static AAnYcst qLLw0g() {
        return new AAnYcst(false).eLbhX59K(ivfTYNl()).aXYSYCVY("source");
    }

    public static MY3jR rjljd6i() {
        return oZ7qYn().eszJ2B0a();
    }

    public static MY3jR uTIfLNK0() {
        return new MY3jR(new ThreadPoolExecutor(0, IntCompanionObject.MAX_VALUE, vo5p9AUA, TimeUnit.MILLISECONDS, new SynchronousQueue(), new LNd998w(new RFQ3AA8(), "source-unlimited", N1vNRFSd.zDWsfFRp, false)));
    }

    public static MY3jR zPJpxWz(int i10, String str, N1vNRFSd n1vNRFSd) {
        return oZ7qYn().eLbhX59K(i10).aXYSYCVY(str).zDWsfFRp(n1vNRFSd).eszJ2B0a();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        return this.njNibPNp.awaitTermination(j10, timeUnit);
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        VI3TfJlk.eszJ2B0a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.njNibPNp.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection) {
        return this.njNibPNp.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection) {
        return this.njNibPNp.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.njNibPNp.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.njNibPNp.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.njNibPNp.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        return this.njNibPNp.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        return this.njNibPNp.submit(runnable);
    }

    public String toString() {
        return this.njNibPNp.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    public List invokeAll(Collection collection, long j10, TimeUnit timeUnit) {
        return this.njNibPNp.invokeAll(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Object invokeAny(Collection collection, long j10, TimeUnit timeUnit) {
        return this.njNibPNp.invokeAny(collection, j10, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable, Object obj) {
        return this.njNibPNp.submit(runnable, obj);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future submit(Callable callable) {
        return this.njNibPNp.submit(callable);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        public static final N1vNRFSd aXYSYCVY;
        public static final N1vNRFSd eLbhX59K;
        public static final N1vNRFSd eszJ2B0a = new C1407MY3jR();
        public static final N1vNRFSd zDWsfFRp;

        /* JADX INFO: compiled from: Obfuscated */
        public class AAnYcst implements N1vNRFSd {
            @Override // i050z.MY3jR.N1vNRFSd
            public void eszJ2B0a(Throwable th2) {
                if (th2 != null) {
                    Log.isLoggable("GlideExecutor", 6);
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public class RFQ3AA8 implements N1vNRFSd {
            @Override // i050z.MY3jR.N1vNRFSd
            public void eszJ2B0a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        static {
            AAnYcst aAnYcst = new AAnYcst();
            aXYSYCVY = aAnYcst;
            eLbhX59K = new RFQ3AA8();
            zDWsfFRp = aAnYcst;
        }

        void eszJ2B0a(Throwable th2);

        /* JADX INFO: renamed from: i050z.MY3jR$N1vNRFSd$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public class C1407MY3jR implements N1vNRFSd {
            @Override // i050z.MY3jR.N1vNRFSd
            public void eszJ2B0a(Throwable th2) {
            }
        }
    }
}
