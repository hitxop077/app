package B0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class W7Cnq5 {
    public static final Object aXYSYCVY = new Object();
    public static W7Cnq5 eLbhX59K;
    public final Handler eszJ2B0a;

    public W7Cnq5(Looper looper) {
        this.eszJ2B0a = new com.google.android.gms.internal.mlkit_common.MY3jR(looper);
    }

    public static W7Cnq5 eszJ2B0a() {
        W7Cnq5 w7Cnq5;
        synchronized (aXYSYCVY) {
            try {
                if (eLbhX59K == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    eLbhX59K = new W7Cnq5(handlerThread.getLooper());
                }
                w7Cnq5 = eLbhX59K;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return w7Cnq5;
    }

    public static Executor zDWsfFRp() {
        return AXWzg4r.zza;
    }

    public Task aXYSYCVY(final Callable callable) {
        final a4dh7ol.HicDZW hicDZW = new a4dh7ol.HicDZW();
        eLbhX59K(new Runnable() { // from class: B0.O5Z56VT6
            @Override // java.lang.Runnable
            public final void run() {
                Callable callable2 = callable;
                a4dh7ol.HicDZW hicDZW2 = hicDZW;
                try {
                    hicDZW2.eLbhX59K(callable2.call());
                } catch (p699x0.MY3jR e10) {
                    hicDZW2.aXYSYCVY(e10);
                } catch (Exception e11) {
                    hicDZW2.aXYSYCVY(new p699x0.MY3jR("Internal error has occurred when executing ML Kit tasks", 13, e11));
                }
            }
        });
        return hicDZW.eszJ2B0a();
    }

    public void eLbhX59K(Runnable runnable) {
        zDWsfFRp().execute(runnable);
    }
}
