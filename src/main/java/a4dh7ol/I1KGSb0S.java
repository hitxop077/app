package a4dh7ol;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class I1KGSb0S implements Executor {
    public final Handler njNibPNp = new v88n1.MY3jR(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.njNibPNp.post(runnable);
    }
}
