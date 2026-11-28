package xt;

/* JADX INFO: loaded from: classes5.dex */
public class RFQ3AA8 extends IllegalStateException {
    private Throwable cause;

    public RFQ3AA8(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }
}
