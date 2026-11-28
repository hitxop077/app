package an89d;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW implements XbU7b {
    public static final HicDZW eszJ2B0a = new HicDZW();

    public static XbU7b eLbhX59K() {
        return eszJ2B0a;
    }

    @Override // an89d.XbU7b
    public final long aXYSYCVY() {
        return System.nanoTime();
    }

    @Override // an89d.XbU7b
    public final long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // an89d.XbU7b
    public final long eszJ2B0a() {
        return SystemClock.elapsedRealtime();
    }
}
