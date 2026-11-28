package p211gr;

/* JADX INFO: loaded from: classes5.dex */
public class LksRT6 extends IllegalStateException {
    private Throwable cause;

    public LksRT6(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public LksRT6(String str, Throwable th2) {
        super(str);
        this.cause = th2;
    }
}
