package p257ib;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class N1vNRFSd implements QLaNltKD {
    public final CoroutineContext njNibPNp;

    public N1vNRFSd(CoroutineContext coroutineContext) {
        this.njNibPNp = coroutineContext;
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.njNibPNp;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
