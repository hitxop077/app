package p254i8;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class VI3TfJlk implements VVpVRy {
    public static VI3TfJlk aXYSYCVY;
    public static final ExecutorService eszJ2B0a = Executors.newSingleThreadExecutor();

    public static void eszJ2B0a() {
        synchronized (VI3TfJlk.class) {
            try {
                if (aXYSYCVY == null) {
                    aXYSYCVY = new VI3TfJlk();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
