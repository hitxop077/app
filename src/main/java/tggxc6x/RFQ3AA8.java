package tggxc6x;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class RFQ3AA8 extends LNd998w {
    public volatile Handler eLbhX59K;
    public final Object eszJ2B0a = new Object();
    public final ExecutorService aXYSYCVY = Executors.newFixedThreadPool(4, new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ThreadFactory {
        public final AtomicInteger njNibPNp = new AtomicInteger(0);

        public MY3jR() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.njNibPNp.getAndIncrement())));
            return thread;
        }
    }

    public static Handler ivfTYNl(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Handler.createAsync(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // tggxc6x.LNd998w
    public boolean eLbhX59K() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // tggxc6x.LNd998w
    public void eszJ2B0a(Runnable runnable) {
        this.aXYSYCVY.execute(runnable);
    }

    @Override // tggxc6x.LNd998w
    public void zDWsfFRp(Runnable runnable) {
        if (this.eLbhX59K == null) {
            synchronized (this.eszJ2B0a) {
                try {
                    if (this.eLbhX59K == null) {
                        this.eLbhX59K = ivfTYNl(Looper.getMainLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        this.eLbhX59K.post(runnable);
    }
}
