package dqrdahh;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements Executor {
    public static volatile Executor vo5p9AUA;
    public final ExecutorService njNibPNp = Executors.newSingleThreadExecutor(new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ThreadFactory {
        public MY3jR() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    public static Executor eszJ2B0a() {
        if (vo5p9AUA != null) {
            return vo5p9AUA;
        }
        synchronized (LNd998w.class) {
            try {
                if (vo5p9AUA == null) {
                    vo5p9AUA = new LNd998w();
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
