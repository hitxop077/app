package t3jmd7k;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RNKsLmd implements LNd998w {
    @Override // t3jmd7k.LNd998w
    public long aXYSYCVY() {
        return SystemClock.uptimeMillis();
    }

    @Override // t3jmd7k.LNd998w
    public long eszJ2B0a() {
        return SystemClock.elapsedRealtime();
    }

    @Override // t3jmd7k.LNd998w
    public U080F zDWsfFRp(Looper looper, Handler.Callback callback) {
        return new I1KGSb0S(new Handler(looper, callback));
    }

    @Override // t3jmd7k.LNd998w
    public void eLbhX59K() {
    }
}
