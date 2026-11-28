package irvr1b;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class SFMiYa {
    public static volatile Handler eszJ2B0a;

    public static Handler eszJ2B0a() {
        if (eszJ2B0a != null) {
            return eszJ2B0a;
        }
        synchronized (SFMiYa.class) {
            try {
                if (eszJ2B0a == null) {
                    eszJ2B0a = p4g65ppv.HicDZW.eszJ2B0a(Looper.getMainLooper());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eszJ2B0a;
    }
}
