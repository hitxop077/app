package f5zilcb;

import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            return;
        }
        new StringBuilder(String.valueOf(Thread.currentThread()).length() + 55 + String.valueOf(Looper.getMainLooper().getThread()).length() + 1);
        throw new IllegalStateException(str);
    }

    public static void eszJ2B0a(String str) {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        new StringBuilder(String.valueOf(Thread.currentThread()).length() + 56 + String.valueOf(Looper.getMainLooper().getThread()).length() + 1);
        throw new IllegalStateException(str);
    }
}
