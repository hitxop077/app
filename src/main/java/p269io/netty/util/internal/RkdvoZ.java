package p269io.netty.util.internal;

import Ia.Gyx10a;
import Ia.VVpVRy;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RkdvoZ {
    public static final Gyx10a eszJ2B0a = new Gyx10a();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst implements Runnable {
        public final /* synthetic */ VVpVRy njNibPNp;
        public final /* synthetic */ Runnable vo5p9AUA;

        public AAnYcst(VVpVRy vVpVRy, Runnable runnable) {
            this.njNibPNp = vVpVRy;
            this.vo5p9AUA = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            VVpVRy vVpVRyIvfTYNl = RkdvoZ.ivfTYNl(this.njNibPNp);
            try {
                this.vo5p9AUA.run();
            } finally {
                RkdvoZ.ivfTYNl(vVpVRyIvfTYNl);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Executor {
        public final /* synthetic */ Executor njNibPNp;
        public final /* synthetic */ VVpVRy vo5p9AUA;

        public MY3jR(Executor executor, VVpVRy vVpVRy) {
            this.njNibPNp = executor;
            this.vo5p9AUA = vVpVRy;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.njNibPNp.execute(RkdvoZ.eszJ2B0a(runnable, this.vo5p9AUA));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 implements ThreadFactory {
        public final /* synthetic */ ThreadFactory njNibPNp;
        public final /* synthetic */ VVpVRy vo5p9AUA;

        public RFQ3AA8(ThreadFactory threadFactory, VVpVRy vVpVRy) {
            this.njNibPNp = threadFactory;
            this.vo5p9AUA = vVpVRy;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return this.njNibPNp.newThread(RkdvoZ.eszJ2B0a(runnable, this.vo5p9AUA));
        }
    }

    public static Executor aXYSYCVY(Executor executor, VVpVRy vVpVRy) {
        VVpVRy.eLbhX59K(executor, "executor");
        VVpVRy.eLbhX59K(vVpVRy, "eventExecutor");
        return new MY3jR(executor, vVpVRy);
    }

    public static ThreadFactory eLbhX59K(ThreadFactory threadFactory, VVpVRy vVpVRy) {
        VVpVRy.eLbhX59K(threadFactory, "threadFactory");
        VVpVRy.eLbhX59K(vVpVRy, "eventExecutor");
        return new RFQ3AA8(threadFactory, vVpVRy);
    }

    public static Runnable eszJ2B0a(Runnable runnable, VVpVRy vVpVRy) {
        VVpVRy.eLbhX59K(runnable, "command");
        VVpVRy.eLbhX59K(vVpVRy, "eventExecutor");
        return new AAnYcst(vVpVRy, runnable);
    }

    public static VVpVRy ivfTYNl(VVpVRy vVpVRy) {
        return (VVpVRy) eszJ2B0a.eLbhX59K(vVpVRy);
    }

    public static VVpVRy zDWsfFRp() {
        return (VVpVRy) eszJ2B0a.aXYSYCVY();
    }
}
