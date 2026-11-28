package net.one97.paytm.common.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MY3jR {
    public static volatile HandlerThread ivfTYNl;
    public static volatile MY3jR zDWsfFRp;
    public Handler aXYSYCVY;
    public ExecutorService eLbhX59K;
    public Handler eszJ2B0a;

    public MY3jR() {
        aXYSYCVY();
    }

    public static MY3jR eszJ2B0a() {
        if (zDWsfFRp == null) {
            synchronized (MY3jR.class) {
                try {
                    if (zDWsfFRp == null) {
                        zDWsfFRp = new MY3jR();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zDWsfFRp;
    }

    public void aXYSYCVY() {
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

    public Future eLbhX59K(Runnable runnable) {
        return this.eLbhX59K.submit(runnable);
    }

    public void zDWsfFRp(Runnable runnable) {
        this.eszJ2B0a.postAtFrontOfQueue(runnable);
    }
}
