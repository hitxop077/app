package androidx.compose.ui;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI extends CancellationException {
    public static final int $stable = 0;

    public Lx1jI() {
        super("The Modifier.Node was detached");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(Bv3FS.eszJ2B0a);
        return this;
    }
}
