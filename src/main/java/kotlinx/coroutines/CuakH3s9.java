package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class CuakH3s9 implements IJQvNt {
    public final Future njNibPNp;

    public CuakH3s9(Future future) {
        this.njNibPNp = future;
    }

    @Override // kotlinx.coroutines.IJQvNt
    public void dispose() {
        this.njNibPNp.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.njNibPNp + ']';
    }
}
