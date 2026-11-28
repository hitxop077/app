package androidx.compose.foundation;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI extends CancellationException {
    public static final int $stable = 0;

    public AL02fFI() {
        super("Mutation interrupted");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
