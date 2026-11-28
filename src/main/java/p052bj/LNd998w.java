package p052bj;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LNd998w implements ThreadFactory {
    public final int njNibPNp;

    public LNd998w(int i10) {
        this.njNibPNp = i10;
    }

    public final /* synthetic */ void aXYSYCVY(Runnable runnable) {
        try {
            Process.setThreadPriority(this.njNibPNp);
        } catch (Throwable unused) {
            YcaGN.eszJ2B0a.eszJ2B0a("PriorityThreadFactory", "exception:");
        }
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(final Runnable runnable) {
        return new Thread(new Runnable() { // from class: bj.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.aXYSYCVY(runnable);
            }
        });
    }
}
