package j05nfv3;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 implements ThreadFactory {
    public static final AtomicInteger zYD7SXW6 = new AtomicInteger(1);
    public final String gmzPK;
    public final ThreadGroup njNibPNp;
    public final AtomicInteger vo5p9AUA = new AtomicInteger(1);

    public W7Cnq5() {
        SecurityManager securityManager = System.getSecurityManager();
        this.njNibPNp = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.gmzPK = "lottie-" + zYD7SXW6.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.njNibPNp, runnable, this.gmzPK + this.vo5p9AUA.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
