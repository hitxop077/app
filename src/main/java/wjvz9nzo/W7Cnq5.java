package wjvz9nzo;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static final double eszJ2B0a = 1.0d / Math.pow(10.0d, 6.0d);

    public static long aXYSYCVY() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public static double eszJ2B0a(long j10) {
        return (aXYSYCVY() - j10) * eszJ2B0a;
    }
}
