package p519r;

import android.os.Process;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst implements ThreadFactory {
    public static final ThreadFactory xINpNt2d = Executors.defaultThreadFactory();
    public final int gmzPK;
    public final AtomicLong njNibPNp = new AtomicLong();
    public final String vo5p9AUA;
    public final StrictMode.ThreadPolicy zYD7SXW6;

    public AAnYcst(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        this.vo5p9AUA = str;
        this.gmzPK = i10;
        this.zYD7SXW6 = threadPolicy;
    }

    public static /* synthetic */ void eszJ2B0a(AAnYcst aAnYcst, Runnable runnable) {
        Process.setThreadPriority(aAnYcst.gmzPK);
        StrictMode.ThreadPolicy threadPolicy = aAnYcst.zYD7SXW6;
        if (threadPolicy != null) {
            StrictMode.setThreadPolicy(threadPolicy);
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        Thread threadNewThread = xINpNt2d.newThread(new Runnable() { // from class: r.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                AAnYcst.eszJ2B0a(this.njNibPNp, runnable);
            }
        });
        threadNewThread.setName(String.format(Locale.ROOT, "%s Thread #%d", this.vo5p9AUA, Long.valueOf(this.njNibPNp.getAndIncrement())));
        return threadNewThread;
    }
}
