package kotlinx.coroutines.flow.internal;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa implements CoroutineContext {
    public final /* synthetic */ CoroutineContext njNibPNp;
    public final Throwable vo5p9AUA;

    public SFMiYa(Throwable th2, CoroutineContext coroutineContext) {
        this.njNibPNp = coroutineContext;
        this.vo5p9AUA = th2;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, Function2 function2) {
        return this.njNibPNp.fold(obj, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext.Element get(CoroutineContext.Key key) {
        return this.njNibPNp.get(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key key) {
        return this.njNibPNp.minusKey(key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return this.njNibPNp.plus(coroutineContext);
    }
}
