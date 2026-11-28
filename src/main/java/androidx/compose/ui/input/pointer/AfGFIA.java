package androidx.compose.ui.input.pointer;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AfGFIA extends CancellationException {
    public static final int $stable = 0;

    public AfGFIA() {
        super("Pointer input was reset");
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(FsJiNjAN.eszJ2B0a);
        return this;
    }
}
