package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class ZnYtB8l extends Exception {
    private final Throwable cause;

    public ZnYtB8l(Throwable th2, UjGBKKw ujGBKKw, CoroutineContext coroutineContext) {
        super("Coroutine dispatcher " + ujGBKKw + " threw an exception, context = " + coroutineContext, th2);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
