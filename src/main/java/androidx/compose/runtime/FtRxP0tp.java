package androidx.compose.runtime;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FtRxP0tp {
    public static final Object aXYSYCVY(Function1 function1, Continuation continuation) {
        return eszJ2B0a(continuation.getContext()).qLLw0g(new KpPYc30(function1), continuation);
    }

    public static final Object eLbhX59K(Function1 function1, Continuation continuation) {
        return eszJ2B0a(continuation.getContext()).qLLw0g(function1, continuation);
    }

    public static final D4KLUvX eszJ2B0a(CoroutineContext coroutineContext) {
        D4KLUvX d4KLUvX = (D4KLUvX) coroutineContext.get(D4KLUvX.eLbhX59K);
        if (d4KLUvX != null) {
            return d4KLUvX;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }
}
