package p269io.reactivex.rxjava3.internal.schedulers;

import Sa.AAnYcst;
import Ta.N1vNRFSd;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class Lx1jI {
    public static final boolean eszJ2B0a = aXYSYCVY(true, "rx3.purge-enabled", true, true, new MY3jR());

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements N1vNRFSd {
        @Override // Ta.N1vNRFSd
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public String apply(String str) {
            return System.getProperty(str);
        }
    }

    public static boolean aXYSYCVY(boolean z10, String str, boolean z11, boolean z12, N1vNRFSd n1vNRFSd) {
        if (!z10) {
            return z12;
        }
        try {
            String str2 = (String) n1vNRFSd.apply(str);
            return str2 == null ? z11 : "true".equals(str2);
        } catch (Throwable th2) {
            AAnYcst.aXYSYCVY(th2);
            return z11;
        }
    }

    public static ScheduledExecutorService eszJ2B0a(ThreadFactory threadFactory) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, threadFactory);
        scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(eszJ2B0a);
        return scheduledThreadPoolExecutor;
    }
}
