package p072c8;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class Db8eU7XV {
    public static volatile HandlerThread ivfTYNl;
    public static volatile Db8eU7XV zDWsfFRp;
    public Handler aXYSYCVY;
    public ExecutorService eLbhX59K;
    public Handler eszJ2B0a;

    public Db8eU7XV() {
        eLbhX59K();
    }

    public static Db8eU7XV eszJ2B0a() {
        if (zDWsfFRp == null) {
            synchronized (Db8eU7XV.class) {
                try {
                    if (zDWsfFRp == null) {
                        zDWsfFRp = new Db8eU7XV();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zDWsfFRp;
    }

    public Future aXYSYCVY(Runnable runnable) {
        return this.eLbhX59K.submit(runnable);
    }

    public void eLbhX59K() {
        if (ivfTYNl == null) {
            ivfTYNl = new HandlerThread("WalletAppExecutor");
        }
        if (!ivfTYNl.isAlive()) {
            ivfTYNl.start();
        }
        if (this.eszJ2B0a == null) {
            this.eszJ2B0a = new Handler(Looper.getMainLooper());
        }
        if (this.aXYSYCVY == null) {
            this.aXYSYCVY = new Handler(ivfTYNl.getLooper());
        }
        if (this.eLbhX59K == null) {
            this.eLbhX59K = Executors.newFixedThreadPool(5);
        }
    }

    public void zDWsfFRp(Runnable runnable) {
        this.eszJ2B0a.postAtFrontOfQueue(runnable);
    }
}
