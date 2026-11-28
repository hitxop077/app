package R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends p183g.VVpVRy {
    private final MY3jR status;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public enum MY3jR {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public HicDZW(MY3jR mY3jR) {
        this.status = mY3jR;
    }

    public MY3jR getStatus() {
        return this.status;
    }

    public HicDZW(String str, MY3jR mY3jR) {
        super(str);
        this.status = mY3jR;
    }

    public HicDZW(String str, MY3jR mY3jR, Throwable th2) {
        super(str, th2);
        this.status = mY3jR;
    }
}
