package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ZKBAd implements k5en3m.MY3jR {
    public Runnable gmzPK;
    public final Executor vo5p9AUA;
    public final ArrayDeque njNibPNp = new ArrayDeque();
    public final Object zYD7SXW6 = new Object();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Runnable {
        public final ZKBAd njNibPNp;
        public final Runnable vo5p9AUA;

        public MY3jR(ZKBAd zKBAd, Runnable runnable) {
            this.njNibPNp = zKBAd;
            this.vo5p9AUA = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.vo5p9AUA.run();
                synchronized (this.njNibPNp.zYD7SXW6) {
                    this.njNibPNp.eszJ2B0a();
                }
            } catch (Throwable th2) {
                synchronized (this.njNibPNp.zYD7SXW6) {
                    this.njNibPNp.eszJ2B0a();
                    throw th2;
                }
            }
        }
    }

    public ZKBAd(Executor executor) {
        this.vo5p9AUA = executor;
    }

    public void eszJ2B0a() {
        Runnable runnable = (Runnable) this.njNibPNp.poll();
        this.gmzPK = runnable;
        if (runnable != null) {
            this.vo5p9AUA.execute(runnable);
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.zYD7SXW6) {
            try {
                this.njNibPNp.add(new MY3jR(this, runnable));
                if (this.gmzPK == null) {
                    eszJ2B0a();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // k5en3m.MY3jR
    public boolean fIz14cTt() {
        boolean z10;
        synchronized (this.zYD7SXW6) {
            z10 = !this.njNibPNp.isEmpty();
        }
        return z10;
    }
}
