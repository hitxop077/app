package p269io.netty.util;

import Ia.Bv3FS;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import p269io.netty.util.internal.H8UuVVi;
import p269io.netty.util.internal.LksRT6;
import p269io.netty.util.internal.VVpVRy;
import p269io.netty.util.internal.logging.LNd998w;
import p269io.netty.util.internal.logging.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RkdvoZ {
    public static final ThreadFactory aXYSYCVY;
    public static volatile Thread osx7Pl0E;
    public static final LNd998w eszJ2B0a = N1vNRFSd.aXYSYCVY(RkdvoZ.class);
    public static final Queue eLbhX59K = new ConcurrentLinkedQueue();
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(null);
    public static final AtomicBoolean ivfTYNl = new AtomicBoolean();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public final Runnable aXYSYCVY;
        public final boolean eLbhX59K;
        public final Thread eszJ2B0a;

        public AAnYcst(Thread thread, Runnable runnable, boolean z10) {
            this.eszJ2B0a = thread;
            this.aXYSYCVY = runnable;
            this.eLbhX59K = z10;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AAnYcst)) {
                return false;
            }
            AAnYcst aAnYcst = (AAnYcst) obj;
            return this.eszJ2B0a == aAnYcst.eszJ2B0a && this.aXYSYCVY == aAnYcst.aXYSYCVY;
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode() ^ this.aXYSYCVY.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements PrivilegedAction {
        public final /* synthetic */ Thread eszJ2B0a;

        public MY3jR(Thread thread) {
            this.eszJ2B0a = thread;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public Void run() {
            this.eszJ2B0a.setContextClassLoader(null);
            return null;
        }
    }

    static {
        String strAXYSYCVY = LksRT6.aXYSYCVY("io.netty.serviceThreadPrefix");
        String str = "threadDeathWatcher";
        if (!H8UuVVi.dUI84(strAXYSYCVY)) {
            str = strAXYSYCVY + "threadDeathWatcher";
        }
        aXYSYCVY = new Bv3FS(str, true, 1, null);
    }

    public static void ivfTYNl(Thread thread, Runnable runnable) {
        VVpVRy.eLbhX59K(thread, "thread");
        VVpVRy.eLbhX59K(runnable, "task");
        if (!thread.isAlive()) {
            throw new IllegalArgumentException("thread must be alive.");
        }
        zDWsfFRp(thread, runnable, true);
    }

    public static void zDWsfFRp(Thread thread, Runnable runnable, boolean z10) {
        eLbhX59K.add(new AAnYcst(thread, runnable, z10));
        if (ivfTYNl.compareAndSet(false, true)) {
            Thread threadNewThread = aXYSYCVY.newThread(zDWsfFRp);
            AccessController.doPrivileged(new MY3jR(threadNewThread));
            threadNewThread.start();
            osx7Pl0E = threadNewThread;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Runnable {
        public final List njNibPNp;

        public RFQ3AA8() {
            this.njNibPNp = new ArrayList();
        }

        public final void aXYSYCVY() {
            List list = this.njNibPNp;
            int i10 = 0;
            while (i10 < list.size()) {
                AAnYcst aAnYcst = (AAnYcst) list.get(i10);
                if (aAnYcst.eszJ2B0a.isAlive()) {
                    i10++;
                } else {
                    list.remove(i10);
                    try {
                        aAnYcst.aXYSYCVY.run();
                    } catch (Throwable th2) {
                        RkdvoZ.eszJ2B0a.warn("Thread death watcher task raised an exception:", th2);
                    }
                }
            }
        }

        public final void eszJ2B0a() {
            while (true) {
                AAnYcst aAnYcst = (AAnYcst) RkdvoZ.eLbhX59K.poll();
                if (aAnYcst == null) {
                    return;
                }
                if (aAnYcst.eLbhX59K) {
                    this.njNibPNp.add(aAnYcst);
                } else {
                    this.njNibPNp.remove(aAnYcst);
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                eszJ2B0a();
                aXYSYCVY();
                eszJ2B0a();
                aXYSYCVY();
                try {
                    Thread.sleep(1000L);
                } catch (InterruptedException unused) {
                }
                if (this.njNibPNp.isEmpty() && RkdvoZ.eLbhX59K.isEmpty()) {
                    RkdvoZ.ivfTYNl.compareAndSet(true, false);
                    if (RkdvoZ.eLbhX59K.isEmpty() || !RkdvoZ.ivfTYNl.compareAndSet(false, true)) {
                        return;
                    }
                }
            }
        }

        public /* synthetic */ RFQ3AA8(MY3jR mY3jR) {
            this();
        }
    }
}
