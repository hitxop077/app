package a4dh7ol;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class GMtmhHQ implements Runnable {
    public final /* synthetic */ Task njNibPNp;
    public final /* synthetic */ ZKBAd vo5p9AUA;

    public GMtmhHQ(ZKBAd zKBAd, Task task) {
        this.vo5p9AUA = zKBAd;
        this.njNibPNp = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task taskEszJ2B0a = this.vo5p9AUA.aXYSYCVY.eszJ2B0a(this.njNibPNp.uYRSwDm());
            if (taskEszJ2B0a == null) {
                this.vo5p9AUA.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            ZKBAd zKBAd = this.vo5p9AUA;
            Executor executor = JQAVH.aXYSYCVY;
            taskEszJ2B0a.rjljd6i(executor, zKBAd);
            taskEszJ2B0a.osx7Pl0E(executor, this.vo5p9AUA);
            taskEszJ2B0a.aXYSYCVY(executor, this.vo5p9AUA);
        } catch (W7Cnq5 e10) {
            if (e10.getCause() instanceof Exception) {
                this.vo5p9AUA.onFailure((Exception) e10.getCause());
            } else {
                this.vo5p9AUA.onFailure(e10);
            }
        } catch (CancellationException unused) {
            this.vo5p9AUA.aXYSYCVY();
        } catch (Exception e11) {
            this.vo5p9AUA.onFailure(e11);
        }
    }
}
