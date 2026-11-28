package bmb3rm89;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.common.VI3TfJlk;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MY3jR implements Executor {
    public final Handler njNibPNp;

    public MY3jR(Looper looper) {
        this.njNibPNp = new VI3TfJlk(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.njNibPNp.post(runnable);
    }
}
