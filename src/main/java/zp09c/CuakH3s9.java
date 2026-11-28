package zp09c;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class CuakH3s9 implements IJQvNt {
    @Override // zp09c.IJQvNt
    public long aXYSYCVY() {
        return TimeUnit.NANOSECONDS.toMicros(System.nanoTime());
    }

    @Override // zp09c.IJQvNt
    public long eszJ2B0a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }
}
