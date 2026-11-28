package p211gr;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class HicDZW extends IOException {
    private Throwable cause;

    public HicDZW(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public HicDZW(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
