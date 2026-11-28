package kotlinx.coroutines;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class Bv3FS implements VVpVRy {
    public final Future njNibPNp;

    public Bv3FS(Future future) {
        this.njNibPNp = future;
    }

    @Override // kotlinx.coroutines.VVpVRy
    public void aXYSYCVY(Throwable th2) {
        this.njNibPNp.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.njNibPNp + ']';
    }
}
