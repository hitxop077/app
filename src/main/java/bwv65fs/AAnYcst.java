package bwv65fs;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.HUx1xD;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AAnYcst implements AutoCloseable, QLaNltKD {
    public final CoroutineContext njNibPNp;

    public AAnYcst(CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        this.njNibPNp = coroutineContext;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        HUx1xD.ivfTYNl(getCoroutineContext(), null, 1, null);
    }

    @Override // kotlinx.coroutines.QLaNltKD
    public CoroutineContext getCoroutineContext() {
        return this.njNibPNp;
    }
}
