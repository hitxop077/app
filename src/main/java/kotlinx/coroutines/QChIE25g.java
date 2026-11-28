package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface QChIE25g extends CoroutineContext.Element {
    public static final MY3jR mK94T = MY3jR.njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements CoroutineContext.Key {
        public static final /* synthetic */ MY3jR njNibPNp = new MY3jR();
    }

    void handleException(CoroutineContext coroutineContext, Throwable th2);
}
