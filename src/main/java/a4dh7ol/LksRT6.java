package a4dh7ol;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LksRT6 implements Runnable {
    public final /* synthetic */ Task njNibPNp;
    public final /* synthetic */ RkdvoZ vo5p9AUA;

    public LksRT6(RkdvoZ rkdvoZ, Task task) {
        this.vo5p9AUA = rkdvoZ;
        this.njNibPNp = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.vo5p9AUA.aXYSYCVY) {
            try {
                RkdvoZ rkdvoZ = this.vo5p9AUA;
                if (rkdvoZ.eLbhX59K != null) {
                    rkdvoZ.eLbhX59K.onComplete(this.njNibPNp);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
