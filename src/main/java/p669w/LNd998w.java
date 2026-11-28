package p669w;

import android.os.Process;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class LNd998w implements Runnable {
    public abstract void eszJ2B0a();

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        eszJ2B0a();
    }
}
