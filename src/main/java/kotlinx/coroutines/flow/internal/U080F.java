package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class U080F extends p257ib.AliKj1I {
    public U080F(CoroutineContext coroutineContext, Continuation continuation) {
        super(coroutineContext, continuation);
    }

    @Override // kotlinx.coroutines.GJpNs6
    public boolean akPTh9t(Throwable th2) {
        if (th2 instanceof Bv3FS) {
            return true;
        }
        return yiLiUsMh(th2);
    }
}
