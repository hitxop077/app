package a4dh7ol;

import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi implements Runnable {
    public final /* synthetic */ Task njNibPNp;
    public final /* synthetic */ Jg4Z0Io9 vo5p9AUA;

    public JmXmcSi(Jg4Z0Io9 jg4Z0Io9, Task task) {
        this.vo5p9AUA = jg4Z0Io9;
        this.njNibPNp = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Task task = (Task) this.vo5p9AUA.aXYSYCVY.eszJ2B0a(this.njNibPNp);
            if (task == null) {
                this.vo5p9AUA.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Jg4Z0Io9 jg4Z0Io9 = this.vo5p9AUA;
            Executor executor = JQAVH.aXYSYCVY;
            task.rjljd6i(executor, jg4Z0Io9);
            task.osx7Pl0E(executor, this.vo5p9AUA);
            task.aXYSYCVY(executor, this.vo5p9AUA);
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
