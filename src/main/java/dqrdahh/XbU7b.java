package dqrdahh;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {
    public static volatile ScheduledExecutorService eszJ2B0a;

    public static ScheduledExecutorService eszJ2B0a() {
        if (eszJ2B0a != null) {
            return eszJ2B0a;
        }
        synchronized (XbU7b.class) {
            try {
                if (eszJ2B0a == null) {
                    eszJ2B0a = new RFQ3AA8(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eszJ2B0a;
    }
}
