package p459p;

import android.os.Handler;
import com.google.android.gms.common.api.LNd998w;
import com.google.android.gms.internal.icing.HicDZW;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.appindexing.internal.zzz;
import f5zilcb.VVpVRy;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk implements OnCompleteListener, Executor {
    public final LNd998w njNibPNp;
    public final Handler vo5p9AUA;
    public final Queue gmzPK = new ArrayDeque();
    public int zYD7SXW6 = 0;

    public VI3TfJlk(LNd998w lNd998w) {
        this.njNibPNp = lNd998w;
        this.vo5p9AUA = new HicDZW(lNd998w.mK94T());
    }

    public final Task eszJ2B0a(zzz zzzVar) {
        boolean zIsEmpty;
        U080F u080f = new U080F(this, zzzVar);
        Task taskEszJ2B0a = u080f.eszJ2B0a();
        taskEszJ2B0a.eLbhX59K(this, this);
        synchronized (this.gmzPK) {
            zIsEmpty = this.gmzPK.isEmpty();
            this.gmzPK.add(u080f);
        }
        if (zIsEmpty) {
            u080f.aXYSYCVY();
        }
        return taskEszJ2B0a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.vo5p9AUA.post(runnable);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        U080F u080f;
        synchronized (this.gmzPK) {
            try {
                if (this.zYD7SXW6 == 2) {
                    u080f = (U080F) this.gmzPK.peek();
                    VVpVRy.rJCQt16(u080f != null);
                } else {
                    u080f = null;
                }
                this.zYD7SXW6 = 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (u080f != null) {
            u080f.aXYSYCVY();
        }
    }
}
