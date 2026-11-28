package a4dh7ol;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class IMpOqqn implements Runnable {
    public final /* synthetic */ Task njNibPNp;
    public final /* synthetic */ PGzD6265 vo5p9AUA;

    public IMpOqqn(PGzD6265 pGzD6265, Task task) {
        this.vo5p9AUA = pGzD6265;
        this.njNibPNp = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.vo5p9AUA.aXYSYCVY) {
            try {
                PGzD6265 pGzD6265 = this.vo5p9AUA;
                if (pGzD6265.eLbhX59K != null) {
                    pGzD6265.eLbhX59K.onFailure((Exception) f5zilcb.VVpVRy.uTIfLNK0(this.njNibPNp.uTIfLNK0()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
