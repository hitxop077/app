package a4dh7ol;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AliKj1I implements Runnable {
    public final /* synthetic */ Task njNibPNp;
    public final /* synthetic */ ItX6BnZf vo5p9AUA;

    public AliKj1I(ItX6BnZf itX6BnZf, Task task) {
        this.vo5p9AUA = itX6BnZf;
        this.njNibPNp = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.vo5p9AUA.aXYSYCVY) {
            try {
                ItX6BnZf itX6BnZf = this.vo5p9AUA;
                if (itX6BnZf.eLbhX59K != null) {
                    itX6BnZf.eLbhX59K.onSuccess(this.njNibPNp.uYRSwDm());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
