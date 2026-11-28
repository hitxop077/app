package wt;

/* JADX INFO: loaded from: classes5.dex */
public class NUIvmoc extends RuntimeException {
    private Throwable _e;

    public NUIvmoc(String str, Throwable th2) {
        super(str);
        this._e = th2;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this._e;
    }
}
