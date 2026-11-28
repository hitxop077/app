package androidx.compose.runtime;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy extends IllegalStateException {
    public static final int $stable = 0;
    private final String message;

    public VVpVRy(String str) {
        this.message = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }
}
