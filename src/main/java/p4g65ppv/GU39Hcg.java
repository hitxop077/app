package p4g65ppv;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class GU39Hcg {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR implements Executor {
        public final Handler njNibPNp;

        public MY3jR(Handler handler) {
            this.njNibPNp = (Handler) wodoxfe.HicDZW.dUI84(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.njNibPNp.post((Runnable) wodoxfe.HicDZW.dUI84(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.njNibPNp + " is shutting down");
        }
    }

    public static Executor eszJ2B0a(Handler handler) {
        return new MY3jR(handler);
    }
}
