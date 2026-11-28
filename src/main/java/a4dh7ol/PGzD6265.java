package a4dh7ol;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class PGzD6265 implements EY5bX {
    public final Object aXYSYCVY = new Object();
    public OnFailureListener eLbhX59K;
    public final Executor eszJ2B0a;

    public PGzD6265(Executor executor, OnFailureListener onFailureListener) {
        this.eszJ2B0a = executor;
        this.eLbhX59K = onFailureListener;
    }

    @Override // a4dh7ol.EY5bX
    public final void eLbhX59K(Task task) {
        if (task.jAM6dcNA() || task.mTWLV()) {
            return;
        }
        synchronized (this.aXYSYCVY) {
            try {
                if (this.eLbhX59K == null) {
                    return;
                }
                this.eszJ2B0a.execute(new IMpOqqn(this, task));
            } catch (Throwable th2) {
                throw th2;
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
