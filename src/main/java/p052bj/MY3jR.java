package p052bj;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class MY3jR {
    public static final int eLbhX59K = Runtime.getRuntime().availableProcessors();
    public static MY3jR zDWsfFRp;
    public final Executor aXYSYCVY;
    public final ThreadPoolExecutor eszJ2B0a;

    public MY3jR() {
        LNd998w lNd998w = new LNd998w(10);
        int i10 = eLbhX59K;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.eszJ2B0a = new ThreadPoolExecutor(i10 * 2, i10 * 2, 60L, timeUnit, new LinkedBlockingQueue(), lNd998w);
        new ThreadPoolExecutor(i10 * 2, i10 * 2, 60L, timeUnit, new LinkedBlockingQueue(), lNd998w);
        this.aXYSYCVY = new AAnYcst();
    }

    public static MY3jR eLbhX59K() {
        if (zDWsfFRp == null) {
            synchronized (MY3jR.class) {
                zDWsfFRp = new MY3jR();
            }
        }
        return zDWsfFRp;
    }

    public Executor aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public ThreadPoolExecutor eszJ2B0a() {
        return this.eszJ2B0a;
    }
}
