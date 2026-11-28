package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class KPH7ZX6 extends UjGBKKw {
    public static final KPH7ZX6 vo5p9AUA = new KPH7ZX6();

    @Override // kotlinx.coroutines.UjGBKKw
    public void jAM6dcNA(CoroutineContext coroutineContext, Runnable runnable) {
        JnxaAci jnxaAci = (JnxaAci) coroutineContext.get(JnxaAci.vo5p9AUA);
        if (jnxaAci == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        jnxaAci.njNibPNp = true;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public boolean n84TFkA9(CoroutineContext coroutineContext) {
        return false;
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public String toString() {
        return "Dispatchers.Unconfined";
    }

    @Override // kotlinx.coroutines.UjGBKKw
    public UjGBKKw zlPyDfl(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }
}
