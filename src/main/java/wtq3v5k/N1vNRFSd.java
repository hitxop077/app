package wtq3v5k;

import java.io.IOException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd extends IOException {
    public static final int UNKNOWN = -1;
    private static final long serialVersionUID = 1;
    private final int statusCode;

    public N1vNRFSd(int i10) {
        this("Http request failed", i10);
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    @Deprecated
    public N1vNRFSd(String str) {
        this(str, -1);
    }

    public N1vNRFSd(String str, int i10) {
        this(str, i10, null);
    }

    public N1vNRFSd(String str, int i10, Throwable th2) {
        super(str + ", status code: " + i10, th2);
        this.statusCode = i10;
    }
}
