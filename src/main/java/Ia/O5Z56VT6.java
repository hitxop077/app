package Ia;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class O5Z56VT6 extends Thread {
    public static final p269io.netty.util.internal.logging.LNd998w gmzPK = p269io.netty.util.internal.logging.N1vNRFSd.aXYSYCVY(O5Z56VT6.class);
    public final boolean njNibPNp;
    public p269io.netty.util.internal.W7Cnq5 vo5p9AUA;

    public O5Z56VT6(ThreadGroup threadGroup, Runnable runnable, String str) {
        super(threadGroup, NUIvmoc.eszJ2B0a(runnable), str);
        this.njNibPNp = true;
    }

    public static boolean zDWsfFRp(Thread thread) {
        return (thread instanceof O5Z56VT6) && ((O5Z56VT6) thread).eLbhX59K();
    }

    public final p269io.netty.util.internal.W7Cnq5 aXYSYCVY() {
        if (this != Thread.currentThread()) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = gmzPK;
            if (lNd998w.isWarnEnabled()) {
                lNd998w.warn(new RuntimeException("It's not thread-safe to get 'threadLocalMap' which doesn't belong to the caller thread"));
            }
        }
        return this.vo5p9AUA;
    }

    public boolean eLbhX59K() {
        return this.njNibPNp;
    }

    public final void eszJ2B0a(p269io.netty.util.internal.W7Cnq5 w7Cnq5) {
        if (this != Thread.currentThread()) {
            p269io.netty.util.internal.logging.LNd998w lNd998w = gmzPK;
            if (lNd998w.isWarnEnabled()) {
                lNd998w.warn(new RuntimeException("It's not thread-safe to set 'threadLocalMap' which doesn't belong to the caller thread"));
            }
        }
        this.vo5p9AUA = w7Cnq5;
    }
}
