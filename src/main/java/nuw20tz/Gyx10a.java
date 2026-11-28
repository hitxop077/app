package nuw20tz;

import android.os.Process;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a implements Executor {
    public static final ThreadFactory gmzPK = new MY3jR();
    public final Object njNibPNp = new Object();
    public ThreadPoolExecutor vo5p9AUA = aXYSYCVY();

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ThreadFactory {
        public final AtomicInteger njNibPNp = new AtomicInteger(0);

        public static /* synthetic */ void eszJ2B0a(Runnable runnable) {
            Process.setThreadPriority(-3);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: nuw20tz.VI3TfJlk
                @Override // java.lang.Runnable
                public final void run() {
                    Gyx10a.MY3jR.eszJ2B0a(runnable);
                }
            });
            thread.setPriority(7);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.njNibPNp.getAndIncrement())));
            return thread;
        }
    }

    public static ThreadPoolExecutor aXYSYCVY() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), gmzPK);
        threadPoolExecutor.setRejectedExecutionHandler(new RejectedExecutionHandler() { // from class: nuw20tz.U080F
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor2) {
                BcXKTU.eLbhX59K("CameraExecutor", "A rejected execution occurred in CameraExecutor!");
            }
        });
        return threadPoolExecutor;
    }

    public void eLbhX59K() {
        synchronized (this.njNibPNp) {
            try {
                if (!this.vo5p9AUA.isShutdown()) {
                    this.vo5p9AUA.shutdown();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        wodoxfe.HicDZW.dUI84(runnable);
        synchronized (this.njNibPNp) {
            this.vo5p9AUA.execute(runnable);
        }
    }

    public void zDWsfFRp(androidx.camera.core.impl.I1KGSb0S i1KGSb0S) {
        ThreadPoolExecutor threadPoolExecutor;
        wodoxfe.HicDZW.dUI84(i1KGSb0S);
        synchronized (this.njNibPNp) {
            try {
                if (this.vo5p9AUA.isShutdown()) {
                    this.vo5p9AUA = aXYSYCVY();
                }
                threadPoolExecutor = this.vo5p9AUA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int iMax = Math.max(1, i1KGSb0S.zDWsfFRp().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }
}
