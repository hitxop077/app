package a4dh7ol;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf implements EY5bX {
    public final Object aXYSYCVY = new Object();
    public OnSuccessListener eLbhX59K;
    public final Executor eszJ2B0a;

    public ItX6BnZf(Executor executor, OnSuccessListener onSuccessListener) {
        this.eszJ2B0a = executor;
        this.eLbhX59K = onSuccessListener;
    }

    @Override // a4dh7ol.EY5bX
    public final void eLbhX59K(Task task) {
        if (task.jAM6dcNA()) {
            synchronized (this.aXYSYCVY) {
                try {
                    if (this.eLbhX59K == null) {
                        return;
                    }
                    this.eszJ2B0a.execute(new AliKj1I(this, task));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // a4dh7ol.EY5bX
    public final void eszJ2B0a() {
        synchronized (this.aXYSYCVY) {
            this.eLbhX59K = null;
        }
    }
}
