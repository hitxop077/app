package dqrdahh;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class N1vNRFSd implements Executor {
    public static volatile Executor vo5p9AUA;
    public final ExecutorService njNibPNp = Executors.newFixedThreadPool(2, new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ThreadFactory {
        public final AtomicInteger njNibPNp = new AtomicInteger(0);

        public MY3jR() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.njNibPNp.getAndIncrement())));
            return thread;
        }
    }

    public static Executor eszJ2B0a() {
        if (vo5p9AUA != null) {
            return vo5p9AUA;
        }
        synchronized (N1vNRFSd.class) {
            try {
                if (vo5p9AUA == null) {
                    vo5p9AUA = new N1vNRFSd();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return vo5p9AUA;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.njNibPNp.execute(runnable);
    }
}
