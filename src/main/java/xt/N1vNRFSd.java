package xt;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends IllegalStateException {
    private Throwable cause;

    public N1vNRFSd(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
