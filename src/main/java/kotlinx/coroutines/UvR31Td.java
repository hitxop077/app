package kotlinx.coroutines;

import kotlin.ExceptionsKt;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class UvR31Td {
    public static final Throwable aXYSYCVY(Throwable th2, Throwable th3) {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        ExceptionsKt.addSuppressed(runtimeException, th2);
        return runtimeException;
    }

    public static final void eszJ2B0a(CoroutineContext coroutineContext, Throwable th2) {
        if (th2 instanceof ZnYtB8l) {
            th2 = ((ZnYtB8l) th2).getCause();
        }
        try {
            QChIE25g qChIE25g = (QChIE25g) coroutineContext.get(QChIE25g.mK94T);
            if (qChIE25g != null) {
                qChIE25g.handleException(coroutineContext, th2);
            } else {
                p257ib.W7Cnq5.eszJ2B0a(coroutineContext, th2);
            }
        } catch (Throwable th3) {
            p257ib.W7Cnq5.eszJ2B0a(coroutineContext, aXYSYCVY(th2, th3));
        }
    }
}
