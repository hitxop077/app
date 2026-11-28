package p698x;

import a4dh7ol.Lx1jI;
import a4dh7ol.RFQ3AA8;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd implements Executor {
    public final ExecutorService njNibPNp;
    public final Object vo5p9AUA = new Object();
    public Task gmzPK = Lx1jI.osx7Pl0E(null);

    public N1vNRFSd(ExecutorService executorService) {
        this.njNibPNp = executorService;
    }

    public static /* synthetic */ Task aXYSYCVY(Callable callable, Task task) {
        return (Task) callable.call();
    }

    public static /* synthetic */ Task eszJ2B0a(Runnable runnable, Task task) {
        runnable.run();
        return Lx1jI.osx7Pl0E(null);
    }

    public ExecutorService eLbhX59K() {
        return this.njNibPNp;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.njNibPNp.execute(runnable);
    }

    public Task ivfTYNl(final Callable callable) {
        Task taskQ1ORKN;
        synchronized (this.vo5p9AUA) {
            taskQ1ORKN = this.gmzPK.q1ORKN(this.njNibPNp, new RFQ3AA8() { // from class: x.RFQ3AA8
                @Override // a4dh7ol.RFQ3AA8
                public final Object eszJ2B0a(Task task) {
                    return N1vNRFSd.aXYSYCVY(callable, task);
                }
            });
            this.gmzPK = taskQ1ORKN;
        }
        return taskQ1ORKN;
    }

    public Task zDWsfFRp(final Runnable runnable) {
        Task taskQ1ORKN;
        synchronized (this.vo5p9AUA) {
            taskQ1ORKN = this.gmzPK.q1ORKN(this.njNibPNp, new RFQ3AA8() { // from class: x.LNd998w
                @Override // a4dh7ol.RFQ3AA8
                public final Object eszJ2B0a(Task task) {
                    return N1vNRFSd.eszJ2B0a(runnable, task);
                }
            });
            this.gmzPK = taskQ1ORKN;
        }
        return taskQ1ORKN;
    }
}
