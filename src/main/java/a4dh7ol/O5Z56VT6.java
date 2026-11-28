package a4dh7ol;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class O5Z56VT6 implements Runnable {
    public final /* synthetic */ Task njNibPNp;
    public final /* synthetic */ AXWzg4r vo5p9AUA;

    public O5Z56VT6(AXWzg4r aXWzg4r, Task task) {
        this.vo5p9AUA = aXWzg4r;
        this.njNibPNp = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.njNibPNp.mTWLV()) {
            this.vo5p9AUA.eLbhX59K.sMxPLer();
            return;
        }
        try {
            this.vo5p9AUA.eLbhX59K.bsO5Vo(this.vo5p9AUA.aXYSYCVY.eszJ2B0a(this.njNibPNp));
        } catch (W7Cnq5 e10) {
            if (e10.getCause() instanceof Exception) {
                this.vo5p9AUA.eLbhX59K.n84TFkA9((Exception) e10.getCause());
            } else {
                this.vo5p9AUA.eLbhX59K.n84TFkA9(e10);
            }
        } catch (Exception e11) {
            this.vo5p9AUA.eLbhX59K.n84TFkA9(e11);
        }
    }
}
