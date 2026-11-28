package p183g;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class Gyx10a {
    public static Gyx10a eszJ2B0a(long j10, long j11, long j12) {
        return new MY3jR(j10, j11, j12);
    }

    public static Gyx10a ivfTYNl() {
        return eszJ2B0a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    public abstract long aXYSYCVY();

    public abstract long eLbhX59K();

    public abstract long zDWsfFRp();
}
