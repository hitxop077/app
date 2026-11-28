package B0;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class SFMiYa {
    public boolean aXYSYCVY;
    public final Object eszJ2B0a = new Object();
    public final Queue eLbhX59K = new ArrayDeque();
    public final AtomicReference zDWsfFRp = new AtomicReference();

    public void eszJ2B0a(Executor executor, Runnable runnable) {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.aXYSYCVY) {
                    this.eLbhX59K.add(new Qq2TyU2J(executor, runnable, null));
                } else {
                    this.aXYSYCVY = true;
                    ivfTYNl(executor, runnable);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void ivfTYNl(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: B0.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    RNKsLmd rNKsLmd = new RNKsLmd(this.njNibPNp, null);
                    try {
                        runnable.run();
                        rNKsLmd.close();
                    } catch (Throwable th2) {
                        try {
                            rNKsLmd.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            zDWsfFRp();
        }
    }

    public final void zDWsfFRp() {
        synchronized (this.eszJ2B0a) {
            try {
                if (this.eLbhX59K.isEmpty()) {
                    this.aXYSYCVY = false;
                } else {
                    Qq2TyU2J qq2TyU2J = (Qq2TyU2J) this.eLbhX59K.remove();
                    ivfTYNl(qq2TyU2J.eszJ2B0a, qq2TyU2J.aXYSYCVY);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
