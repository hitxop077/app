package bmb3rm89;

import android.os.Process;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements Runnable {
    public final Runnable njNibPNp;

    public LNd998w(Runnable runnable, int i10) {
        this.njNibPNp = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.njNibPNp.run();
    }
}
